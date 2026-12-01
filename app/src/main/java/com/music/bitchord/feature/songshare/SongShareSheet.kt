package com.music.bitchord.feature.songshare

import android.graphics.Bitmap
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.IosShare
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.music.bitchord.R
import com.music.bitchord.data.NerdStats
import com.music.bitchord.data.model.Song
import com.music.bitchord.data.settings.AppSettings
import com.music.bitchord.feature.localsongactions.data.LocalSongMetadataRetriever
import kotlinx.coroutines.launch
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SongShareSheet(
    song: Song,
    playbackPositionMs: Long,
    playbackDurationMs: Long,
    onDismissRequest: () -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val clipboard = LocalClipboardManager.current
    val keyboard = LocalSoftwareKeyboardController.current
    val offlineMode by AppSettings.offlineMode.collectAsStateWithLifecycle()
    val nerdSnapshot by NerdStats.current.collectAsStateWithLifecycle()

    var config by remember(song.videoId, song.localUri) { mutableStateOf(SongShareCardConfig()) }
    var artworkBitmap by remember(song.videoId, song.localUri) { mutableStateOf<Bitmap?>(null) }
    var seedHue by remember(song.videoId, song.localUri) { mutableStateOf(348f) }
    var qualityLabel by remember(song.videoId, song.localUri) { mutableStateOf<String?>(null) }
    var cardBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var isExporting by remember { mutableStateOf(false) }
    var saved by remember(song.videoId, song.localUri) { mutableStateOf(false) }

    val initialCandidate = remember(song.videoId, song.localUri, song.localPath) {
        SongShareLinkSearch.initialCandidateFor(song)
    }
    var searchQuery by remember(song.videoId, song.localUri) {
        mutableStateOf(SongShareLinkSearch.defaultQueryFor(song))
    }
    var searchTrigger by remember(song.videoId, song.localUri) { mutableIntStateOf(0) }
    var isSearching by remember(song.videoId, song.localUri) { mutableStateOf(false) }
    var searchFailed by remember(song.videoId, song.localUri) { mutableStateOf(false) }
    var candidates by remember(song.videoId, song.localUri) {
        mutableStateOf(listOfNotNull(initialCandidate))
    }
    var selectedCandidate by remember(song.videoId, song.localUri) {
        mutableStateOf<SongShareLinkCandidate?>(initialCandidate)
    }

    LaunchedEffect(song.videoId, song.localUri, song.thumbnailUrl) {
        val loaded = loadShareArtworkBitmap(context, song)
        artworkBitmap = loaded
        seedHue = extractSeedHue(loaded)
    }

    LaunchedEffect(song.videoId, song.localUri, nerdSnapshot, playbackDurationMs) {
        qualityLabel = resolveQualityLabel(
            context = context,
            song = song,
            snapshot = nerdSnapshot.takeIf { playbackDurationMs > 0L },
        )
    }

    val palette = remember(seedHue, config.tone, config.translucent) {
        buildM3ExpressivePalette(
            seedHue = seedHue,
            isLight = config.tone == SongShareCardTone.LIGHT,
            translucent = config.translucent,
        )
    }

    LaunchedEffect(song, artworkBitmap, palette, config, qualityLabel, playbackPositionMs, playbackDurationMs) {
        cardBitmap = renderSongShareCard(
            context = context,
            song = song,
            artwork = artworkBitmap,
            palette = palette,
            config = config,
            qualityLabel = qualityLabel,
            positionMs = playbackPositionMs,
            durationMs = playbackDurationMs,
            renderScale = PREVIEW_RENDER_SCALE,
        )
    }

    LaunchedEffect(song.videoId, song.localUri, searchTrigger, offlineMode) {
        if (offlineMode) {
            isSearching = false
            searchFailed = false
            candidates = listOfNotNull(initialCandidate)
            return@LaunchedEffect
        }
        isSearching = true
        searchFailed = false
        val result = SongShareLinkSearch.searchCandidates(song, searchQuery)
        result.onSuccess { fetched ->
            val merged = (listOfNotNull(initialCandidate) + fetched).distinctBy { it.videoId }
            candidates = merged
            if (selectedCandidate == null && searchTrigger == 0) {
                selectedCandidate = merged.firstOrNull { it.isRecommended } ?: merged.firstOrNull()
            } else if (selectedCandidate != null) {
                val keepId = selectedCandidate?.videoId
                if (keepId != null && merged.none { it.videoId == keepId }) {
                    selectedCandidate = merged.firstOrNull { it.isRecommended } ?: merged.firstOrNull()
                }
            }
        }.onFailure {
            searchFailed = true
            candidates = listOfNotNull(initialCandidate)
        }
        isSearching = false
    }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        containerColor = Color(palette.surfaceContainerLow),
        contentColor = Color(palette.onSurface),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp),
            ) {
                Text(
                    text = stringResource(R.string.share_song),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(palette.onSurface),
                )
                Text(
                    text = stringResource(R.string.share_song_subtitle),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(palette.onSurfaceVariant),
                )
                Spacer(Modifier.height(14.dp))

                // Card preview stage (1:1 square)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(Color(palette.surface))
                        .border(1.dp, Color(palette.outlineVariant).copy(alpha = 0.45f), RoundedCornerShape(22.dp))
                        .padding(10.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.68f)
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center,
                    ) {
                        val bmp = cardBitmap
                        if (bmp != null) {
                            Image(
                                bitmap = bmp.asImageBitmap(),
                                contentDescription = song.title,
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.fillMaxSize(),
                            )
                        } else {
                            CircularProgressIndicator(color = Color(palette.primary))
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))

                // Connected M3 Expressive Style Selector
                StyleSegmentedSelector(
                    selected = config.style,
                    palette = palette,
                    onSelect = { config = config.copy(style = it) },
                )

                Spacer(Modifier.height(10.dp))

                // Option chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    ShareOptionChip(
                        label = stringResource(
                            if (config.tone == SongShareCardTone.DARK) {
                                R.string.share_song_tone_dark
                            } else {
                                R.string.share_song_tone_light
                            },
                        ),
                        selected = config.tone == SongShareCardTone.LIGHT,
                        palette = palette,
                        onClick = {
                            config = config.copy(
                                tone = if (config.tone == SongShareCardTone.DARK) {
                                    SongShareCardTone.LIGHT
                                } else {
                                    SongShareCardTone.DARK
                                },
                            )
                        },
                    )
                    if (config.style == SongShareCardStyle.FLOATING_DOCK) {
                        ShareOptionChip(
                            label = stringResource(
                                if (config.translucent) {
                                    R.string.share_song_opt_translucent
                                } else {
                                    R.string.share_song_opt_solid
                                },
                            ),
                            selected = config.translucent,
                            palette = palette,
                            onClick = { config = config.copy(translucent = !config.translucent) },
                        )
                    }
                    ShareOptionChip(
                        label = stringResource(R.string.share_song_opt_wavy),
                        selected = config.showWavy,
                        palette = palette,
                        onClick = { config = config.copy(showWavy = !config.showWavy) },
                    )
                    if (qualityLabel != null) {
                        ShareOptionChip(
                            label = stringResource(R.string.share_song_opt_quality),
                            selected = config.showQuality,
                            palette = palette,
                            onClick = { config = config.copy(showQuality = !config.showQuality) },
                        )
                    }
                    if (!song.albumName.isNullOrBlank()) {
                        ShareOptionChip(
                            label = stringResource(R.string.share_song_opt_album),
                            selected = config.showAlbum,
                            palette = palette,
                            onClick = { config = config.copy(showAlbum = !config.showAlbum) },
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                // YouTube Music link picker
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(18.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFF0033)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(12.dp),
                        )
                    }
                    Text(
                        text = stringResource(R.string.share_song_ytm_section),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(palette.primary),
                    )
                    if (isSearching) {
                        CircularProgressIndicator(
                            strokeWidth = 2.dp,
                            color = Color(palette.primary),
                            modifier = Modifier.size(14.dp),
                        )
                    }
                }

                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    singleLine = true,
                    enabled = !offlineMode,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.share_song_ytm_search_hint),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    trailingIcon = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (searchQuery.isNotBlank()) {
                                IconButton(
                                    onClick = { searchQuery = "" },
                                    modifier = Modifier.size(34.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = stringResource(R.string.clear_search),
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                            }
                            IconButton(
                                enabled = !offlineMode && searchQuery.isNotBlank(),
                                onClick = {
                                    keyboard?.hide()
                                    searchTrigger++
                                },
                                modifier = Modifier.size(36.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = stringResource(R.string.search),
                                    tint = Color(palette.primary),
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                        }
                    },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(
                        onSearch = {
                            keyboard?.hide()
                            if (searchQuery.isNotBlank()) searchTrigger++
                        },
                    ),
                    shape = RoundedCornerShape(999.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color(palette.surfaceContainerHighest),
                        unfocusedContainerColor = Color(palette.surfaceContainerHighest),
                        disabledContainerColor = Color(palette.surfaceContainer),
                        focusedBorderColor = Color(palette.primary),
                        unfocusedBorderColor = Color.Transparent,
                        focusedTextColor = Color(palette.onSurface),
                        unfocusedTextColor = Color(palette.onSurface),
                        focusedPlaceholderColor = Color(palette.onSurfaceVariant),
                        unfocusedPlaceholderColor = Color(palette.onSurfaceVariant),
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(Modifier.height(10.dp))

                if (offlineMode) {
                    StatusMessageBox(
                        text = stringResource(R.string.share_song_ytm_offline),
                        palette = palette,
                    )
                } else if (isSearching && candidates.isEmpty()) {
                    StatusMessageBox(
                        text = stringResource(R.string.share_song_ytm_searching),
                        palette = palette,
                    )
                } else if (searchFailed && candidates.isEmpty()) {
                    RetryMessageBox(
                        text = stringResource(R.string.share_song_ytm_error),
                        palette = palette,
                        onRetry = { searchTrigger++ },
                    )
                } else if (!isSearching && candidates.isEmpty()) {
                    StatusMessageBox(
                        text = stringResource(R.string.share_song_ytm_empty),
                        palette = palette,
                    )
                }

                Spacer(Modifier.height(6.dp))

                // ExpressiveGroup candidate rows + "No link" row
                val totalRows = candidates.size + 1
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    candidates.forEachIndexed { index, candidate ->
                        val isSelected = selectedCandidate?.videoId == candidate.videoId
                        CandidateGroupRow(
                            index = index,
                            totalCount = totalRows,
                            selected = isSelected,
                            candidate = candidate,
                            palette = palette,
                            onClick = { selectedCandidate = candidate },
                        )
                    }
                    NoLinkGroupRow(
                        index = candidates.size,
                        totalCount = totalRows,
                        selected = selectedCandidate == null,
                        palette = palette,
                        onClick = { selectedCandidate = null },
                    )
                }

                Spacer(Modifier.height(16.dp))
            }

            // Bottom pinned actions
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(palette.surfaceContainerLow))
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    FilledTonalButton(
                        enabled = cardBitmap != null && !saved && !isExporting,
                        onClick = {
                            scope.launch {
                                isExporting = true
                                val hiRes = renderSongShareCard(
                                    context = context,
                                    song = song,
                                    artwork = artworkBitmap,
                                    palette = palette,
                                    config = config,
                                    qualityLabel = qualityLabel,
                                    positionMs = playbackPositionMs,
                                    durationMs = playbackDurationMs,
                                    renderScale = EXPORT_RENDER_SCALE,
                                )
                                try {
                                    val ok = SongShareActions.saveCardToGallery(context, hiRes, song.title)
                                    saved = ok
                                    Toast.makeText(
                                        context,
                                        context.getString(
                                            if (ok) R.string.share_song_saved_toast else R.string.share_song_save_failed,
                                        ),
                                        Toast.LENGTH_SHORT,
                                    ).show()
                                } finally {
                                    hiRes.recycle()
                                    isExporting = false
                                }
                            }
                        },
                        shape = RoundedCornerShape(999.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = Color(palette.secondaryContainer),
                            contentColor = Color(palette.onSecondaryContainer),
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 11.dp),
                        modifier = Modifier.weight(1f),
                    ) {
                        Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = stringResource(if (saved) R.string.saved else R.string.share_song_save_image),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            fontWeight = FontWeight.Bold,
                        )
                    }

                    FilledTonalButton(
                        onClick = {
                            val toCopy = selectedCandidate?.url ?: SongShareActions.buildShareText(song, null)
                            clipboard.setText(AnnotatedString(toCopy))
                            Toast.makeText(
                                context,
                                context.getString(R.string.share_song_copied_toast),
                                Toast.LENGTH_SHORT,
                            ).show()
                        },
                        shape = RoundedCornerShape(999.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = Color(palette.secondaryContainer),
                            contentColor = Color(palette.onSecondaryContainer),
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 11.dp),
                        modifier = Modifier.weight(1f),
                    ) {
                        Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = stringResource(
                                if (selectedCandidate != null) {
                                    R.string.share_song_copy_link
                                } else {
                                    R.string.share_song_copy_text
                                },
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }

                Button(
                    enabled = cardBitmap != null && !isExporting,
                    onClick = {
                        scope.launch {
                            isExporting = true
                            val hiRes = renderSongShareCard(
                                context = context,
                                song = song,
                                artwork = artworkBitmap,
                                palette = palette,
                                config = config,
                                qualityLabel = qualityLabel,
                                positionMs = playbackPositionMs,
                                durationMs = playbackDurationMs,
                                renderScale = EXPORT_RENDER_SCALE,
                            )
                            try {
                                val uri = SongShareActions.cacheCardForSharing(context, hiRes)
                                if (uri == null) {
                                    Toast.makeText(
                                        context,
                                        context.getString(R.string.share_song_share_failed),
                                        Toast.LENGTH_SHORT,
                                    ).show()
                                    return@launch
                                }
                                val text = SongShareActions.buildShareText(song, selectedCandidate)
                                SongShareActions.launchShareIntent(context, uri, text)
                                onDismissRequest()
                            } finally {
                                hiRes.recycle()
                                isExporting = false
                            }
                        }
                    },
                    shape = RoundedCornerShape(999.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(palette.primary),
                        contentColor = Color(palette.onPrimary),
                    ),
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Icon(Icons.Rounded.IosShare, contentDescription = null, modifier = Modifier.size(19.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.share_song_action_share),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.ExtraBold,
                    )
                }
            }
        }
    }
}

@Composable
private fun StyleSegmentedSelector(
    selected: SongShareCardStyle,
    palette: M3ExpressivePalette,
    onSelect: (SongShareCardStyle) -> Unit,
) {
    val items = listOf(
        SongShareCardStyle.FLOATING_DOCK to stringResource(R.string.share_song_style_dock),
        SongShareCardStyle.TONAL_SCRIM to stringResource(R.string.share_song_style_scrim),
    )
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        items.forEachIndexed { index, (style, label) ->
            val isSelected = style == selected
            val shape = when {
                isSelected -> RoundedCornerShape(18.dp)
                index == 0 -> RoundedCornerShape(topStart = 18.dp, bottomStart = 18.dp, topEnd = 8.dp, bottomEnd = 8.dp)
                index == items.lastIndex -> RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp, topEnd = 18.dp, bottomEnd = 18.dp)
                else -> RoundedCornerShape(8.dp)
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(shape)
                    .background(Color(if (isSelected) palette.primary else palette.surfaceContainerHigh))
                    .clickable { onSelect(style) }
                    .padding(vertical = 10.dp, horizontal = 4.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(if (isSelected) palette.onPrimary else palette.onSurfaceVariant),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun ShareOptionChip(
    label: String,
    selected: Boolean,
    palette: M3ExpressivePalette,
    onClick: () -> Unit,
) {
    val shape = RoundedCornerShape(if (selected) 12.dp else 999.dp)
    Surface(
        shape = shape,
        color = Color(if (selected) palette.secondaryContainer else palette.surfaceContainer),
        border = if (selected) null else BorderStroke(1.dp, Color(palette.outlineVariant).copy(alpha = 0.6f)),
        modifier = Modifier.clickable(onClick = onClick),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = Color(if (selected) palette.onSecondaryContainer else palette.onSurfaceVariant),
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp),
        )
    }
}

@Composable
private fun CandidateGroupRow(
    index: Int,
    totalCount: Int,
    selected: Boolean,
    candidate: SongShareLinkCandidate,
    palette: M3ExpressivePalette,
    onClick: () -> Unit,
) {
    val thumb by produceState<Bitmap?>(initialValue = null, candidate.thumbnailUrl) {
        value = SongShareLinkSearch.fetchCandidateThumbnail(candidate.thumbnailUrl)
    }
    val shape = groupRowShape(index, totalCount, selected)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color(if (selected) palette.secondaryContainer else palette.surfaceContainer))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color(palette.surfaceContainerHighest)),
            contentAlignment = Alignment.Center,
        ) {
            val bmp = thumb
            if (bmp != null) {
                Image(
                    bitmap = bmp.asImageBitmap(),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
            } else {
                Text(
                    text = "♪",
                    color = Color(palette.onSurfaceVariant),
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = candidate.title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = Color(if (selected) palette.onSecondaryContainer else palette.onSurface),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            val sub = listOfNotNull(
                candidate.artist.takeIf { it.isNotBlank() },
                candidate.durationText?.takeIf { it.isNotBlank() },
            ).joinToString(" · ")
            if (sub.isNotBlank()) {
                Text(
                    text = sub,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(if (selected) palette.onSecondaryContainer else palette.onSurfaceVariant)
                        .copy(alpha = 0.85f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }

        if (candidate.isRecommended) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(Color(palette.tertiaryContainer))
                    .padding(horizontal = 8.dp, vertical = 3.dp),
            ) {
                Text(
                    text = stringResource(R.string.share_song_ytm_recommended),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(palette.onTertiaryContainer),
                )
            }
        }

        RadioDot(selected = selected, palette = palette)
    }
}

@Composable
private fun NoLinkGroupRow(
    index: Int,
    totalCount: Int,
    selected: Boolean,
    palette: M3ExpressivePalette,
    onClick: () -> Unit,
) {
    val shape = groupRowShape(index, totalCount, selected)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color(if (selected) palette.secondaryContainer else palette.surfaceContainer))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color(palette.surfaceContainerHighest)),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "—",
                color = Color(palette.onSurfaceVariant),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(R.string.share_song_ytm_no_link),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = Color(if (selected) palette.onSecondaryContainer else palette.onSurface),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = stringResource(R.string.share_song_ytm_no_link_sub),
                style = MaterialTheme.typography.bodySmall,
                color = Color(if (selected) palette.onSecondaryContainer else palette.onSurfaceVariant)
                    .copy(alpha = 0.85f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        RadioDot(selected = selected, palette = palette)
    }
}

@Composable
private fun RadioDot(selected: Boolean, palette: M3ExpressivePalette) {
    Box(
        modifier = Modifier
            .size(18.dp)
            .clip(CircleShape)
            .border(
                width = 2.dp,
                color = Color(if (selected) palette.primary else palette.outlineVariant),
                shape = CircleShape,
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (selected) {
            Box(
                modifier = Modifier
                    .size(9.dp)
                    .clip(CircleShape)
                    .background(Color(palette.primary)),
            )
        }
    }
}

@Composable
private fun StatusMessageBox(text: String, palette: M3ExpressivePalette) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color(palette.surfaceContainer))
            .padding(horizontal = 12.dp, vertical = 10.dp),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = Color(palette.onSurfaceVariant),
        )
    }
}

@Composable
private fun RetryMessageBox(
    text: String,
    palette: M3ExpressivePalette,
    onRetry: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color(palette.surfaceContainer))
            .clickable(onClick = onRetry)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = Color(palette.onSurfaceVariant),
            modifier = Modifier.weight(1f),
        )
        Spacer(Modifier.width(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Rounded.Refresh,
                contentDescription = null,
                tint = Color(palette.primary),
                modifier = Modifier.size(16.dp),
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = stringResource(R.string.retry),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = Color(palette.primary),
            )
        }
    }
}

private fun groupRowShape(index: Int, totalCount: Int, selected: Boolean): RoundedCornerShape {
    if (selected || totalCount <= 1) return RoundedCornerShape(20.dp)
    return when (index) {
        0 -> RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 6.dp, bottomEnd = 6.dp)
        totalCount - 1 -> RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp, bottomStart = 20.dp, bottomEnd = 20.dp)
        else -> RoundedCornerShape(6.dp)
    }
}

private suspend fun resolveQualityLabel(
    context: android.content.Context,
    song: Song,
    snapshot: NerdStats.Snapshot?,
): String? {
    if (snapshot != null) {
        val codec = codecDisplayName(snapshot.mimeType)
        val rate = snapshot.sampleRateHz?.let { hz ->
            if (hz % 1000 == 0) "${hz / 1000}kHz" else String.format(Locale.US, "%.1fkHz", hz / 1000.0)
        }
        val depth = snapshot.bitDepth?.let { "${it}-bit" }
        val kbps = snapshot.bitrateKbps?.let { "${it}kbps" }
        val detail = when {
            snapshot.isLossless && rate != null && depth != null -> "$rate / $depth"
            snapshot.isLossless && rate != null -> rate
            kbps != null -> kbps
            else -> null
        }
        val combined = listOfNotNull(codec, detail).joinToString(" · ")
        if (combined.isNotBlank()) return combined
    }

    if (!song.localUri.isNullOrBlank() || !song.localPath.isNullOrBlank()) {
        val meta = runCatching { LocalSongMetadataRetriever.retrieve(context, song) }.getOrNull()
        if (meta != null) {
            val detail = if (meta.isLossless) {
                meta.sampleRate ?: meta.bitrate
            } else {
                meta.bitrate ?: meta.sampleRate
            }
            val combined = listOfNotNull(
                meta.format?.takeIf { it.isNotBlank() },
                detail?.takeIf { it.isNotBlank() },
            ).joinToString(" · ")
            if (combined.isNotBlank()) return combined
        }
    }
    return null
}

private fun codecDisplayName(mime: String?): String? {
    if (mime.isNullOrBlank()) return null
    val sub = mime.substringAfter('/').lowercase(Locale.ROOT)
    return when {
        sub.contains("flac") -> "FLAC"
        sub.contains("alac") -> "ALAC"
        sub.contains("opus") -> "Opus"
        sub.contains("aac") || sub.contains("mp4a") -> "AAC"
        sub.contains("mpeg") || sub.contains("mp3") -> "MP3"
        sub.contains("vorbis") -> "Vorbis"
        sub.contains("eac3") -> "Dolby"
        sub.contains("wav") || sub.contains("pcm") -> "PCM"
        else -> sub.uppercase(Locale.ROOT).take(8)
    }
}
