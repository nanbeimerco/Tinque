package com.music.bitchord.feature.songshare

import android.graphics.Bitmap
import android.graphics.Color
import androidx.core.graphics.ColorUtils
import androidx.palette.graphics.Palette

enum class SongShareCardStyle {
    FLOATING_DOCK,
    TONAL_SCRIM,
}

enum class SongShareCardTone {
    DARK,
    LIGHT,
}

data class SongShareCardConfig(
    val style: SongShareCardStyle = SongShareCardStyle.FLOATING_DOCK,
    val tone: SongShareCardTone = SongShareCardTone.DARK,
    val translucent: Boolean = true,
    val showWavy: Boolean = true,
    val showQuality: Boolean = true,
    val showAlbum: Boolean = true,
)

data class SongShareLinkCandidate(
    val videoId: String,
    val title: String,
    val artist: String,
    val durationText: String?,
    val thumbnailUrl: String?,
    val isRecommended: Boolean = false,
) {
    val url: String
        get() = "https://music.youtube.com/watch?v=$videoId"
}

/**
 * Dynamic Material 3 Expressive tonal roles derived from the artwork's seed hue.
 */
data class M3ExpressivePalette(
    val surface: Int,
    val surfaceContainerLow: Int,
    val surfaceContainer: Int,
    val surfaceContainerHigh: Int,
    val surfaceContainerHighest: Int,
    val onSurface: Int,
    val onSurfaceVariant: Int,
    val outlineVariant: Int,
    val primary: Int,
    val onPrimary: Int,
    val primaryContainer: Int,
    val onPrimaryContainer: Int,
    val secondaryContainer: Int,
    val onSecondaryContainer: Int,
    val tertiaryContainer: Int,
    val onTertiaryContainer: Int,
    val dockBg: Int,
    val dockBorder: Int,
    val scrimMid: Int,
    val scrimEnd: Int,
)

fun extractSeedHue(bitmap: Bitmap?): Float {
    if (bitmap == null) return DEFAULT_SEED_HUE
    return runCatching {
        val generated = Palette.from(bitmap).generate()
        val swatch = generated.vibrantSwatch
            ?: generated.lightVibrantSwatch
            ?: generated.darkVibrantSwatch
            ?: generated.dominantSwatch
        swatch?.hsl?.getOrNull(0) ?: DEFAULT_SEED_HUE
    }.getOrDefault(DEFAULT_SEED_HUE)
}

fun buildM3ExpressivePalette(
    seedHue: Float,
    isLight: Boolean,
    translucent: Boolean = true,
): M3ExpressivePalette {
    val h = ((seedHue % 360f) + 360f) % 360f
    val h2 = (h + 26f) % 360f
    val h3 = (h + 62f) % 360f
    val dockAlpha = if (translucent) 216 else 245
    return if (isLight) {
        M3ExpressivePalette(
            surface = hsl(h, 0.30f, 0.96f),
            surfaceContainerLow = hsl(h, 0.32f, 0.94f),
            surfaceContainer = hsl(h, 0.30f, 0.91f),
            surfaceContainerHigh = hsl(h, 0.28f, 0.88f),
            surfaceContainerHighest = hsl(h, 0.26f, 0.84f),
            onSurface = hsl(h, 0.22f, 0.13f),
            onSurfaceVariant = hsl(h, 0.16f, 0.30f),
            outlineVariant = hsl(h, 0.18f, 0.72f),
            primary = hsl(h, 0.72f, 0.40f),
            onPrimary = Color.WHITE,
            primaryContainer = hsl(h, 0.85f, 0.88f),
            onPrimaryContainer = hsl(h, 0.72f, 0.16f),
            secondaryContainer = hsl(h2, 0.52f, 0.86f),
            onSecondaryContainer = hsl(h2, 0.45f, 0.18f),
            tertiaryContainer = hsl(h3, 0.65f, 0.86f),
            onTertiaryContainer = hsl(h3, 0.58f, 0.18f),
            dockBg = ColorUtils.setAlphaComponent(hsl(h, 0.32f, 0.94f), dockAlpha),
            dockBorder = Color.argb(145, 255, 255, 255),
            scrimMid = ColorUtils.setAlphaComponent(hsl(h, 0.35f, 0.94f), 194),
            scrimEnd = ColorUtils.setAlphaComponent(hsl(h, 0.35f, 0.93f), 245),
        )
    } else {
        M3ExpressivePalette(
            surface = hsl(h, 0.18f, 0.10f),
            surfaceContainerLow = hsl(h, 0.18f, 0.13f),
            surfaceContainer = hsl(h, 0.20f, 0.16f),
            surfaceContainerHigh = hsl(h, 0.21f, 0.20f),
            surfaceContainerHighest = hsl(h, 0.22f, 0.25f),
            onSurface = hsl(h, 0.24f, 0.95f),
            onSurfaceVariant = hsl(h, 0.16f, 0.78f),
            outlineVariant = hsl(h, 0.16f, 0.36f),
            primary = hsl(h, 0.88f, 0.76f),
            onPrimary = hsl(h, 0.70f, 0.15f),
            primaryContainer = hsl(h, 0.46f, 0.24f),
            onPrimaryContainer = hsl(h, 0.90f, 0.93f),
            secondaryContainer = hsl(h2, 0.34f, 0.25f),
            onSecondaryContainer = hsl(h2, 0.65f, 0.91f),
            tertiaryContainer = hsl(h3, 0.42f, 0.28f),
            onTertiaryContainer = hsl(h3, 0.82f, 0.91f),
            dockBg = ColorUtils.setAlphaComponent(hsl(h, 0.22f, 0.13f), dockAlpha),
            dockBorder = Color.argb(38, 255, 255, 255),
            scrimMid = ColorUtils.setAlphaComponent(hsl(h, 0.24f, 0.10f), 184),
            scrimEnd = ColorUtils.setAlphaComponent(hsl(h, 0.24f, 0.08f), 242),
        )
    }
}

private fun hsl(hue: Float, sat: Float, lightness: Float): Int =
    ColorUtils.HSLToColor(floatArrayOf(hue, sat, lightness))

private const val DEFAULT_SEED_HUE = 348f
