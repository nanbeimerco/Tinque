package com.music.bitchord.feature.songshare

import android.content.ClipData
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import android.text.TextUtils
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.core.content.res.ResourcesCompat
import androidx.core.graphics.ColorUtils
import coil3.SingletonImageLoader
import coil3.request.ImageRequest
import coil3.request.SuccessResult
import coil3.request.allowHardware
import coil3.size.Size
import coil3.toBitmap
import com.music.bitchord.R
import com.music.bitchord.data.model.PLAYER_ART_PX
import com.music.bitchord.data.model.Song
import com.music.bitchord.data.model.artworkAt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.Locale
import kotlin.math.max
import kotlin.math.sin

const val PREVIEW_RENDER_SCALE = 1f
const val EXPORT_RENDER_SCALE = 3f

suspend fun loadShareArtworkBitmap(context: Context, song: Song): Bitmap? {
    val candidates = listOfNotNull(
        song.artworkAt(SHARE_ART_PX),
        song.artworkAt(PLAYER_ART_PX),
        song.thumbnailUrl,
    ).distinct()
    val loader = SingletonImageLoader.get(context)
    for (url in candidates) {
        val bmp = runCatching {
            val request = ImageRequest.Builder(context)
                .data(url)
                .size(Size.ORIGINAL)
                .allowHardware(false)
                .build()
            (loader.execute(request) as? SuccessResult)?.image?.toBitmap()
        }.getOrNull()
        if (bmp != null) return bmp
    }
    return null
}

suspend fun renderSongShareCard(
    context: Context,
    song: Song,
    artwork: Bitmap?,
    palette: M3ExpressivePalette,
    config: SongShareCardConfig,
    qualityLabel: String?,
    positionMs: Long,
    durationMs: Long,
    renderScale: Float = EXPORT_RENDER_SCALE,
): Bitmap = withContext(Dispatchers.Default) {
    val outSize = (SQUARE_SIZE * renderScale).toInt()
    val bitmap = Bitmap.createBitmap(outSize, outSize, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap).apply {
        scale(renderScale, renderScale)
    }
    val fonts = ShareFonts(context)
    val effectiveQuality = qualityLabel?.takeIf { config.showQuality && it.isNotBlank() }
    val effectiveAlbum = song.albumName?.takeIf { config.showAlbum && it.isNotBlank() }
    val progress = resolveProgress(song, positionMs, durationMs)

    drawFullBleedArtwork(canvas, artwork, palette)

    when (config.style) {
        SongShareCardStyle.FLOATING_DOCK -> drawFloatingDock(
            canvas = canvas,
            context = context,
            fonts = fonts,
            song = song,
            artwork = artwork,
            palette = palette,
            translucent = config.translucent,
            showWavy = config.showWavy,
            quality = effectiveQuality,
            album = effectiveAlbum,
            progress = progress,
        )
        SongShareCardStyle.TONAL_SCRIM -> drawTonalScrim(
            canvas = canvas,
            context = context,
            fonts = fonts,
            song = song,
            palette = palette,
            showWavy = config.showWavy,
            quality = effectiveQuality,
            album = effectiveAlbum,
            progress = progress,
        )
    }
    bitmap
}

object SongShareActions {
    private const val MIME = "image/png"
    private const val SHARE_FOLDER = "shared"

    suspend fun cacheCardForSharing(context: Context, bitmap: Bitmap): Uri? =
        withContext(Dispatchers.IO) {
            runCatching {
                val folder = File(context.cacheDir, SHARE_FOLDER).apply { mkdirs() }
                val file = File(folder, "song_card.png")
                FileOutputStream(file).use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
                FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
            }.getOrNull()
        }

    suspend fun saveCardToGallery(context: Context, bitmap: Bitmap, title: String): Boolean =
        withContext(Dispatchers.IO) {
            val safeName = title
                .lowercase(Locale.ROOT)
                .replace(Regex("[^a-z0-9]+"), "-")
                .trim('-')
                .ifBlank { "song" }
                .take(40)
            val name = "tinque-$safeName.png"
            runCatching {
                val values = ContentValues().apply {
                    put(MediaStore.Images.Media.DISPLAY_NAME, name)
                    put(MediaStore.Images.Media.MIME_TYPE, MIME)
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        put(
                            MediaStore.Images.Media.RELATIVE_PATH,
                            "${Environment.DIRECTORY_PICTURES}/Tinque",
                        )
                    }
                }
                val uri = context.contentResolver
                    .insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
                    ?: error("no row")
                context.contentResolver.openOutputStream(uri)?.use {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, it)
                } ?: error("no stream")
                true
            }.getOrDefault(false)
        }

    fun buildShareText(song: Song, candidate: SongShareLinkCandidate?): String {
        val header = if (song.artist.isNotBlank()) "${song.title} / ${song.artist}" else song.title
        return buildString {
            append(header)
            append("\n#NowPlaying")
            if (candidate != null) {
                append('\n')
                append(candidate.url)
            }
        }
    }

    fun launchShareIntent(context: Context, imageUri: Uri, shareText: String) {
        try {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = MIME
                putExtra(Intent.EXTRA_STREAM, imageUri)
                putExtra(Intent.EXTRA_TEXT, shareText)
                clipData = ClipData.newUri(context.contentResolver, "Tinque Song Card", imageUri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            val chooser = Intent.createChooser(intent, context.getString(R.string.share_song_chooser_title))
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(chooser)
        } catch (_: Throwable) {
            Toast.makeText(context, context.getString(R.string.share_song_share_failed), Toast.LENGTH_SHORT).show()
        }
    }
}

// ── Full-Bleed Artwork Background ────────────────────────────────────────────

private fun drawFullBleedArtwork(
    canvas: Canvas,
    artwork: Bitmap?,
    palette: M3ExpressivePalette,
) {
    val dest = RectF(0f, 0f, SQUARE_SIZE.toFloat(), SQUARE_SIZE.toFloat())
    if (artwork != null && artwork.width > 0 && artwork.height > 0) {
        val scale = max(dest.width() / artwork.width.toFloat(), dest.height() / artwork.height.toFloat())
        val dx = (dest.width() - artwork.width * scale) / 2f
        val dy = (dest.height() - artwork.height * scale) / 2f
        val matrix = Matrix().apply {
            setScale(scale, scale)
            postTranslate(dx, dy)
        }
        canvas.drawBitmap(artwork, matrix, Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG))
    } else {
        canvas.drawRect(dest, fillPaint(palette.surfaceContainerHighest))
        val notePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = ColorUtils.setAlphaComponent(palette.onSurfaceVariant, 120)
            textSize = 320f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("♪", dest.centerX(), dest.centerY() + 60f, notePaint)
    }
}

// ── Style 1: Floating Tonal Dock (1:1) ───────────────────────────────────────

private fun drawFloatingDock(
    canvas: Canvas,
    context: Context,
    fonts: ShareFonts,
    song: Song,
    artwork: Bitmap?,
    palette: M3ExpressivePalette,
    translucent: Boolean,
    showWavy: Boolean,
    quality: String?,
    album: String?,
    progress: ProgressInfo,
) {
    val margin = 41f
    val isCompact = !showWavy && quality == null
    val padX = 41f
    val padTop = if (isCompact) 30f else 37f
    val padBottom = if (isCompact) 30f else 33f
    val rowGap = if (isCompact) 15f else 19f
    val cornerR = if (isCompact) 48f else 54f

    val dockLeft = margin
    val dockRight = SQUARE_SIZE - margin
    val dockBottom = SQUARE_SIZE - margin
    val contentLeft = dockLeft + padX
    val contentRight = dockRight - padX

    val measured = measureOverlayLayout(
        context = context,
        fonts = fonts,
        song = song,
        palette = palette,
        contentWidth = contentRight - contentLeft,
        titleSize = 52.4f,
        artistSize = 33f,
        albumSize = 24.3f,
        rowGap = rowGap,
        showWavy = showWavy,
        quality = quality,
        album = album,
    )

    val dockTop = (dockBottom - padBottom - measured.totalHeight - padTop).coerceAtLeast(margin)
    val dockRect = RectF(dockLeft, dockTop, dockRight, dockBottom)
    val dockPath = Path().apply { addRoundRect(dockRect, cornerR, cornerR, Path.Direction.CW) }

    drawPathShadow(canvas, dockPath, dy = 12f, blur = 30f, alpha = 92)

    if (translucent && artwork != null && artwork.width > 0 && artwork.height > 0) {
        val blurThumb = runCatching { Bitmap.createScaledBitmap(artwork, 32, 32, true) }.getOrNull()
        if (blurThumb != null) {
            try {
                canvas.save()
                canvas.clipPath(dockPath)
                val dest = RectF(0f, 0f, SQUARE_SIZE.toFloat(), SQUARE_SIZE.toFloat())
                val scale = max(dest.width() / blurThumb.width.toFloat(), dest.height() / blurThumb.height.toFloat())
                val dx = (dest.width() - blurThumb.width * scale) / 2f
                val dy = (dest.height() - blurThumb.height * scale) / 2f
                val matrix = Matrix().apply {
                    setScale(scale, scale)
                    postTranslate(dx, dy)
                }
                canvas.drawBitmap(blurThumb, matrix, Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG))
                canvas.restore()
            } finally {
                if (blurThumb !== artwork) blurThumb.recycle()
            }
        }
    }

    canvas.drawPath(dockPath, fillPaint(palette.dockBg))
    val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = palette.dockBorder
        style = Paint.Style.STROKE
        strokeWidth = 1.5f
    }
    canvas.drawPath(dockPath, borderPaint)

    drawOverlayLayout(
        canvas = canvas,
        context = context,
        fonts = fonts,
        layout = measured,
        palette = palette,
        left = contentLeft,
        right = contentRight,
        top = dockTop + padTop,
        progress = progress,
    )
}

// ── Style 2: Tonal Scrim (1:1) ───────────────────────────────────────────────

private fun drawTonalScrim(
    canvas: Canvas,
    context: Context,
    fonts: ShareFonts,
    song: Song,
    palette: M3ExpressivePalette,
    showWavy: Boolean,
    quality: String?,
    album: String?,
    progress: ProgressInfo,
) {
    val (startStop, midStop) = when {
        showWavy && quality != null -> 0.32f to 0.62f
        showWavy || quality != null -> 0.44f to 0.71f
        album != null -> 0.55f to 0.79f
        else -> 0.61f to 0.83f
    }
    val scrimPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        shader = LinearGradient(
            0f,
            0f,
            0f,
            SQUARE_SIZE.toFloat(),
            intArrayOf(Color.TRANSPARENT, Color.TRANSPARENT, palette.scrimMid, palette.scrimEnd),
            floatArrayOf(0f, startStop, midStop, 1f),
            Shader.TileMode.CLAMP,
        )
    }
    canvas.drawRect(0f, 0f, SQUARE_SIZE.toFloat(), SQUARE_SIZE.toFloat(), scrimPaint)

    val isCompact = !showWavy && quality == null
    val left = 52f
    val right = SQUARE_SIZE - 52f
    val bottom = if (isCompact) SQUARE_SIZE - 42f else SQUARE_SIZE - 45f
    val rowGap = if (isCompact) 14.5f else 18.5f

    val measured = measureOverlayLayout(
        context = context,
        fonts = fonts,
        song = song,
        palette = palette,
        contentWidth = right - left,
        titleSize = 56.5f,
        artistSize = 35.5f,
        albumSize = 26f,
        rowGap = rowGap,
        showWavy = showWavy,
        quality = quality,
        album = album,
    )

    drawOverlayLayout(
        canvas = canvas,
        context = context,
        fonts = fonts,
        layout = measured,
        palette = palette,
        left = left,
        right = right,
        top = bottom - measured.totalHeight,
        progress = progress,
    )
}

// ── Shared Auto-Compacting Overlay Measurement & Rendering ───────────────────

private class MeasuredOverlayLayout(
    val titleLayout: StaticLayout,
    val artistClipped: String,
    val artistPaint: Paint,
    val artistHeight: Float,
    val albumClipped: String?,
    val albumPaint: Paint,
    val albumHeight: Float,
    val headerHeight: Float,
    val showWavy: Boolean,
    val wavyHeight: Float,
    val qualityClipped: String?,
    val qualityPaint: Paint,
    val qualityPadH: Float,
    val qualityHeight: Float,
    val rowGap: Float,
    val totalHeight: Float,
)

private fun measureOverlayLayout(
    context: Context,
    fonts: ShareFonts,
    song: Song,
    palette: M3ExpressivePalette,
    contentWidth: Float,
    titleSize: Float,
    artistSize: Float,
    albumSize: Float,
    rowGap: Float,
    showWavy: Boolean,
    quality: String?,
    album: String?,
): MeasuredOverlayLayout {
    val tinqueWidth = measureTinqueWatermarkWidth(fonts)
    // When quality pill is hidden, the footer row disappears and Tinque sits beside the header text.
    val headerTextWidth = if (quality == null) {
        (contentWidth - tinqueWidth - 28f).coerceAtLeast(160f)
    } else {
        contentWidth
    }

    val titlePaint = fonts.heavyTextPaint(titleSize, palette.onSurface)
    val titleLayout = buildMultiLineLayout(
        text = song.title,
        paint = titlePaint,
        maxWidth = headerTextWidth,
        maxLines = 2,
        align = Layout.Alignment.ALIGN_NORMAL,
    )

    val artistPaint = fonts.semibold(artistSize, palette.onSurfaceVariant)
    val artistClipped = ellipsised(song.artist, artistPaint, headerTextWidth)
    val artistHeight = if (artistClipped.isNotBlank()) artistSize * 1.15f else 0f

    val albumPaint = fonts.regular(albumSize, ColorUtils.setAlphaComponent(palette.onSurfaceVariant, 217))
    val albumClipped = album?.let { ellipsised(it, albumPaint, headerTextWidth) }
    val albumHeight = if (albumClipped != null) albumSize * 1.15f else 0f

    var headerHeight = titleLayout.height.toFloat()
    if (artistHeight > 0f) headerHeight += 6f + artistHeight
    if (albumHeight > 0f) headerHeight += 4f + albumHeight
    if (quality == null) headerHeight = max(headerHeight, 34f)

    val wavyHeight = if (showWavy) 28f else 0f
    val qualityPaint = fonts.semibold(22.5f, palette.onTertiaryContainer)
    val qualityPadH = 22f
    val qualityHeight = 44f
    val qualityClipped = quality?.let {
        ellipsised(it, qualityPaint, (contentWidth - tinqueWidth - 28f - qualityPadH * 2f).coerceAtLeast(60f))
    }

    var totalHeight = headerHeight
    if (showWavy) totalHeight += rowGap + wavyHeight
    if (qualityClipped != null) totalHeight += rowGap + qualityHeight

    return MeasuredOverlayLayout(
        titleLayout = titleLayout,
        artistClipped = artistClipped,
        artistPaint = artistPaint,
        artistHeight = artistHeight,
        albumClipped = albumClipped,
        albumPaint = albumPaint,
        albumHeight = albumHeight,
        headerHeight = headerHeight,
        showWavy = showWavy,
        wavyHeight = wavyHeight,
        qualityClipped = qualityClipped,
        qualityPaint = qualityPaint,
        qualityPadH = qualityPadH,
        qualityHeight = qualityHeight,
        rowGap = rowGap,
        totalHeight = totalHeight,
    )
}

private fun drawOverlayLayout(
    canvas: Canvas,
    context: Context,
    fonts: ShareFonts,
    layout: MeasuredOverlayLayout,
    palette: M3ExpressivePalette,
    left: Float,
    right: Float,
    top: Float,
    progress: ProgressInfo,
) {
    var curY = top
    val headerStartY = curY

    // Title
    canvas.save()
    canvas.translate(left, curY)
    layout.titleLayout.draw(canvas)
    canvas.restore()
    curY += layout.titleLayout.height.toFloat()

    // Artist
    if (layout.artistHeight > 0f) {
        curY += 6f
        canvas.drawText(layout.artistClipped, left, curY - layout.artistPaint.ascent(), layout.artistPaint)
        curY += layout.artistHeight
    }

    // Optional album
    if (layout.albumClipped != null) {
        curY += 4f
        canvas.drawText(layout.albumClipped, left, curY - layout.albumPaint.ascent(), layout.albumPaint)
    }

    // If quality pill is hidden, place Tinque watermark cleanly in the header right side
    if (layout.qualityClipped == null) {
        val markCenterY = if (layout.showWavy) {
            headerStartY + 18f
        } else {
            headerStartY + layout.headerHeight - 16f
        }
        drawTinqueWatermark(
            canvas = canvas,
            context = context,
            fonts = fonts,
            color = palette.onSurfaceVariant,
            right = right,
            centerY = markCenterY,
        )
    }

    curY = headerStartY + layout.headerHeight

    // Optional wavy progress bar
    if (layout.showWavy) {
        curY += layout.rowGap
        drawWavyProgressBar(
            canvas = canvas,
            left = left,
            right = right,
            centerY = curY + layout.wavyHeight / 2f,
            progress = progress.fraction,
            elapsedText = progress.elapsed,
            totalText = progress.total,
            activeColor = palette.primary,
            trackColor = ColorUtils.setAlphaComponent(palette.outlineVariant, 175),
            textColor = palette.onSurfaceVariant,
            timePaint = fonts.semibold(22.5f, palette.onSurfaceVariant),
        )
        curY += layout.wavyHeight
    }

    // Optional footer row (quality pill left + Tinque watermark right)
    if (layout.qualityClipped != null) {
        curY += layout.rowGap
        val footerCenterY = curY + layout.qualityHeight / 2f
        drawPillChip(
            canvas = canvas,
            text = layout.qualityClipped,
            textPaint = layout.qualityPaint,
            bgColor = palette.tertiaryContainer,
            left = left,
            centerY = footerCenterY,
            padH = layout.qualityPadH,
            height = layout.qualityHeight,
        )
        drawTinqueWatermark(
            canvas = canvas,
            context = context,
            fonts = fonts,
            color = palette.onSurfaceVariant,
            right = right,
            centerY = footerCenterY,
        )
    }
}

// ── Shared Drawing Helpers ───────────────────────────────────────────────────

private fun drawPathShadow(canvas: Canvas, path: Path, dy: Float, blur: Float, alpha: Int) {
    val shadowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.argb(alpha, 0, 0, 0)
        setShadowLayer(blur, 0f, dy, Color.argb(alpha, 0, 0, 0))
    }
    canvas.drawPath(path, shadowPaint)
}

private fun buildMultiLineLayout(
    text: String,
    paint: TextPaint,
    maxWidth: Float,
    maxLines: Int,
    align: Layout.Alignment,
): StaticLayout {
    val safeWidth = maxWidth.toInt().coerceAtLeast(1)
    return StaticLayout.Builder.obtain(text, 0, text.length, paint, safeWidth)
        .setAlignment(align)
        .setLineSpacing(0f, 1.06f)
        .setIncludePad(false)
        .setMaxLines(maxLines)
        .setEllipsize(TextUtils.TruncateAt.END)
        .build()
}

private fun drawWavyProgressBar(
    canvas: Canvas,
    left: Float,
    right: Float,
    centerY: Float,
    progress: Float,
    elapsedText: String,
    totalText: String,
    activeColor: Int,
    trackColor: Int,
    textColor: Int,
    timePaint: Paint,
) {
    val leftTextW = timePaint.measureText(elapsedText)
    val rightTextW = timePaint.measureText(totalText)
    val gap = 18f
    val barLeft = left + leftTextW + gap
    val barRight = right - rightTextW - gap
    if (barRight <= barLeft + 30f) return

    val baselineOffset = -(timePaint.ascent() + timePaint.descent()) / 2f
    val leftPaint = Paint(timePaint).apply { color = textColor; textAlign = Paint.Align.LEFT }
    val rightPaint = Paint(timePaint).apply { color = textColor; textAlign = Paint.Align.RIGHT }
    canvas.drawText(elapsedText, left, centerY + baselineOffset, leftPaint)
    canvas.drawText(totalText, right, centerY + baselineOffset, rightPaint)

    val clamped = progress.coerceIn(0.08f, 0.92f)
    val splitX = barLeft + (barRight - barLeft) * clamped
    val waveEnd = (splitX - 10f).coerceAtLeast(barLeft)
    val amp = 6.2f
    val freq = 0.085f

    val wavePath = Path().apply {
        moveTo(barLeft, centerY)
        var x = barLeft
        while (x <= waveEnd) {
            val y = centerY + sin((x - barLeft) * freq) * amp
            lineTo(x, y)
            x += 3f
        }
        lineTo(waveEnd, centerY + sin((waveEnd - barLeft) * freq) * amp)
    }
    val wavePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = activeColor
        style = Paint.Style.STROKE
        strokeWidth = 5.4f
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    canvas.drawPath(wavePath, wavePaint)

    val trackStart = (splitX + 10f).coerceAtMost(barRight)
    if (trackStart < barRight) {
        val trackPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = trackColor
            style = Paint.Style.STROKE
            strokeWidth = 5f
            strokeCap = Paint.Cap.ROUND
        }
        canvas.drawLine(trackStart, centerY, barRight, centerY, trackPaint)
    }

    val thumbRect = RectF(splitX - 3.6f, centerY - 12f, splitX + 3.6f, centerY + 12f)
    canvas.drawRoundRect(thumbRect, 3.6f, 3.6f, fillPaint(activeColor))
}

private fun drawPillChip(
    canvas: Canvas,
    text: String,
    textPaint: Paint,
    bgColor: Int,
    left: Float,
    centerY: Float,
    padH: Float,
    height: Float,
): Float {
    val textW = textPaint.measureText(text)
    val width = textW + padH * 2f
    val rect = RectF(left, centerY - height / 2f, left + width, centerY + height / 2f)
    canvas.drawRoundRect(rect, height / 2f, height / 2f, fillPaint(bgColor))
    val baselineOffset = -(textPaint.ascent() + textPaint.descent()) / 2f
    canvas.drawText(text, left + padH, centerY + baselineOffset, textPaint)
    return width
}

private fun measureTinqueWatermarkWidth(fonts: ShareFonts, scale: Float = 1f): Float {
    val iconSize = 28f * scale
    val iconGap = 11f * scale
    val textW = fonts.heavy(26f * scale, Color.WHITE, tracking = -0.015f).measureText("Tinque")
    return iconSize + iconGap + textW
}

/**
 * Draws the Tinque icon + wordmark imprinted directly without a pill background.
 */
private fun drawTinqueWatermark(
    canvas: Canvas,
    context: Context,
    fonts: ShareFonts,
    color: Int,
    right: Float,
    centerY: Float,
    scale: Float = 1f,
) {
    val label = "Tinque"
    val tinted = ColorUtils.setAlphaComponent(color, 204)
    val iconSize = 28f * scale
    val iconGap = 11f * scale
    val textPaint = fonts.heavy(26f * scale, tinted, tracking = -0.015f)
    val textW = textPaint.measureText(label)
    val left = right - iconSize - iconGap - textW

    val logo = runCatching { ResourcesCompat.getDrawable(context.resources, R.drawable.ic_logo, null) }.getOrNull()
    if (logo != null) {
        val logoLeft = left.toInt()
        val logoTop = (centerY - iconSize / 2f).toInt()
        logo.mutate().setTint(tinted)
        logo.setBounds(logoLeft, logoTop, (logoLeft + iconSize).toInt(), (logoTop + iconSize).toInt())
        logo.draw(canvas)
    }

    val baselineOffset = -(textPaint.ascent() + textPaint.descent()) / 2f
    canvas.drawText(label, left + iconSize + iconGap, centerY + baselineOffset, textPaint)
}

private fun ellipsised(text: String, paint: Paint, maxWidth: Float): String {
    if (maxWidth <= 0f || paint.measureText(text) <= maxWidth) return text
    var end = text.length
    while (end > 1 && paint.measureText(text.take(end) + "…") > maxWidth) end--
    return text.take(end).trimEnd() + "…"
}

private fun fillPaint(color: Int) = Paint(Paint.ANTI_ALIAS_FLAG).apply {
    this.color = color
    style = Paint.Style.FILL
}

private data class ProgressInfo(
    val fraction: Float,
    val elapsed: String,
    val total: String,
)

private fun resolveProgress(song: Song, positionMs: Long, durationMs: Long): ProgressInfo {
    val parsedDurationMs = parseDurationMs(song.durationText)
    val effectiveDuration = if (durationMs > 0L) durationMs else parsedDurationMs
    return if (effectiveDuration > 0L) {
        val effectivePos = if (positionMs > 0L) {
            positionMs.coerceIn(0L, effectiveDuration)
        } else {
            (effectiveDuration * 0.42f).toLong()
        }
        val fraction = (effectivePos.toFloat() / effectiveDuration.toFloat()).coerceIn(0.08f, 0.92f)
        ProgressInfo(
            fraction = fraction,
            elapsed = formatMs(effectivePos),
            total = formatMs(effectiveDuration),
        )
    } else {
        ProgressInfo(fraction = 0.42f, elapsed = "1:24", total = song.durationText?.takeIf { it.isNotBlank() } ?: "3:30")
    }
}

private fun parseDurationMs(text: String?): Long {
    if (text.isNullOrBlank()) return 0L
    val parts = text.trim().split(':').mapNotNull { it.toLongOrNull() }
    return when (parts.size) {
        2 -> (parts[0] * 60L + parts[1]) * 1000L
        3 -> (parts[0] * 3600L + parts[1] * 60L + parts[2]) * 1000L
        else -> 0L
    }
}

private fun formatMs(ms: Long): String {
    val totalSec = (ms / 1000L).coerceAtLeast(0L)
    val hours = totalSec / 3600L
    val mins = (totalSec % 3600L) / 60L
    val secs = totalSec % 60L
    return if (hours > 0L) {
        String.format(Locale.ROOT, "%d:%02d:%02d", hours, mins, secs)
    } else {
        String.format(Locale.ROOT, "%d:%02d", mins, secs)
    }
}

private class ShareFonts(context: Context) {
    private val heavyFace = font(context, R.font.sf_pro_display_heavy) ?: Typeface.DEFAULT_BOLD
    private val semiboldFace = font(context, R.font.sf_pro_display_semibold) ?: Typeface.DEFAULT_BOLD
    private val regularFace = font(context, R.font.sf_pro_display_regular) ?: Typeface.DEFAULT

    fun heavy(size: Float, color: Int, tracking: Float = -0.02f) = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = heavyFace
        textSize = size
        this.color = color
        letterSpacing = tracking
    }

    fun heavyTextPaint(size: Float, color: Int) = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = heavyFace
        textSize = size
        this.color = color
        letterSpacing = -0.02f
    }

    fun semibold(size: Float, color: Int) = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = semiboldFace
        textSize = size
        this.color = color
    }

    fun regular(size: Float, color: Int) = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = regularFace
        textSize = size
        this.color = color
    }

    private fun font(context: Context, id: Int): Typeface? =
        runCatching { ResourcesCompat.getFont(context, id) }.getOrNull()
}

private const val SQUARE_SIZE = 1080
private const val SHARE_ART_PX = 3000
