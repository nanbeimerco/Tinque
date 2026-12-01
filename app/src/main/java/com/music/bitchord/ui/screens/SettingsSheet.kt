package com.music.bitchord.ui.screens

import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import com.music.bitchord.ui.components.GlassAlertDialog
import com.music.bitchord.data.settings.DEFAULT_GLASS_SHADE
import androidx.compose.material.icons.rounded.Contrast
import com.music.bitchord.data.settings.DEFAULT_GLASS_CLARITY
import com.music.bitchord.data.settings.GlassRenderStyle
import android.Manifest
import android.content.Context
import android.content.Intent
import android.media.audiofx.AudioEffect
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Notes
import androidx.compose.material.icons.automirrored.rounded.PlaylistAdd
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.rounded.Album
import androidx.compose.material.icons.rounded.AudioFile
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BlurOff
import androidx.compose.material.icons.rounded.BlurOn
import androidx.compose.material.icons.rounded.Brightness4
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Cast
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.NotificationsOff
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.FolderSpecial
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Dns
import androidx.compose.material.icons.rounded.FastForward
import androidx.compose.material.icons.rounded.FastRewind
import androidx.compose.material.icons.rounded.FileDownload
import androidx.compose.material.icons.rounded.FileUpload
import androidx.compose.material.icons.rounded.DragHandle
import androidx.compose.material.icons.rounded.FilterAlt
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.FolderOff
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.Gradient
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.LocalOffer
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.MotionPhotosOff
import androidx.compose.material.icons.rounded.Opacity
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlaylistPlay
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.TextFields
import androidx.compose.material.icons.rounded.SmartDisplay
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.ScreenRotation
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.SurroundSound
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.ViewStream
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Waves
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.material.icons.rounded.Animation
import androidx.compose.material.icons.rounded.Bluetooth
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.RadioButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import com.music.bitchord.data.lyrics.align.OnDeviceLyricsAlignerModel
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.OutlinedTextField
import com.music.bitchord.feature.localmusic.domain.model.LocalFolder
import com.music.bitchord.feature.localmusic.ui.components.BlacklistedFoldersSheet
import com.music.bitchord.feature.localmusic.ui.components.RecommendationExcludedFoldersSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.compose.LocalLifecycleOwner
import android.content.pm.PackageManager
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.SingletonImageLoader
import coil3.compose.AsyncImage
import com.music.bitchord.ui.components.isGlassSupported
import com.music.bitchord.ui.components.languageDisplayNameRes
import com.music.bitchord.ui.components.thumbnailBorder
import com.music.bitchord.ui.components.FastScroller
import com.music.bitchord.ui.icons.BitChordIcons
import com.music.bitchord.ui.performance.resolvePerformanceRefreshRate
import com.music.bitchord.ui.performance.supportedPerformanceRefreshRates
import com.music.bitchord.data.model.Account
import com.music.bitchord.data.LocalMediaRepository
import com.music.bitchord.data.scrobbling.LastFM
import com.music.bitchord.data.settings.AppSettings
import com.music.bitchord.data.settings.LocalLibraryTab
import com.music.bitchord.data.settings.LauncherIcon
import com.music.bitchord.data.settings.SeekButtonMode
import com.music.bitchord.data.settings.MAX_PLAYER_ARTWORK_BLUR_DP
import com.music.bitchord.data.settings.MainNavigationTab
import com.music.bitchord.data.settings.PlayerControl
import com.music.bitchord.data.settings.PlayerQuickAction
import com.music.bitchord.data.settings.PlayerDetailsAction
import com.music.bitchord.data.settings.ScreenOrientationMode
import com.music.bitchord.data.settings.OutputPcmMode
import com.music.bitchord.data.settings.LyricsTextAlignment
import com.music.bitchord.playback.AudioOutputStatus
import com.music.bitchord.R
import com.music.bitchord.data.settings.ThemeMode
import com.music.bitchord.data.settings.PillMotionStyle
import com.music.bitchord.data.stats.Backup
import com.music.bitchord.feature.localmusic.data.LocalPlaylistStore
import com.music.bitchord.feature.localmusic.data.M3uImportException
import com.music.bitchord.feature.localmusic.data.M3uImportFailure
import com.music.bitchord.feature.localmusic.data.M3uPlaylistImporter
import com.music.bitchord.feature.localmusic.data.CueSheetImporter
import com.music.bitchord.feature.localmusic.data.PreparedM3uImport
import com.music.bitchord.feature.localmusic.data.MusicoletBackupImporter
import com.music.bitchord.feature.localmusic.data.MusicoletImportException
import com.music.bitchord.feature.localmusic.data.MusicoletImportFailure
import com.music.bitchord.feature.localmusic.data.PreparedMusicoletBackup
import com.music.bitchord.feature.homeai.LocalHomeAi
import com.music.bitchord.feature.homeai.Music2EmoDownloadDialog
import com.music.bitchord.feature.homeai.Music2EmoDownloadErrorDialog
import com.music.bitchord.feature.homeai.Music2EmoDownloadProgressDialog
import com.music.bitchord.ui.player.fullBleedArtworkAvailable
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Locale
import kotlin.math.roundToInt

internal data class SettingsSearchEntry(
    val title: String,
    val subtitle: String,
    val keywords: List<String> = emptyList(),
    val checked: Boolean? = null,
    val valueLabel: String? = null,
    val sliderValue: Float? = null,
    val sliderValueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    val sliderSteps: Int = 0,
    val onSliderValueChange: ((Float) -> Unit)? = null,
    val enabled: Boolean = true,
    val activate: () -> Unit,
)

/**
 * Some of the search entries, built outside [SettingsScreen]: that function is
 * at the JVM's 64 KB method limit, so entries that only need their own setting
 * live here.
 */
@Composable
private fun motionAndNavSearchEntries(): List<SettingsSearchEntry> {
    val reduceAnimation by AppSettings.reduceAnimation.collectAsStateWithLifecycle()
    val reduceDynamicBlur by AppSettings.reduceDynamicBlur.collectAsStateWithLifecycle()
    val classicNavBar by AppSettings.classicNavBar.collectAsStateWithLifecycle()
    val lockBottomBarExpanded by AppSettings.lockBottomBarExpanded.collectAsStateWithLifecycle()
    val integrateStandaloneTab by AppSettings.integrateStandaloneTab.collectAsStateWithLifecycle()
    val hideNavBarLabels by AppSettings.hideNavigationBarLabels.collectAsStateWithLifecycle()
    val useLucideTabIcons by AppSettings.useLucideTabIcons.collectAsStateWithLifecycle()
    val legacyMeshGradient by AppSettings.legacyMeshGradient.collectAsStateWithLifecycle()
    return listOf(
        SettingsSearchEntry(stringResource(R.string.reduce_animation), stringResource(R.string.reduce_animation_subtitle), listOf("animation", "reduce", "アニメーション"), reduceAnimation) { AppSettings.setReduceAnimation(!reduceAnimation) },
        SettingsSearchEntry(stringResource(R.string.reduce_dynamic_blur), stringResource(R.string.reduce_dynamic_blur_subtitle), listOf("blur", "ぼかし", "performance", "動的"), reduceDynamicBlur) { AppSettings.setReduceDynamicBlur(!reduceDynamicBlur) },
        SettingsSearchEntry(stringResource(R.string.classic_nav_bar), stringResource(R.string.classic_nav_bar_subtitle), listOf("navigation", "nav bar", "ナビゲーション", "classic"), classicNavBar) { AppSettings.setClassicNavBar(!classicNavBar) },
        SettingsSearchEntry(stringResource(R.string.lock_bottom_bar_expanded), stringResource(R.string.lock_bottom_bar_expanded_subtitle), listOf("bottom bar", "floating", "expanded", "固定", "ボトムバー", "展開"), lockBottomBarExpanded) { AppSettings.setLockBottomBarExpanded(!lockBottomBarExpanded) },
        SettingsSearchEntry(stringResource(R.string.integrate_standalone_tab), stringResource(R.string.integrate_standalone_tab_subtitle), listOf("bottom bar", "floating", "tab", "integrate", "一体化", "統合", "タブ"), integrateStandaloneTab) { AppSettings.setIntegrateStandaloneTab(!integrateStandaloneTab) },
        SettingsSearchEntry(stringResource(R.string.hide_nav_bar_labels), stringResource(R.string.hide_nav_bar_labels_subtitle), listOf("navigation", "nav bar", "label", "ラベル", "ナビゲーション"), hideNavBarLabels) { AppSettings.setHideNavigationBarLabels(!hideNavBarLabels) },
        SettingsSearchEntry(stringResource(R.string.use_lucide_tab_icons), stringResource(R.string.use_lucide_tab_icons_subtitle), listOf("lucide", "tab", "icon", "アイコン", "タブバー", "ナビゲーション"), useLucideTabIcons) { AppSettings.setUseLucideTabIcons(!useLucideTabIcons) },
        SettingsSearchEntry(stringResource(R.string.legacy_mesh_gradient), stringResource(R.string.legacy_mesh_gradient_subtitle), listOf("theme", "gradient", "テーマ", "グラデーション"), legacyMeshGradient) { AppSettings.setLegacyMeshGradient(!legacyMeshGradient) },
    )
}

@Composable
private fun autoplayExtraSearchEntries(
    onOpenMusic2Emo: () -> Unit,
    onOpenExcludedFolders: () -> Unit,
): List<SettingsSearchEntry> {
    val excludeInstrumentals by AppSettings.excludeInstrumentalsInAutoplay.collectAsStateWithLifecycle()
    val excludeInstrumentalsMixes by AppSettings.excludeInstrumentalsInHomeMixes.collectAsStateWithLifecycle()
    val excludeInstrumentalsAiShelves by AppSettings.excludeInstrumentalsInHomeAiShelves.collectAsStateWithLifecycle()
    val excludedFolders by AppSettings.recommendationExcludedFolders.collectAsStateWithLifecycle()
    return listOf(
        SettingsSearchEntry(
            stringResource(R.string.exclude_instrumentals_autoplay),
            stringResource(R.string.exclude_instrumentals_autoplay_subtitle),
            listOf("autoplay", "instrumental", "vocal", "karaoke", "オフボーカル", "インスト", "オートプレイ"),
            excludeInstrumentals,
        ) { AppSettings.setExcludeInstrumentalsInAutoplay(!excludeInstrumentals) },
        SettingsSearchEntry(
            stringResource(R.string.exclude_instrumentals_home_mixes),
            stringResource(R.string.exclude_instrumentals_home_mixes_subtitle),
            listOf("home", "mix", "instrumental", "vocal", "karaoke", "ミックス", "あなたへのミックス", "インスト", "オフボーカル"),
            excludeInstrumentalsMixes,
        ) { AppSettings.setExcludeInstrumentalsInHomeMixes(!excludeInstrumentalsMixes) },
        SettingsSearchEntry(
            stringResource(R.string.exclude_instrumentals_home_ai_shelves),
            stringResource(R.string.exclude_instrumentals_home_ai_shelves_subtitle),
            listOf("home", "ai", "mood", "instrumental", "vocal", "karaoke", "こんな曲も好きかも", "気分", "落ち着く", "インスト", "オフボーカル"),
            excludeInstrumentalsAiShelves,
        ) { AppSettings.setExcludeInstrumentalsInHomeAiShelves(!excludeInstrumentalsAiShelves) },
        SettingsSearchEntry(
            title = stringResource(R.string.home_ai_settings_title),
            subtitle = stringResource(R.string.home_ai_settings_not_installed),
            keywords = listOf("ai", "music2emo", "mood", "vocal", "reanalyze", "ムード", "解析", "再解析", "落ち着く", "気分", "モデル"),
            activate = onOpenMusic2Emo,
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.recommendation_excluded_folders),
            subtitle = if (excludedFolders.isNotEmpty()) {
                stringResource(R.string.recommendation_excluded_folders_count, excludedFolders.size)
            } else {
                stringResource(R.string.recommendation_excluded_folders_subtitle)
            },
            keywords = listOf("folder", "exclude", "recommendation", "toeic", "study", "home", "heat", "mix", "autoplay", "フォルダ", "除外", "おすすめ", "ヒート", "ミックス", "語学"),
            activate = onOpenExcludedFolders,
        ),
    )
}

@Composable
private fun playbackAudioEffectsSearchEntries(
    onOpenDownmix: () -> Unit,
): List<SettingsSearchEntry> {
    val spatialAudio by AppSettings.spatialAudio.collectAsStateWithLifecycle()
    val parametricEqEnabled by AppSettings.parametricEqEnabled.collectAsStateWithLifecycle()
    val reverbEnabled by AppSettings.reverbEnabled.collectAsStateWithLifecycle()
    val hideLosslessLabel by AppSettings.hideLosslessLabel.collectAsStateWithLifecycle()
    return listOf(
        SettingsSearchEntry(stringResource(R.string.hide_lossless_label), stringResource(R.string.hide_lossless_label_subtitle), listOf("lossless", "quality", "ロスレス", "高音質"), hideLosslessLabel) { AppSettings.setHideLosslessLabel(!hideLosslessLabel) },
        SettingsSearchEntry(stringResource(R.string.spatial_audio), stringResource(R.string.spatial_audio_subtitle), listOf("spatial", "空間オーディオ"), spatialAudio) { AppSettings.setSpatialAudio(!spatialAudio) },
        SettingsSearchEntry(stringResource(R.string.parametric_eq), stringResource(R.string.parametric_eq_subtitle), listOf("parametric", "equalizer", "frequency", "Q", "gain", "パラメトリック", "イコライザー", "周波数"), parametricEqEnabled) { AppSettings.setParametricEqEnabled(!parametricEqEnabled) },
        SettingsSearchEntry(stringResource(R.string.reverb), stringResource(R.string.reverb_subtitle), listOf("reverb", "room", "残響", "リバーブ"), reverbEnabled) { AppSettings.setReverbEnabled(!reverbEnabled) },
    ) + downmixSearchEntries(onOpenDownmix) + pauseOnOutputDeviceChangeSearchEntries()
}

@Composable
private fun pauseOnOutputDeviceChangeSearchEntries(): List<SettingsSearchEntry> {
    val pauseOnOutputDeviceChange by AppSettings.pauseOnOutputDeviceChange.collectAsStateWithLifecycle()
    return listOf(
        SettingsSearchEntry(
            title = stringResource(R.string.pause_on_output_device_change),
            subtitle = stringResource(R.string.pause_on_output_device_change_subtitle),
            keywords = listOf("output", "device", "usb", "dac", "bluetooth", "pause", "disconnect", "出力", "USB", "DAC", "一時停止", "切替"),
            checked = pauseOnOutputDeviceChange,
        ) { AppSettings.setPauseOnOutputDeviceChange(!pauseOnOutputDeviceChange) },
    )
}

/**
 * Grouped settings, in the shape phones have taught people to expect: inset
 * cards of rows, a leading glyph per row, the current value on the right, and a
 * plain-language footer under any group whose effect isn't obvious from its
 * title. Anything with more than two choices opens a sheet rather than pushing
 * a row of chips into the layout.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    /** The window's width, for the gates that depend on it. */
    windowWidth: Dp,
    /** And its height: the large-screen player choice needs both. */
    windowHeight: Dp = Dp.Unspecified,
    onOpenReplay: () -> Unit,
    onLyricsSources: () -> Unit,
    onAppLanguage: () -> Unit,
    onPreloadArtworkNow: () -> Unit,
    onPlayCueSheet: (List<com.music.bitchord.data.model.Song>) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    /** Whether the large "Settings" title has scrolled out of view — drives the top bar's title capsule. */
    onTitleScrolledAway: (Boolean) -> Unit = {},
) {
    val context = LocalContext.current
    val settingsScrollState = rememberScrollState()
    val titleThresholdPx = with(androidx.compose.ui.platform.LocalDensity.current) { 48.dp.toPx() }
    val titleScrolledAway by remember(titleThresholdPx) {
        androidx.compose.runtime.derivedStateOf { settingsScrollState.value > titleThresholdPx }
    }
    LaunchedEffect(titleScrolledAway) { onTitleScrolledAway(titleScrolledAway) }
    val popupOverlayPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
    ) {
        val granted = Settings.canDrawOverlays(context)
        AppSettings.setPopupExternalAudioPlayer(granted)
        if (!granted) {
            Toast.makeText(context, R.string.popup_overlay_access_not_granted, Toast.LENGTH_SHORT).show()
        }
    }
    val setPopupExternalAudioPlayerWithPermission: (Boolean) -> Unit = { enabled ->
        when {
            !enabled -> AppSettings.setPopupExternalAudioPlayer(false)
            Settings.canDrawOverlays(context) -> AppSettings.setPopupExternalAudioPlayer(true)
            else -> runCatching {
                popupOverlayPermissionLauncher.launch(
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:${context.packageName}"),
                    ),
                )
            }.onFailure {
                Toast.makeText(context, R.string.popup_overlay_access_not_granted, Toast.LENGTH_SHORT).show()
            }
        }
    }

    val skipSilence by AppSettings.skipSilence.collectAsStateWithLifecycle()
    val crossfadeSeconds by AppSettings.crossfadeSeconds.collectAsStateWithLifecycle()
    val doubleTapToSeek by AppSettings.doubleTapToSeek.collectAsStateWithLifecycle()
    val seekIntervalSeconds by AppSettings.seekIntervalSeconds.collectAsStateWithLifecycle()
    val recentlyPlayedThresholdSeconds by AppSettings.recentlyPlayedThresholdSeconds.collectAsStateWithLifecycle()
    val seekButtonMode by AppSettings.seekButtonMode.collectAsStateWithLifecycle()
    val hideSeekButtonLabels by AppSettings.hideSeekButtonLabels.collectAsStateWithLifecycle()
    val nerdStats by AppSettings.showNerdStats.collectAsStateWithLifecycle()
    val reduceAnimation by AppSettings.reduceAnimation.collectAsStateWithLifecycle()
    val reduceDynamicBlur by AppSettings.reduceDynamicBlur.collectAsStateWithLifecycle()
    val liquidGlass by AppSettings.liquidGlass.collectAsStateWithLifecycle()
    val liquidGlassBlurDp by AppSettings.liquidGlassBlurDp.collectAsStateWithLifecycle()
    val liquidGlassOpacity by AppSettings.liquidGlassOpacity.collectAsStateWithLifecycle()
    val glassRenderStyle by AppSettings.glassRenderStyle.collectAsStateWithLifecycle()
    val glassClarity by AppSettings.glassClarity.collectAsStateWithLifecycle()
    val glassShade by AppSettings.glassShade.collectAsStateWithLifecycle()
    val tintedGlass by AppSettings.tintedGlass.collectAsStateWithLifecycle()
    val tintedGlassAmount by AppSettings.tintedGlassAmount.collectAsStateWithLifecycle()
    val pillMotionStyle by AppSettings.pillMotionStyle.collectAsStateWithLifecycle()
    val classicNavBar by AppSettings.classicNavBar.collectAsStateWithLifecycle()
    val lockBottomBarExpanded by AppSettings.lockBottomBarExpanded.collectAsStateWithLifecycle()
    val integrateStandaloneTab by AppSettings.integrateStandaloneTab.collectAsStateWithLifecycle()
    val hideNavBarLabels by AppSettings.hideNavigationBarLabels.collectAsStateWithLifecycle()
    val useLucideTabIcons by AppSettings.useLucideTabIcons.collectAsStateWithLifecycle()
    val visibleMainTabs by AppSettings.visibleMainNavigationTabs.collectAsStateWithLifecycle()
    val mainTabOrder by AppSettings.mainNavigationTabOrder.collectAsStateWithLifecycle()
    val localTabs by AppSettings.visibleLocalLibraryTabs.collectAsStateWithLifecycle()
    val localTabOrder by AppSettings.localLibraryTabOrder.collectAsStateWithLifecycle()
    val localFolderHierarchy by AppSettings.localFolderHierarchy.collectAsStateWithLifecycle()
    val fullScreenCollectionArtwork by AppSettings.fullScreenCollectionArtwork.collectAsStateWithLifecycle()
    val hideCollectionTopBar by AppSettings.hideCollectionTopBar.collectAsStateWithLifecycle()
    val hideFloatingCollectionControls by AppSettings.hideFloatingCollectionControls.collectAsStateWithLifecycle()
    val frostedQueueManager by AppSettings.frostedQueueManager.collectAsStateWithLifecycle()
    val frostedPlayerDetails by AppSettings.frostedPlayerDetails.collectAsStateWithLifecycle()
    val frostedCompactLyrics by AppSettings.frostedCompactLyrics.collectAsStateWithLifecycle()
    val launcherIcon by AppSettings.launcherIcon.collectAsStateWithLifecycle()
    val artistsOpenAlbums by AppSettings.artistsOpenAlbums.collectAsStateWithLifecycle()
    val shuffleArtistAlbums by AppSettings.shuffleArtistAlbums.collectAsStateWithLifecycle()
    val onlineAlbumArtistArtwork by AppSettings.onlineAlbumArtistArtwork.collectAsStateWithLifecycle()
    val startupTab by AppSettings.startupTab.collectAsStateWithLifecycle()
    val quickActions by AppSettings.playerQuickActions.collectAsStateWithLifecycle()
    val hiddenPlayerDetailsActions by AppSettings.hiddenPlayerDetailsActions.collectAsStateWithLifecycle()
    val audioCutterEnabled by AppSettings.audioCutterEnabled.collectAsStateWithLifecycle()
    val artworkBackdropBlurDp by AppSettings.artworkBackdropBlurDp.collectAsStateWithLifecycle()
    val keepScreenOn by AppSettings.keepScreenOn.collectAsStateWithLifecycle()
    val keepScreenOnDuringLyrics by AppSettings.keepScreenOnDuringLyrics.collectAsStateWithLifecycle()
    val showStatusBar by AppSettings.showStatusBar.collectAsStateWithLifecycle()
    val showNavigationBar by AppSettings.showNavigationBar.collectAsStateWithLifecycle()
    val showPlayerDragHandle by AppSettings.showPlayerDragHandle.collectAsStateWithLifecycle()
    val quietMode by AppSettings.quietMode.collectAsStateWithLifecycle()
    val orientationMode by AppSettings.screenOrientationMode.collectAsStateWithLifecycle()
    val landscapePlayerLayout by AppSettings.landscapePlayerLayout.collectAsStateWithLifecycle()
    val portraitPlayerLayout by AppSettings.portraitPlayerLayout.collectAsStateWithLifecycle()
    val phoneLandscapeSplitPlayer by AppSettings.phoneLandscapeSplitPlayer.collectAsStateWithLifecycle()
    val favoriteUsesStar by AppSettings.favoriteUsesStar.collectAsStateWithLifecycle()
    val persistentLocalArtwork by AppSettings.persistentLocalArtwork.collectAsStateWithLifecycle()
    val resamplerCutoffHz by AppSettings.resamplerCutoffHz.collectAsStateWithLifecycle()
    val liquidGlassSupported = isGlassSupported()
    val lyricsBlur by AppSettings.lyricsBlur.collectAsStateWithLifecycle()
    val lyricsFontScale by AppSettings.lyricsFontScale.collectAsStateWithLifecycle()
    val lyricsTextAlignment by AppSettings.lyricsTextAlignment.collectAsStateWithLifecycle()
    val showLyricsFurigana by AppSettings.showLyricsFurigana.collectAsStateWithLifecycle()
    val autoFitOneLineLyrics by AppSettings.autoFitOneLineLyrics.collectAsStateWithLifecycle()
    val hideLyricsStatusText by AppSettings.hideLyricsStatusText.collectAsStateWithLifecycle()
    val hideLyricsSavedMessage by AppSettings.hideLyricsSavedMessage.collectAsStateWithLifecycle()
    val hideLyricsUnavailableLabel by AppSettings.hideLyricsUnavailableLabel.collectAsStateWithLifecycle()
    val hideLyricsGapNote by AppSettings.hideLyricsGapNote.collectAsStateWithLifecycle()
    val showLyricsPreviousControl by AppSettings.showLyricsPreviousControl.collectAsStateWithLifecycle()
    val showLyricsPlayPauseControl by AppSettings.showLyricsPlayPauseControl.collectAsStateWithLifecycle()
    val showLyricsNextControl by AppSettings.showLyricsNextControl.collectAsStateWithLifecycle()
    val lyricsTransportControlSize by AppSettings.lyricsTransportControlSize.collectAsStateWithLifecycle()
    val lyricsTransportControlsCentered by AppSettings.lyricsTransportControlsCentered.collectAsStateWithLifecycle()
    val artworkTapOpensLyrics by AppSettings.artworkTapOpensLyrics.collectAsStateWithLifecycle()
    val lyricsReplaceArtworkOnly by AppSettings.lyricsReplaceArtworkOnly.collectAsStateWithLifecycle()
    val showPlayerLyricsStrip by AppSettings.showPlayerLyricsStrip.collectAsStateWithLifecycle()
    val offlineMode by AppSettings.offlineMode.collectAsStateWithLifecycle()
    val youtubeMusicEnabled by AppSettings.youtubeMusicEnabled.collectAsStateWithLifecycle()
    val showTrackDurationInsteadOfRemaining by AppSettings.showTrackDurationInsteadOfRemaining.collectAsStateWithLifecycle()
    val popupExternalAudioPlayer by AppSettings.popupExternalAudioPlayer.collectAsStateWithLifecycle()
    val preventPlayAtZeroVolume by AppSettings.preventPlayAtZeroVolume.collectAsStateWithLifecycle()
    val pausePlaybackAtZeroVolume by AppSettings.pausePlaybackAtZeroVolume.collectAsStateWithLifecycle()
    val warnBeforeSpeakerPlayback by AppSettings.warnBeforeSpeakerPlayback.collectAsStateWithLifecycle()
    val useLibraryIconForPlaylistControl by AppSettings.useLibraryIconForPlaylistControl.collectAsStateWithLifecycle()
    val visiblePlayerControls by AppSettings.visiblePlayerControls.collectAsStateWithLifecycle()
    val playerControlOrder by AppSettings.playerControlOrder.collectAsStateWithLifecycle()
    val hidePlayerArtist by AppSettings.hidePlayerArtist.collectAsStateWithLifecycle()
    val homeHeatDailyMixBoost by AppSettings.homeHeatDailyMixBoost.collectAsStateWithLifecycle()
    val hideUnknownPlayerArtist by AppSettings.hideUnknownPlayerArtist.collectAsStateWithLifecycle()
    val centerPlayerTrackInfo by AppSettings.centerPlayerTrackInfo.collectAsStateWithLifecycle()
    val playerDetailsVerticalMenu by AppSettings.playerDetailsVerticalMenu.collectAsStateWithLifecycle()
    val preloadAlbumArtOnStartup by AppSettings.preloadAlbumArtOnStartup.collectAsStateWithLifecycle()
    val fullBleedArtwork by AppSettings.fullBleedArtwork.collectAsStateWithLifecycle()
    val keepOriginalArtworkAspectRatio by AppSettings.keepOriginalArtworkAspectRatio.collectAsStateWithLifecycle()
    val keepArtworkFullSizeWhenPaused by AppSettings.keepArtworkFullSizeWhenPaused.collectAsStateWithLifecycle()
    val legacyMeshGradient by AppSettings.legacyMeshGradient.collectAsStateWithLifecycle()
    val syncedLyrics by AppSettings.syncedLyrics.collectAsStateWithLifecycle()
    val autoEmbedLyrics by AppSettings.autoEmbedLyrics.collectAsStateWithLifecycle()
    val lyricsManualForLocal by AppSettings.lyricsManualForLocal.collectAsStateWithLifecycle()
    val lyricsSources by AppSettings.lyricsSources.collectAsStateWithLifecycle()
    val lyricsSourceOrder by AppSettings.lyricsSourceOrder.collectAsStateWithLifecycle()
    val showLyricsLogs by AppSettings.showLyricsLogs.collectAsStateWithLifecycle()
    val theme by AppSettings.themeMode.collectAsStateWithLifecycle()
    val matchButtonAccentToArtwork by AppSettings.matchButtonAccentToArtwork.collectAsStateWithLifecycle()
    val miniPlayerArtworkColor by AppSettings.miniPlayerArtworkColor.collectAsStateWithLifecycle()
    val miniPlayerPreviousButton by AppSettings.miniPlayerPreviousButton.collectAsStateWithLifecycle()
    val sessionId by AppSettings.audioSessionId.collectAsStateWithLifecycle()
    val outputPcmMode by AppSettings.outputPcmMode.collectAsStateWithLifecycle()
    val bitPerfectPlayback by AppSettings.bitPerfectPlayback.collectAsStateWithLifecycle()
    val preferUsbDac by AppSettings.preferUsbDac.collectAsStateWithLifecycle()
    val outputStatus by AudioOutputStatus.current.collectAsStateWithLifecycle()
    val bitPerfectOutputStatus = stringResource(
        if (outputStatus.bitPerfectMixerActive) R.string.bit_perfect_mixer_requested
        else R.string.bit_perfect_mixer_unavailable,
    )
    val audioFocusLevel by AppSettings.audioFocusLevel.collectAsStateWithLifecycle()
    val replayGenres by AppSettings.replayGenres.collectAsStateWithLifecycle()
    val stopOnTaskRemoved by AppSettings.stopOnTaskRemoved.collectAsStateWithLifecycle()
    val hideVolumeBar by AppSettings.hideVolumeBar.collectAsStateWithLifecycle()
    val songTrimEnabled by AppSettings.songTrimEnabled.collectAsStateWithLifecycle()
    val songTrimFirst by AppSettings.songTrimFirst.collectAsStateWithLifecycle()
    val betaPlayerLayout by AppSettings.betaPlayerLayout.collectAsStateWithLifecycle()
    val swipeToPlayNext by AppSettings.swipeToPlayNext.collectAsStateWithLifecycle()
    val dontRepeatSuggestions by AppSettings.dontRepeatSuggestions.collectAsStateWithLifecycle()
    val autoplaySource by AppSettings.autoplaySource.collectAsStateWithLifecycle()
    val filterNonMusicAudio by AppSettings.filterNonMusicAudio.collectAsStateWithLifecycle()
    val showPlaylistSongArtwork by AppSettings.showPlaylistSongArtwork.collectAsStateWithLifecycle()
    val highPerformanceMode by AppSettings.highPerformanceMode.collectAsStateWithLifecycle()
    val performanceRefreshRate by AppSettings.performanceRefreshRate.collectAsStateWithLifecycle()
    val currentDisplay = LocalView.current.display
    val supportedRefreshRates = remember(currentDisplay) {
        currentDisplay.supportedPerformanceRefreshRates()
    }
    val selectedPerformanceRefreshRate = remember(currentDisplay, performanceRefreshRate) {
        currentDisplay.resolvePerformanceRefreshRate(performanceRefreshRate)
    }
    var settingsSearchQuery by rememberSaveable { mutableStateOf("") }
    val settingsByCategory by AppSettings.settingsByCategory.collectAsStateWithLifecycle()
    var openSettingsCategoryName by rememberSaveable { mutableStateOf<String?>(null) }
    val openSettingsCategory = openSettingsCategoryName
        ?.let { name -> SettingsCategory.entries.firstOrNull { it.name == name } }
        ?.takeIf { settingsByCategory }
    var categoryListScroll by rememberSaveable { mutableStateOf(0) }
    val categoryScope = rememberCoroutineScope()
    // Off, every group shows as it always has; on, only the open category's.
    fun shows(category: SettingsCategory): Boolean = !settingsByCategory || openSettingsCategory == category
    fun closeSettingsCategory() {
        openSettingsCategoryName = null
        categoryScope.launch {
            androidx.compose.runtime.withFrameNanos { }
            settingsScrollState.scrollTo(categoryListScroll)
        }
    }
    androidx.activity.compose.BackHandler(enabled = openSettingsCategory != null) { closeSettingsCategory() }
    var showLauncherIconPicker by rememberSaveable { mutableStateOf(false) }
    var showPerformanceWarning by remember { mutableStateOf(false) }
    var music2EmoOpenRequest by remember { mutableIntStateOf(0) }
    var lyricsAiModelOpenRequest by remember { mutableIntStateOf(0) }
    var recommendationFoldersOpenRequest by remember { mutableIntStateOf(0) }
    var showDownmixSheet by remember { mutableStateOf(false) }

    val settingsSearchEntries = listOf(
        SettingsSearchEntry(stringResource(R.string.hide_lyrics_status_text), stringResource(R.string.hide_lyrics_status_text_subtitle), listOf("lyrics", "歌詞", "状態", "status"), hideLyricsStatusText) { AppSettings.setHideLyricsStatusText(!hideLyricsStatusText) },
        SettingsSearchEntry(stringResource(R.string.hide_lyrics_saved_message), stringResource(R.string.hide_lyrics_saved_message_subtitle), listOf("lyrics", "歌詞", "保存済み", "downloaded"), hideLyricsSavedMessage) { AppSettings.setHideLyricsSavedMessage(!hideLyricsSavedMessage) },
        SettingsSearchEntry(stringResource(R.string.hide_lyrics_unavailable_label), stringResource(R.string.hide_lyrics_unavailable_label_subtitle), listOf("lyrics", "歌詞", "ありません", "unavailable"), hideLyricsUnavailableLabel) { AppSettings.setHideLyricsUnavailableLabel(!hideLyricsUnavailableLabel) },
        SettingsSearchEntry(stringResource(R.string.hide_lyrics_gap_note), stringResource(R.string.hide_lyrics_gap_note_subtitle), listOf("lyrics", "歌詞", "音符", "gap", "instrumental"), hideLyricsGapNote) { AppSettings.setHideLyricsGapNote(!hideLyricsGapNote) },
        SettingsSearchEntry(
            stringResource(R.string.frosted_queue_manager),
            stringResource(R.string.frosted_queue_manager_subtitle),
            listOf("queue", "glass", "frosted", "blur", "再生キュー", "すりガラス", "ぼかし"),
            frostedQueueManager,
        ) { AppSettings.setFrostedQueueManager(!frostedQueueManager) },
        SettingsSearchEntry(
            stringResource(R.string.frosted_compact_lyrics),
            stringResource(R.string.frosted_compact_lyrics_subtitle),
            listOf("lyrics", "glass", "frosted", "歌詞", "すりガラス", "ぼかし"),
            frostedCompactLyrics,
        ) { AppSettings.setFrostedCompactLyrics(!frostedCompactLyrics) },
        SettingsSearchEntry(
            title = stringResource(R.string.app_icon),
            subtitle = stringResource(R.string.app_icon_subtitle),
            keywords = listOf("app icon", "launcher", "orange", "black", "pink", "アプリアイコン", "ホーム画面", "オレンジ", "黒", "ピンク"),
            valueLabel = com.music.bitchord.ui.components.launcherIconLabel(launcherIcon),
            activate = { showLauncherIconPicker = true },
        ),
        SettingsSearchEntry(
            stringResource(R.string.popup_external_audio_player),
            stringResource(R.string.popup_external_audio_player_subtitle),
            listOf("popup", "floating", "overlay", "external audio", "ポップアップ", "小窓", "重ねて表示"),
            popupExternalAudioPlayer,
        ) { setPopupExternalAudioPlayerWithPermission(!popupExternalAudioPlayer) },
        SettingsSearchEntry(stringResource(R.string.audio_cutter_enabled), stringResource(R.string.audio_cutter_enabled_subtitle), listOf("audio cutter", "cut", "edit", "オーディオカッター", "曲編集"), audioCutterEnabled) { AppSettings.setAudioCutterEnabled(!audioCutterEnabled) },
        SettingsSearchEntry(
            title = stringResource(R.string.artwork_backdrop_blur),
            subtitle = stringResource(R.string.artwork_backdrop_blur_subtitle),
            keywords = listOf("artwork", "background", "blur", "ぼかし", "背景", "アルバムアート"),
            valueLabel = stringResource(R.string.artwork_backdrop_blur_value, artworkBackdropBlurDp.roundToInt()),
            sliderValue = artworkBackdropBlurDp,
            sliderValueRange = 0f..MAX_PLAYER_ARTWORK_BLUR_DP,
            sliderSteps = 31,
            onSliderValueChange = AppSettings::setArtworkBackdropBlurDp,
            activate = {},
        ),
        SettingsSearchEntry(stringResource(R.string.offline_mode), stringResource(R.string.offline_mode_subtitle), listOf("offline", "オフライン", "通信"), offlineMode) { AppSettings.setOfflineMode(!offlineMode) },
        SettingsSearchEntry(
            stringResource(R.string.youtube_music_enabled),
            stringResource(R.string.youtube_music_enabled_subtitle),
            listOf("youtube", "youtube music", "ytmusic", "ネット検索", "オンライン音楽", "通信"),
            youtubeMusicEnabled,
        ) { AppSettings.setYoutubeMusicEnabled(!youtubeMusicEnabled) },
        SettingsSearchEntry(stringResource(R.string.keep_screen_on), stringResource(R.string.keep_screen_on_subtitle), listOf("screen", "display", "画面", "常時"), keepScreenOn) { AppSettings.setKeepScreenOn(!keepScreenOn) },
        SettingsSearchEntry(
            stringResource(R.string.keep_screen_on_during_lyrics),
            stringResource(R.string.keep_screen_on_during_lyrics_subtitle),
            listOf("lyrics", "screen", "stay awake", "歌詞", "画面", "消灯"),
            keepScreenOnDuringLyrics,
        ) { AppSettings.setKeepScreenOnDuringLyrics(!keepScreenOnDuringLyrics) },
        SettingsSearchEntry(
            stringResource(R.string.show_track_duration_instead_of_remaining),
            stringResource(R.string.show_track_duration_instead_of_remaining_subtitle),
            listOf("duration", "remaining", "time", "再生時間", "残り時間", "曲の長さ"),
            showTrackDurationInsteadOfRemaining,
        ) { AppSettings.setShowTrackDurationInsteadOfRemaining(!showTrackDurationInsteadOfRemaining) },
        SettingsSearchEntry(stringResource(R.string.show_status_bar), stringResource(R.string.show_status_bar_search_help), listOf("status bar", "ステータスバー", "battery", "電池"), showStatusBar) { AppSettings.setShowStatusBar(!showStatusBar) },
        SettingsSearchEntry(stringResource(R.string.show_navigation_bar), stringResource(R.string.show_navigation_bar_search_help), listOf("navigation bar", "ナビゲーションバー", "戻る", "home"), showNavigationBar) { AppSettings.setShowNavigationBar(!showNavigationBar) },
        SettingsSearchEntry(stringResource(R.string.show_player_drag_handle), stringResource(R.string.show_player_drag_handle_subtitle), listOf("drag handle", "grabber", "bar", "handle", "バー", "ハンドル", "プレイヤー", "ジャケット"), showPlayerDragHandle) { AppSettings.setShowPlayerDragHandle(!showPlayerDragHandle) },
        SettingsSearchEntry(stringResource(R.string.quiet_mode), stringResource(R.string.quiet_mode_subtitle), listOf("quiet", "notification", "通知", "ステータスバー", "集中", "immersive"), quietMode) { AppSettings.setQuietMode(!quietMode) },
        SettingsSearchEntry(stringResource(R.string.hide_player_artist), stringResource(R.string.hide_player_artist_subtitle), listOf("artist", "アーティスト", "player"), hidePlayerArtist) { AppSettings.setHidePlayerArtist(!hidePlayerArtist) },
        SettingsSearchEntry(stringResource(R.string.player_lyrics_strip), stringResource(R.string.player_lyrics_strip_subtitle), listOf("lyrics", "歌詞", "strip", "player"), showPlayerLyricsStrip) { AppSettings.setShowPlayerLyricsStrip(!showPlayerLyricsStrip) },
        SettingsSearchEntry(
            stringResource(R.string.lyrics_replace_artwork_only),
            stringResource(R.string.lyrics_replace_artwork_only_subtitle),
            listOf("lyrics", "歌詞", "artwork", "アルバムアート", "controls", "操作を残す"),
            lyricsReplaceArtworkOnly,
        ) { AppSettings.setLyricsReplaceArtworkOnly(!lyricsReplaceArtworkOnly) },
        SettingsSearchEntry(stringResource(R.string.skip_silence), stringResource(R.string.skip_silence_subtitle), listOf("silence", "無音", "再生"), skipSilence) { AppSettings.setSkipSilence(!skipSilence) },
        SettingsSearchEntry(
            title = stringResource(R.string.crossfade),
            subtitle = stringResource(R.string.crossfade_subtitle),
            keywords = listOf("crossfade", "fade", "transition", "クロスフェード", "曲間"),
            valueLabel = if (crossfadeSeconds == 0) stringResource(R.string.off)
                else stringResource(R.string.crossfade_value, crossfadeSeconds),
            sliderValue = crossfadeSeconds.toFloat(),
            sliderValueRange = 0f..AppSettings.MAX_CROSSFADE_SECONDS.toFloat(),
            sliderSteps = AppSettings.MAX_CROSSFADE_SECONDS - 1,
            onSliderValueChange = { AppSettings.setCrossfadeSeconds(it.roundToInt()) },
            activate = {},
        ),
        SettingsSearchEntry(stringResource(R.string.double_tap_to_seek), stringResource(R.string.double_tap_to_seek_subtitle), listOf("seek", "double tap", "シーク", "ダブルタップ"), doubleTapToSeek) { AppSettings.setDoubleTapToSeek(!doubleTapToSeek) },
        SettingsSearchEntry(
            title = stringResource(R.string.seek_interval),
            subtitle = stringResource(R.string.seek_interval_subtitle),
            keywords = listOf("seek", "seconds", "秒", "シーク", "ダブルタップ"),
            valueLabel = stringResource(R.string.seek_interval_value, seekIntervalSeconds),
            sliderValue = seekIntervalSeconds.toFloat(),
            sliderValueRange = 1f..60f,
            sliderSteps = 58,
            onSliderValueChange = { AppSettings.setSeekIntervalSeconds(it.roundToInt()) },
            activate = {},
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.recent_play_threshold),
            subtitle = stringResource(R.string.recent_play_threshold_subtitle),
            keywords = listOf("recent", "recently played", "play count", "再生履歴", "最近再生", "再生回数", "秒"),
            valueLabel = stringResource(R.string.recent_play_threshold_value, recentlyPlayedThresholdSeconds),
            sliderValue = recentlyPlayedThresholdSeconds.toFloat(),
            sliderValueRange = 0f..AppSettings.MAX_RECENT_PLAY_THRESHOLD_SECONDS.toFloat(),
            onSliderValueChange = { AppSettings.setRecentlyPlayedThresholdSeconds(it.roundToInt()) },
            activate = {},
        ),
        SettingsSearchEntry(
            stringResource(R.string.hide_seek_button_labels),
            stringResource(R.string.hide_seek_button_labels_subtitle),
            listOf("seek", "seconds", "label", "シーク", "秒数", "ラベル"),
            hideSeekButtonLabels,
        ) { AppSettings.setHideSeekButtonLabels(!hideSeekButtonLabels) },
        SettingsSearchEntry(
            stringResource(R.string.seek_button_mode),
            stringResource(R.string.seek_button_mode_subtitle),
            listOf("seek", "button", "15 minutes", "シーク", "ボタン"),
            valueLabel = stringResource(when (seekButtonMode) {
                SeekButtonMode.OFF -> R.string.seek_buttons_off
                SeekButtonMode.ALWAYS -> R.string.seek_buttons_always
                SeekButtonMode.LONG_TRACKS_ONLY -> R.string.seek_buttons_long_tracks
            }),
            activate = {
                AppSettings.setSeekButtonMode(
                    when (seekButtonMode) {
                        SeekButtonMode.OFF -> SeekButtonMode.ALWAYS
                        SeekButtonMode.ALWAYS -> SeekButtonMode.LONG_TRACKS_ONLY
                        SeekButtonMode.LONG_TRACKS_ONLY -> SeekButtonMode.OFF
                    },
                )
            },
        ),
        SettingsSearchEntry(stringResource(R.string.lyrics_furigana), stringResource(R.string.lyrics_furigana_subtitle), listOf("lyrics", "furigana", "ruby", "ふりがな", "ルビ"), showLyricsFurigana) { AppSettings.setShowLyricsFurigana(!showLyricsFurigana) },
        SettingsSearchEntry(stringResource(R.string.lyrics_auto_fit), stringResource(R.string.lyrics_auto_fit_subtitle), listOf("lyrics", "one line", "fit", "歌詞", "一行", "文字サイズ"), autoFitOneLineLyrics) { AppSettings.setAutoFitOneLineLyrics(!autoFitOneLineLyrics) },
        SettingsSearchEntry(stringResource(R.string.favorite_icon_star), stringResource(R.string.favorite_icon_star_subtitle), listOf("favorite", "star", "お気に入り", "星", "ハート"), favoriteUsesStar) { AppSettings.setFavoriteUsesStar(!favoriteUsesStar) },
        SettingsSearchEntry(stringResource(R.string.hide_unknown_player_artist), stringResource(R.string.hide_unknown_player_artist_subtitle), listOf("artist", "unknown", "アーティスト", "unknown artist"), hideUnknownPlayerArtist) { AppSettings.setHideUnknownPlayerArtist(!hideUnknownPlayerArtist) },
        SettingsSearchEntry(stringResource(R.string.center_player_track_info), stringResource(R.string.center_player_track_info_subtitle), listOf("center", "中央", "曲情報"), centerPlayerTrackInfo) { AppSettings.setCenterPlayerTrackInfo(!centerPlayerTrackInfo) },
        SettingsSearchEntry(stringResource(R.string.player_playlist_library_icon), stringResource(R.string.player_playlist_library_icon_subtitle), listOf("playlist", "library", "プレイリスト", "ライブラリ", "icon"), useLibraryIconForPlaylistControl) { AppSettings.setUseLibraryIconForPlaylistControl(!useLibraryIconForPlaylistControl) },
        SettingsSearchEntry(stringResource(R.string.prevent_play_at_zero_volume), stringResource(R.string.prevent_play_at_zero_volume_subtitle), listOf("volume", "音量", "zero", "0"), preventPlayAtZeroVolume) { AppSettings.setPreventPlayAtZeroVolume(!preventPlayAtZeroVolume) },
        SettingsSearchEntry(stringResource(R.string.pause_playback_at_zero_volume), stringResource(R.string.pause_playback_at_zero_volume_subtitle), listOf("volume", "音量", "zero", "0", "pause", "一時停止"), pausePlaybackAtZeroVolume) { AppSettings.setPausePlaybackAtZeroVolume(!pausePlaybackAtZeroVolume) },
        SettingsSearchEntry(stringResource(R.string.warn_before_speaker_playback), stringResource(R.string.warn_before_speaker_playback_subtitle), listOf("speaker", "warning", "alert", "スピーカー", "確認", "内蔵スピーカー"), warnBeforeSpeakerPlayback) { AppSettings.setWarnBeforeSpeakerPlayback(!warnBeforeSpeakerPlayback) },
        SettingsSearchEntry(stringResource(R.string.bit_perfect_playback), stringResource(R.string.bit_perfect_playback_subtitle), listOf("bitperfect", "bit-perfect", "bit perfect", "USB DAC", "PCM", "ビットパーフェクト", "音質"), bitPerfectPlayback) { AppSettings.setBitPerfectPlayback(!bitPerfectPlayback) },
        SettingsSearchEntry(stringResource(R.string.preload_album_art), stringResource(R.string.preload_album_art_subtitle), listOf("artwork", "album art", "preload", "先読み", "アルバムアート"), preloadAlbumArtOnStartup) { AppSettings.setPreloadAlbumArtOnStartup(!preloadAlbumArtOnStartup) },
        SettingsSearchEntry(stringResource(R.string.persistent_local_artwork), stringResource(R.string.persistent_local_artwork_subtitle), listOf("artwork", "album art", "storage", "画像", "ストレージ"), persistentLocalArtwork) { AppSettings.setPersistentLocalArtwork(!persistentLocalArtwork) },
        SettingsSearchEntry(stringResource(R.string.synced_lyrics), stringResource(R.string.synced_lyrics_subtitle), listOf("lyrics", "歌詞", "同期"), syncedLyrics) { AppSettings.setSyncedLyrics(!syncedLyrics) },
        SettingsSearchEntry(stringResource(R.string.blur_unfocused_lyrics), stringResource(R.string.blur_unfocused_lyrics_subtitle), listOf("lyrics", "歌詞", "blur", "ぼかし"), lyricsBlur) { AppSettings.setLyricsBlur(!lyricsBlur) },
        SettingsSearchEntry(stringResource(R.string.lyrics_manual_for_local_title), stringResource(R.string.lyrics_manual_for_local_subtitle), listOf("lyrics", "歌詞", "local", "ローカル", "自動", "選ぶ", "manual"), lyricsManualForLocal) { AppSettings.setLyricsManualForLocal(!lyricsManualForLocal) },
        SettingsSearchEntry(stringResource(R.string.auto_embed_lyrics), stringResource(R.string.auto_embed_lyrics_subtitle), listOf("lyrics", "歌詞", "embed", "埋め込み"), autoEmbedLyrics) { AppSettings.setAutoEmbedLyrics(!autoEmbedLyrics) },
        SettingsSearchEntry(
            stringResource(R.string.phone_landscape_split_player),
            stringResource(R.string.phone_landscape_split_player_subtitle),
            listOf("landscape", "split", "phone", "player", "横向き", "分割", "プレイヤー", "アルバムアート"),
            phoneLandscapeSplitPlayer,
        ) { AppSettings.setPhoneLandscapeSplitPlayer(!phoneLandscapeSplitPlayer) },
        SettingsSearchEntry(stringResource(R.string.full_screen_cover_art), stringResource(R.string.full_screen_cover_art_subtitle), listOf("artwork", "cover", "full screen", "アート", "全画面"), fullBleedArtwork) { AppSettings.setFullBleedArtwork(!fullBleedArtwork) },
        SettingsSearchEntry(stringResource(R.string.keep_original_artwork_aspect_ratio), stringResource(R.string.keep_original_artwork_aspect_ratio_subtitle), listOf("artwork", "cover", "aspect ratio", "crop", "縦長", "横長", "比率", "トリミング"), keepOriginalArtworkAspectRatio) { AppSettings.setKeepOriginalArtworkAspectRatio(!keepOriginalArtworkAspectRatio) },
        SettingsSearchEntry(stringResource(R.string.keep_artwork_full_size_paused), stringResource(R.string.keep_artwork_full_size_paused_subtitle), listOf("artwork", "cover", "paused", "停止中", "アート"), keepArtworkFullSizeWhenPaused) { AppSettings.setKeepArtworkFullSizeWhenPaused(!keepArtworkFullSizeWhenPaused) },
        SettingsSearchEntry(
            stringResource(R.string.match_button_accent_to_artwork),
            stringResource(R.string.match_button_accent_to_artwork_subtitle),
            listOf("artwork", "button", "accent", "color", "アートワーク", "ボタン", "アクセント色"),
            matchButtonAccentToArtwork,
        ) { AppSettings.setMatchButtonAccentToArtwork(!matchButtonAccentToArtwork) },
        SettingsSearchEntry(
            stringResource(R.string.mini_player_artwork_color),
            stringResource(R.string.mini_player_artwork_color_subtitle),
            listOf("mini player", "album art", "color", "ミニプレイヤー", "アルバムアート", "色"),
            miniPlayerArtworkColor,
        ) { AppSettings.setMiniPlayerArtworkColor(!miniPlayerArtworkColor) },
        SettingsSearchEntry(
            stringResource(R.string.mini_player_previous_button),
            stringResource(R.string.mini_player_previous_button_subtitle),
            listOf("mini player", "previous", "back", "skip previous", "ミニプレイヤー", "前の曲", "前へ"),
            miniPlayerPreviousButton,
        ) { AppSettings.setMiniPlayerPreviousButton(!miniPlayerPreviousButton) },
        SettingsSearchEntry(stringResource(R.string.filter_non_music_audio), stringResource(R.string.filter_non_music_audio_subtitle), listOf("filter", "audio", "music", "音楽", "フィルター"), filterNonMusicAudio) { AppSettings.setFilterNonMusicAudio(!filterNonMusicAudio) },
        SettingsSearchEntry(stringResource(R.string.playlist_song_artwork), stringResource(R.string.playlist_song_artwork_subtitle), listOf("playlist", "artwork", "プレイリスト", "アルバムアート"), showPlaylistSongArtwork) { AppSettings.setShowPlaylistSongArtwork(!showPlaylistSongArtwork) },
    ) + motionAndNavSearchEntries() + playbackAudioEffectsSearchEntries(onOpenDownmix = { showDownmixSheet = true }) + autoplayExtraSearchEntries(
        onOpenMusic2Emo = { music2EmoOpenRequest++ },
        onOpenExcludedFolders = { recommendationFoldersOpenRequest++ },
    ) + listOf(
        SettingsSearchEntry(
            stringResource(R.string.artwork_tap_opens_lyrics),
            stringResource(R.string.artwork_tap_opens_lyrics_subtitle),
            listOf("artwork", "tap", "lyrics", "アルバムアート", "タップ", "歌詞"),
            artworkTapOpensLyrics,
        ) { AppSettings.setArtworkTapOpensLyrics(!artworkTapOpensLyrics) },
        SettingsSearchEntry(
            stringResource(R.string.liquid_glass),
            stringResource(if (liquidGlassSupported) R.string.liquid_glass_subtitle else R.string.liquid_glass_unavailable),
            listOf("liquid glass", "navigation", "bar", "液体ガラス", "ナビゲーション"),
            liquidGlass,
            enabled = liquidGlassSupported,
        ) { if (liquidGlassSupported) AppSettings.setLiquidGlass(!liquidGlass) },
        SettingsSearchEntry(
            title = stringResource(R.string.liquid_glass_blur),
            subtitle = stringResource(R.string.liquid_glass_blur_subtitle),
            keywords = listOf("liquid glass", "blur", "frosted", "ぼかし", "すりガラス", "リキッドグラス"),
            valueLabel = stringResource(R.string.liquid_glass_blur_value, liquidGlassBlurDp.roundToInt()),
            sliderValue = liquidGlassBlurDp,
            sliderValueRange = AppSettings.MIN_LIQUID_GLASS_BLUR_DP..AppSettings.MAX_LIQUID_GLASS_BLUR_DP,
            sliderSteps = 21,
            onSliderValueChange = AppSettings::setLiquidGlassBlurDp,
            enabled = liquidGlass && liquidGlassSupported,
            activate = {},
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.liquid_glass_opacity),
            subtitle = stringResource(R.string.liquid_glass_opacity_subtitle),
            keywords = listOf("liquid glass", "opacity", "transparent", "不透明度", "透明度", "白濁", "リキッドグラス"),
            valueLabel = stringResource(R.string.liquid_glass_opacity_value, (liquidGlassOpacity * 100).roundToInt()),
            sliderValue = liquidGlassOpacity,
            sliderValueRange = AppSettings.MIN_LIQUID_GLASS_OPACITY..AppSettings.MAX_LIQUID_GLASS_OPACITY,
            sliderSteps = 11,
            onSliderValueChange = AppSettings::setLiquidGlassOpacity,
            enabled = liquidGlass && liquidGlassSupported,
            activate = {},
        ),
        SettingsSearchEntry(
            stringResource(R.string.tinted_glass),
            stringResource(R.string.tinted_glass_subtitle),
            listOf("liquid glass", "tint", "color", "colour", "artwork", "色付きガラス", "色", "アート", "リキッドグラス"),
            tintedGlass,
            enabled = liquidGlass && liquidGlassSupported,
        ) { AppSettings.setTintedGlass(!tintedGlass) },
        SettingsSearchEntry(
            title = stringResource(R.string.tinted_glass_amount),
            subtitle = stringResource(R.string.tinted_glass_amount_subtitle),
            keywords = listOf("liquid glass", "tint", "amount", "色の量", "色付きガラス", "リキッドグラス"),
            valueLabel = stringResource(R.string.liquid_glass_opacity_value, (tintedGlassAmount * 100).roundToInt()),
            sliderValue = tintedGlassAmount,
            sliderValueRange = 0f..AppSettings.MAX_TINTED_GLASS_AMOUNT,
            sliderSteps = 24,
            onSliderValueChange = AppSettings::setTintedGlassAmount,
            enabled = liquidGlass && liquidGlassSupported && tintedGlass,
            activate = {},
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.pill_motion_style),
            subtitle = stringResource(R.string.pill_motion_style_subtitle),
            keywords = listOf("liquid glass", "pill", "motion", "speed", "animation", "リキッドグラス", "ピル", "モーション", "速度"),
            valueLabel = pillMotionStyle.localizedLabel(),
            enabled = liquidGlass && liquidGlassSupported,
        ) {
            val next = (PillMotionStyle.entries.indexOf(pillMotionStyle) + 1) % PillMotionStyle.entries.size
            AppSettings.setPillMotionStyle(PillMotionStyle.entries[next])
        },
        SettingsSearchEntry(
            stringResource(R.string.player_details_vertical_menu),
            stringResource(R.string.player_details_vertical_menu_subtitle),
            listOf("player", "details", "menu", "vertical", "プレーヤー", "詳細", "縦"),
            playerDetailsVerticalMenu,
        ) { AppSettings.setPlayerDetailsVerticalMenu(!playerDetailsVerticalMenu) },
        SettingsSearchEntry(
            stringResource(R.string.work_out_genres),
            stringResource(if (replayGenres) R.string.replay_genres_enabled_subtitle else R.string.replay_genres_disabled_subtitle),
            listOf("replay", "genre", "last.fm", "ジャンル", "再生履歴"),
            replayGenres,
        ) { AppSettings.setReplayGenres(!replayGenres) },
        SettingsSearchEntry(
            stringResource(R.string.play_next_on_swipe),
            stringResource(if (swipeToPlayNext) R.string.swipe_plays_next else R.string.swipe_adds_to_queue),
            listOf("swipe", "queue", "play next", "スワイプ", "キュー", "次に再生"),
            swipeToPlayNext,
        ) { AppSettings.setSwipeToPlayNext(!swipeToPlayNext) },
        SettingsSearchEntry(
            stringResource(R.string.dont_repeat_songs),
            stringResource(R.string.dont_repeat_songs_subtitle),
            listOf("repeat", "suggestions", "同じ曲", "繰り返し", "おすすめ"),
            dontRepeatSuggestions,
        ) { AppSettings.setDontRepeatSuggestions(!dontRepeatSuggestions) },
        SettingsSearchEntry(
            stringResource(R.string.home_heat_daily_mix_boost),
            stringResource(R.string.home_heat_daily_mix_boost_subtitle),
            listOf("heat", "home", "mix", "daily", "rotation", "ヒート", "ホーム", "ミックス", "日替わり"),
            homeHeatDailyMixBoost,
        ) { AppSettings.setHomeHeatDailyMixBoost(!homeHeatDailyMixBoost) },
        SettingsSearchEntry(
            stringResource(R.string.stop_music_on_close),
            stringResource(R.string.stop_music_on_close_subtitle),
            listOf("close", "recent apps", "stop playback", "終了", "停止", "最近のアプリ"),
            stopOnTaskRemoved,
        ) { AppSettings.setStopOnTaskRemoved(!stopOnTaskRemoved) },
        SettingsSearchEntry(
            stringResource(R.string.hide_volume_bar),
            stringResource(R.string.hide_volume_bar_subtitle),
            listOf("volume", "slider", "bar", "音量", "スライダー"),
            hideVolumeBar,
        ) { AppSettings.setHideVolumeBar(!hideVolumeBar) },
        SettingsSearchEntry(
            stringResource(R.string.beta_player_layout),
            stringResource(R.string.beta_player_layout_subtitle),
            listOf("beta", "player", "layout", "lyrics", "ベータ", "プレイヤー", "レイアウト", "歌詞"),
            betaPlayerLayout,
        ) { AppSettings.setBetaPlayerLayout(!betaPlayerLayout) },
        SettingsSearchEntry(
            stringResource(R.string.show_nerd_stats),
            stringResource(R.string.show_nerd_stats_subtitle),
            listOf("stats", "codec", "bitrate", "sample rate", "情報", "ビットレート"),
            nerdStats,
        ) { AppSettings.setShowNerdStats(!nerdStats) },
        SettingsSearchEntry(
            stringResource(R.string.lyrics_debug_logs),
            stringResource(R.string.lyrics_debug_logs_subtitle),
            listOf("lyrics", "debug", "logs", "歌詞", "デバッグ", "ログ"),
            showLyricsLogs,
        ) { AppSettings.setShowLyricsLogs(!showLyricsLogs) },
        SettingsSearchEntry(
            stringResource(R.string.prefer_usb_dac),
            stringResource(R.string.output_precision),
            listOf("USB", "DAC", "audio output", "USB DAC", "出力"),
            preferUsbDac,
        ) { AppSettings.setPreferUsbDac(!preferUsbDac) },
        SettingsSearchEntry(
            title = stringResource(R.string.audio_focus_level),
            subtitle = stringResource(R.string.audio_focus_level_subtitle),
            keywords = listOf("audio focus", "focus", "duck", "オーディオフォーカス", "他の音"),
            valueLabel = audioFocusLevel.toString(),
            sliderValue = audioFocusLevel.toFloat(),
            sliderValueRange = 0f..4f,
            sliderSteps = 3,
            onSliderValueChange = { AppSettings.setAudioFocusLevel(it.roundToInt()) },
            activate = {},
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.resampler_cutoff),
            subtitle = stringResource(R.string.resampler_cutoff_subtitle),
            keywords = listOf("PCM", "resampler", "cutoff", "filter", "カットオフ", "フィルター"),
            checked = resamplerCutoffHz > 0,
            valueLabel = if (resamplerCutoffHz > 0) stringResource(R.string.resampler_cutoff_value, resamplerCutoffHz) else null,
            sliderValue = resamplerCutoffHz.toFloat().takeIf { resamplerCutoffHz > 0 },
            sliderValueRange = 8_000f..22_000f,
            sliderSteps = 13,
            onSliderValueChange = { AppSettings.setResamplerCutoffHz(it.roundToInt()) },
            activate = { AppSettings.setResamplerCutoffHz(if (resamplerCutoffHz > 0) 0 else 20_000) },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.output_precision),
            subtitle = "",
            keywords = listOf("output", "PCM", "float", "16-bit", "32-bit", "出力", "精度"),
            valueLabel = outputPcmMode.label,
            activate = {
                val next = (OutputPcmMode.entries.indexOf(outputPcmMode) + 1) % OutputPcmMode.entries.size
                AppSettings.setOutputPcmMode(OutputPcmMode.entries[next])
            },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.theme),
            subtitle = theme.localizedLabel(),
            keywords = listOf("theme", "appearance", "system", "light", "dark", "AMOLED", "artwork", "テーマ", "外観"),
            activate = {
                val next = (ThemeMode.entries.indexOf(theme) + 1) % ThemeMode.entries.size
                AppSettings.setThemeMode(ThemeMode.entries[next])
            },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.screen_orientation),
            subtitle = stringResource(R.string.screen_orientation_subtitle),
            keywords = listOf("orientation", "rotation", "portrait", "landscape", "画面", "回転", "縦向き", "横向き"),
            valueLabel = stringResource(when (orientationMode) {
                ScreenOrientationMode.SYSTEM -> R.string.orientation_system
                ScreenOrientationMode.PORTRAIT -> R.string.orientation_portrait
                ScreenOrientationMode.LANDSCAPE -> R.string.orientation_landscape
            }),
            activate = {
                val next = (ScreenOrientationMode.entries.indexOf(orientationMode) + 1) % ScreenOrientationMode.entries.size
                AppSettings.setScreenOrientationMode(ScreenOrientationMode.entries[next])
            },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.lyrics_text_alignment),
            subtitle = stringResource(when (lyricsTextAlignment) {
                LyricsTextAlignment.LEFT -> R.string.lyrics_align_left
                LyricsTextAlignment.CENTER -> R.string.lyrics_align_center
                LyricsTextAlignment.RIGHT -> R.string.lyrics_align_right
            }),
            keywords = listOf("lyrics", "alignment", "left", "center", "right", "歌詞", "配置", "左揃え", "中央揃え", "右揃え"),
            valueLabel = stringResource(when (lyricsTextAlignment) {
                LyricsTextAlignment.LEFT -> R.string.lyrics_align_left
                LyricsTextAlignment.CENTER -> R.string.lyrics_align_center
                LyricsTextAlignment.RIGHT -> R.string.lyrics_align_right
            }),
            activate = {
                val next = (LyricsTextAlignment.entries.indexOf(lyricsTextAlignment) + 1) % LyricsTextAlignment.entries.size
                AppSettings.setLyricsTextAlignment(LyricsTextAlignment.entries[next])
            },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.lyrics_font_size),
            subtitle = "",
            keywords = listOf("lyrics", "font", "size", "歌詞", "文字", "サイズ"),
            valueLabel = stringResource(R.string.lyrics_font_size_value, (lyricsFontScale * 100f).roundToInt()),
            sliderValue = lyricsFontScale,
            sliderValueRange = 0.6f..1.6f,
            sliderSteps = 19,
            onSliderValueChange = AppSettings::setLyricsFontScale,
            activate = {},
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.high_performance_mode),
            subtitle = if (highPerformanceMode) stringResource(R.string.high_performance_active, selectedPerformanceRefreshRate)
                else stringResource(R.string.high_performance_subtitle),
            keywords = listOf("performance", "refresh rate", "high performance", "パフォーマンス", "リフレッシュレート"),
            checked = highPerformanceMode,
            activate = {
                if (highPerformanceMode) AppSettings.setHighPerformanceMode(false)
                else showPerformanceWarning = true
            },
        ),
    ) + PlayerControl.entries.map { control ->
        val title = stringResource(when (control) {
            PlayerControl.SHUFFLE -> R.string.player_control_shuffle
            PlayerControl.REPEAT -> R.string.player_control_repeat
            PlayerControl.LYRICS -> R.string.player_control_lyrics
            PlayerControl.LIKE -> R.string.player_control_like
            PlayerControl.QUEUE -> R.string.player_control_queue
            PlayerControl.PLAYLIST -> R.string.player_control_playlist
            PlayerControl.SEARCH -> R.string.player_control_search
        })
        SettingsSearchEntry(
            title = title,
            subtitle = stringResource(R.string.player_control_visibility_subtitle),
            keywords = listOf("player", "control", "button", "visibility", "order", "プレーヤー", "ボタン", "表示", "順序"),
            checked = control in visiblePlayerControls,
        ) { AppSettings.setPlayerControlVisible(control, control !in visiblePlayerControls) }
    } + PlayerQuickAction.entries.map { action ->
        val titleRes = when (action) {
            PlayerQuickAction.LYRICS -> R.string.quick_action_lyrics
            PlayerQuickAction.ADD_TO_PLAYLIST -> R.string.quick_action_add_to_playlist
            PlayerQuickAction.PLAYBACK_TUNING -> R.string.quick_action_playback_tuning
            PlayerQuickAction.QUEUE -> R.string.quick_action_queue
            PlayerQuickAction.PLAYLISTS -> R.string.quick_action_playlists
            PlayerQuickAction.SEARCH -> R.string.quick_action_search
            PlayerQuickAction.ALBUM -> R.string.go_to_album
            PlayerQuickAction.ARTIST -> R.string.go_to_artist
            PlayerQuickAction.FOLDER -> R.string.go_to_folder
            PlayerQuickAction.EQUALIZER -> R.string.equalizer
            PlayerQuickAction.CHROMECAST -> R.string.chromecast
            PlayerQuickAction.SLEEP_TIMER -> R.string.sleep_timer
            PlayerQuickAction.TAG_EDITOR -> R.string.tag_editor
            PlayerQuickAction.EDIT_LYRICS -> R.string.edit_lyrics
            PlayerQuickAction.DETAILS -> R.string.details
            PlayerQuickAction.SHARE_SONG -> R.string.share_song
            PlayerQuickAction.SHARE_FILE -> R.string.share_file
            PlayerQuickAction.FAVORITE -> R.string.quick_action_favorite
        }
        val title = stringResource(titleRes)
        SettingsSearchEntry(
            title = title,
            subtitle = stringResource(R.string.player_quick_action_order_subtitle),
            keywords = listOf("player", "quick action", "shortcut", "order", "プレーヤー", "クイック", "ショートカット", "並び替え"),
            checked = action in quickActions,
        ) {
            AppSettings.setPlayerQuickActions(
                if (action in quickActions) quickActions - action else quickActions + action,
            )
        }
    } + PlayerDetailsAction.entries.map { action ->
        val actionTitle = stringResource(when (action) {
            PlayerDetailsAction.ALBUM -> R.string.go_to_album
            PlayerDetailsAction.ARTIST -> R.string.go_to_artist
            PlayerDetailsAction.FOLDER -> R.string.go_to_folder
            PlayerDetailsAction.ADD_TO_PLAYLIST -> R.string.add_to_playlist
            PlayerDetailsAction.EQUALIZER -> R.string.equalizer
            PlayerDetailsAction.CHROMECAST -> R.string.chromecast
            PlayerDetailsAction.PLAYBACK_TUNING -> R.string.playback_tuning
            PlayerDetailsAction.SLEEP_TIMER -> R.string.sleep_timer
            PlayerDetailsAction.TAG_EDITOR -> R.string.tag_editor
            PlayerDetailsAction.EDIT_LYRICS -> R.string.edit_lyrics
            PlayerDetailsAction.DETAILS -> R.string.details
            PlayerDetailsAction.SHARE_SONG -> R.string.share_song
            PlayerDetailsAction.SHARE_FILE -> R.string.share_file
        })
        SettingsSearchEntry(
            title = stringResource(R.string.player_menu_action_visibility, actionTitle),
            subtitle = stringResource(R.string.player_details_actions_subtitle),
            keywords = listOf("player", "menu", "details", actionTitle, "表示", "非表示"),
            checked = action !in hiddenPlayerDetailsActions,
        ) {
            AppSettings.setPlayerDetailsActionVisible(action, action in hiddenPlayerDetailsActions)
        }
    } + MainNavigationTab.entries.map { tab ->
        val tabTitle = stringResource(when (tab) {
            MainNavigationTab.SONGS -> R.string.songs
            MainNavigationTab.ALBUMS -> R.string.albums
            MainNavigationTab.ARTISTS -> R.string.artists
            MainNavigationTab.LIBRARY -> R.string.library
            MainNavigationTab.SEARCH -> R.string.search
            MainNavigationTab.ALBUM_ARTISTS -> R.string.album_artists
            MainNavigationTab.FOLDERS -> R.string.folders
            MainNavigationTab.HOME -> R.string.home
        })
        SettingsSearchEntry(
            title = stringResource(R.string.show_tab_setting, tabTitle),
            subtitle = stringResource(R.string.show_tab_setting_subtitle, tabTitle),
            keywords = listOf("tab", "タブ", tabTitle),
            checked = if (tab == MainNavigationTab.ALBUM_ARTISTS) {
                com.music.bitchord.data.settings.LocalLibraryTab.ALBUM_ARTISTS in localTabs
            } else tab in visibleMainTabs,
        ) {
            val visible = if (tab == MainNavigationTab.ALBUM_ARTISTS) {
                com.music.bitchord.data.settings.LocalLibraryTab.ALBUM_ARTISTS in localTabs
            } else tab in visibleMainTabs
            AppSettings.setMainNavigationTabVisible(tab, !visible)
        }
    } + LocalLibraryTab.entries.map { tab ->
        val tabTitle = stringResource(when (tab) {
            LocalLibraryTab.SONGS -> R.string.songs
            LocalLibraryTab.ALBUMS -> R.string.albums
            LocalLibraryTab.ARTISTS -> R.string.artists
            LocalLibraryTab.FOLDERS -> R.string.folders
            LocalLibraryTab.PLAYLISTS -> R.string.playlists
            LocalLibraryTab.ALBUM_ARTISTS -> R.string.album_artists
        })
        SettingsSearchEntry(
            title = stringResource(R.string.show_tab_setting, tabTitle),
            subtitle = stringResource(R.string.local_library_tabs_subtitle),
            keywords = listOf("local", "library", "tab", "ローカル", "ライブラリ", "タブ", tabTitle),
            checked = tab in localTabs,
        ) {
            AppSettings.setLocalLibraryTabVisible(tab, tab !in localTabs)
        }
    } + listOf(
        SettingsSearchEntry(
            stringResource(R.string.local_folder_hierarchy),
            stringResource(R.string.local_folder_hierarchy_subtitle),
            listOf("folder", "hierarchy", "search", "フォルダ", "階層", "検索"),
            localFolderHierarchy,
        ) { AppSettings.setLocalFolderHierarchy(!localFolderHierarchy) },
        SettingsSearchEntry(
            stringResource(R.string.full_screen_collection_artwork),
            stringResource(R.string.full_screen_collection_artwork_subtitle),
            listOf("artwork", "collection", "library", "album", "全画面", "アート", "背景"),
            fullScreenCollectionArtwork,
        ) { AppSettings.setFullScreenCollectionArtwork(!fullScreenCollectionArtwork) },
        SettingsSearchEntry(
            stringResource(R.string.hide_collection_top_bar),
            stringResource(R.string.hide_collection_top_bar_subtitle),
            listOf("library", "album", "artist", "playlist", "header", "ライブラリ", "アルバム", "アーティスト", "上部バー"),
            hideCollectionTopBar,
        ) { AppSettings.setHideCollectionTopBar(!hideCollectionTopBar) },
        SettingsSearchEntry(
            stringResource(R.string.artists_open_albums),
            stringResource(R.string.artists_open_albums_subtitle),
            listOf("artist", "album", "アーティスト", "アルバム", "曲一覧"),
            artistsOpenAlbums,
        ) { AppSettings.setArtistsOpenAlbums(!artistsOpenAlbums) },
        SettingsSearchEntry(
            stringResource(R.string.shuffle_artist_albums),
            stringResource(R.string.shuffle_artist_albums_subtitle),
            listOf("artist", "album", "shuffle", "アーティスト", "アルバム", "シャッフル"),
            shuffleArtistAlbums,
        ) { AppSettings.setShuffleArtistAlbums(!shuffleArtistAlbums) },
        SettingsSearchEntry(
            stringResource(R.string.online_album_artist_artwork),
            stringResource(R.string.online_album_artist_artwork_subtitle),
            listOf("album artist", "artist image", "cover", "deezer", "アルバムアーティスト", "カバー", "画像", "オンライン", "通信"),
            onlineAlbumArtistArtwork,
        ) { AppSettings.setOnlineAlbumArtistArtwork(!onlineAlbumArtistArtwork) },
    )

    LaunchedEffect(selectedPerformanceRefreshRate, performanceRefreshRate) {
        if (selectedPerformanceRefreshRate != performanceRefreshRate) {
            AppSettings.setPerformanceRefreshRate(selectedPerformanceRefreshRate)
        }
    }

    // Scrobbling states
    val lastfmEnabled by AppSettings.lastfmEnabled.collectAsStateWithLifecycle()
    val lastfmUsername by AppSettings.lastfmUsername.collectAsStateWithLifecycle()
    val lastfmSessionKey by AppSettings.lastfmSessionKey.collectAsStateWithLifecycle()
    val lastfmScrobbleEnabled by AppSettings.lastfmScrobbleEnabled.collectAsStateWithLifecycle()
    val lastfmNowPlayingEnabled by AppSettings.lastfmNowPlaying.collectAsStateWithLifecycle()
    val scrobbleMinDuration by AppSettings.scrobbleMinDuration.collectAsStateWithLifecycle()
    val scrobbleDelayPercent by AppSettings.scrobbleDelayPercent.collectAsStateWithLifecycle()
    val scrobbleDelaySeconds by AppSettings.scrobbleDelaySeconds.collectAsStateWithLifecycle()
    val listenBrainzEnabled by AppSettings.listenBrainzEnabled.collectAsStateWithLifecycle()
    val listenBrainzToken by AppSettings.listenBrainzToken.collectAsStateWithLifecycle()

    val localPlaylists by LocalPlaylistStore.playlists.collectAsStateWithLifecycle()
    val localMusicFolderUri by AppSettings.localMusicFolderUri.collectAsStateWithLifecycle()

    // What the last export or import did, shown on the row that did it rather
    // than as a toast: a backup is the one action here whose outcome nobody can
    // check by looking at the app afterwards. Held per direction, or an import's
    // result reports itself under the word "Export".
    var exportStatus by remember { mutableStateOf<String?>(null) }
    var importStatus by remember { mutableStateOf<String?>(null) }
    var confirmImport by remember { mutableStateOf(false) }
    var showPerformanceConfirmation by remember { mutableStateOf(false) }
    var showEqualizerSheet by remember { mutableStateOf(false) }
    val openEqualizerPage = com.music.bitchord.ui.screens.equalizer.LocalOpenEqualizer.current
    var manageFoldersOpenRequest by remember { mutableIntStateOf(0) }
    var showPlaylistOrderDialog by remember { mutableStateOf(false) }
    var preparedM3uImport by remember { mutableStateOf<PreparedM3uImport?>(null) }
    var m3uPlaylistName by remember { mutableStateOf("") }
    var preparedMusicoletBackup by remember { mutableStateOf<PreparedMusicoletBackup?>(null) }
    var selectedMusicoletPlaylistIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    var pendingMusicoletBackupUri by rememberSaveable { mutableStateOf<String?>(null) }
    var showStartupTabPicker by remember { mutableStateOf(false) }
    val lifecycleOwner = LocalLifecycleOwner.current
    // SAF result callbacks can arrive after this composable's remembered scope has
    // left composition (for example when the system picker recreates the activity).
    // Use the screen owner's lifecycle scope for the work they start.
    val backupScope = lifecycleOwner.lifecycleScope

    val batterySettingsLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
    ) {
        showPerformanceConfirmation = true
    }
    var hasAllFiles by remember { mutableStateOf(LocalMediaRepository.hasAllFilesPermission(context)) }
    val allFilesSettingsLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
    ) {
        hasAllFiles = LocalMediaRepository.hasAllFilesPermission(context)
    }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                hasAllFiles = LocalMediaRepository.hasAllFilesPermission(context)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    /**
     * Both halves go through the system document picker rather than a path of
     * this app's own choosing. That is what puts the file somewhere the user can
     * actually find it — Drive, Files, a folder they already back up — and it
     * means neither direction needs a storage permission, since the grant
     * arrives with the document they picked.
     */
    val exportPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json"),
    ) { target ->
        if (target == null) return@rememberLauncherForActivityResult
        backupScope.launch {
            exportStatus = Backup.exportTo(context, target).fold(
                onSuccess = { summary ->
                    buildString {
                        append("Exported ")
                        val parts = mutableListOf<String>()
                        if (summary.playlists > 0) parts += "${summary.playlists} ${if (summary.playlists == 1) "playlist" else "playlists"}"
                        if (summary.favorites > 0) parts += "${summary.favorites} ${if (summary.favorites == 1) "favorite" else "favorites"}"
                        if (summary.hasEqualizer) parts += "equalizer"
                        if (summary.queues > 0) parts += context.getString(R.string.saved_queue_count, summary.queues)
                        parts += "settings"
                        if (summary.months > 0) parts += context.countOfMonths(summary.months)
                        append(parts.joinToString(", "))
                    }
                },
                onFailure = {
                    context.getString(R.string.export_failed, it.message ?: context.getString(R.string.unknown_error))
                },
            )
        }
    }
    val importPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument(),
    ) { source ->
        if (source == null) return@rememberLauncherForActivityResult
        backupScope.launch {
            importStatus = Backup.importFrom(context, source).fold(
                onSuccess = { summary ->
                    buildString {
                        append("Restored ")
                        val parts = mutableListOf<String>()
                        if (summary.playlists > 0) parts += "${summary.playlists} ${if (summary.playlists == 1) "playlist" else "playlists"}"
                        if (summary.favorites > 0) parts += "${summary.favorites} ${if (summary.favorites == 1) "favorite" else "favorites"}"
                        if (summary.hasEqualizer) parts += "equalizer"
                        if (summary.queues > 0) parts += context.getString(R.string.saved_queue_count, summary.queues)
                        parts += "settings"
                        if (summary.months > 0) parts += context.countOfMonths(summary.months)
                        append(parts.joinToString(", "))
                        if (summary.from.isNotBlank()) append(" from ${summary.from}")
                    }
                },
                onFailure = {
                    context.getString(R.string.import_failed, it.message ?: context.getString(R.string.unknown_error))
                },
            )
        }
    }
    val m3uPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument(),
    ) { source ->
        if (source == null) return@rememberLauncherForActivityResult
        runCatching {
            context.contentResolver.takePersistableUriPermission(
                source,
                Intent.FLAG_GRANT_READ_URI_PERMISSION,
            )
        }
        backupScope.launch {
            runCatching {
                val songs = LocalMediaRepository.getLocalMusic(context)
                M3uPlaylistImporter.prepare(context, source, songs)
            }.onSuccess { prepared ->
                if (prepared.tracks.isEmpty()) {
                    Toast.makeText(
                        context,
                        context.getString(R.string.m3u_no_tracks_found, prepared.skippedCount),
                        Toast.LENGTH_LONG,
                    ).show()
                } else {
                    preparedM3uImport = prepared
                    m3uPlaylistName = prepared.suggestedName
                }
            }.onFailure { error ->
                val message = if (error is M3uImportException) {
                    context.getString(
                        when (error.reason) {
                            M3uImportFailure.CANNOT_OPEN -> R.string.m3u_cannot_open
                            M3uImportFailure.EMPTY_FILE -> R.string.m3u_empty_file
                            M3uImportFailure.INVALID_FILE -> R.string.m3u_invalid_file
                            M3uImportFailure.NO_ENTRIES -> R.string.m3u_no_entries
                        },
                    )
                } else {
                    context.getString(
                        R.string.import_failed,
                        error.message ?: context.getString(R.string.unknown_error),
                    )
                }
                Toast.makeText(context, message, Toast.LENGTH_LONG).show()
            }
        }
    }
    val cuePicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument(),
    ) { source ->
        if (source == null) return@rememberLauncherForActivityResult
        backupScope.launch {
            runCatching {
                val availableSongs = LocalMediaRepository.getLocalMusic(context)
                CueSheetImporter.prepare(context, source, availableSongs)
            }.onSuccess { prepared ->
                onPlayCueSheet(prepared.songs)
                Toast.makeText(
                    context,
                    context.getString(R.string.cue_play_result, prepared.songs.size, prepared.skippedCount),
                    Toast.LENGTH_LONG,
                ).show()
            }.onFailure {
                Toast.makeText(context, R.string.cue_play_failed, Toast.LENGTH_LONG).show()
            }
        }
    }
    val musicFolderPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocumentTree(),
    ) { treeUri ->
        if (treeUri != null) {
            val path = treeUri.path.orEmpty()
            val cleanPath = when {
                path.contains("primary:") -> "/storage/emulated/0/" + path.substringAfter("primary:")
                path.contains("/document/primary:") -> "/storage/emulated/0/" + path.substringAfter("/document/primary:")
                else -> path
            }
            AppSettings.setLocalMusicFolderPath(cleanPath)
        }
    }
    fun importMusicoletBackup(source: Uri) {
        backupScope.launch {
            runCatching {
                val songs = LocalMediaRepository.getLocalMusic(context)
                MusicoletBackupImporter.prepare(context, source, songs)
            }.onSuccess { prepared ->
                preparedMusicoletBackup = prepared
                selectedMusicoletPlaylistIds = prepared.playlists.map { it.id }.toSet()
            }.onFailure { error ->
                val message = if (error is MusicoletImportException) {
                    context.getString(
                        when (error.reason) {
                            MusicoletImportFailure.CANNOT_OPEN -> R.string.musicolet_cannot_open
                            MusicoletImportFailure.EMPTY_FILE -> R.string.musicolet_empty_file
                            MusicoletImportFailure.INVALID_BACKUP -> R.string.musicolet_invalid_backup
                            MusicoletImportFailure.NO_PLAYLISTS -> R.string.musicolet_no_playlists
                        },
                    )
                } else {
                    context.getString(
                        R.string.import_failed,
                        error.message ?: context.getString(R.string.unknown_error),
                    )
                }
                Toast.makeText(context, message, Toast.LENGTH_LONG).show()
            }
        }
    }
    val audioPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Manifest.permission.READ_MEDIA_AUDIO
    } else {
        Manifest.permission.READ_EXTERNAL_STORAGE
    }
    val audioPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        val source = pendingMusicoletBackupUri?.let { runCatching { Uri.parse(it) }.getOrNull() }
        pendingMusicoletBackupUri = null
        if (!granted) {
            Toast.makeText(
                context,
                context.getString(R.string.musicolet_audio_permission_denied),
                Toast.LENGTH_LONG,
            ).show()
        }
        source?.let(::importMusicoletBackup)
    }
    val musicoletBackupPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument(),
    ) { source ->
        if (source == null) return@rememberLauncherForActivityResult
        runCatching {
            context.contentResolver.takePersistableUriPermission(
                source,
                Intent.FLAG_GRANT_READ_URI_PERMISSION,
            )
        }
        if (ContextCompat.checkSelfPermission(context, audioPermission) == PackageManager.PERMISSION_GRANTED) {
            importMusicoletBackup(source)
        } else {
            pendingMusicoletBackupUri = source.toString()
            audioPermissionLauncher.launch(audioPermission)
        }
    }
    var showListenBrainzTokenDialog by remember { mutableStateOf(false) }
    var showLastfmLoginDialog by remember { mutableStateOf(false) }
    val scrobbleScope = rememberCoroutineScope()

    val version = remember(context) {
        runCatching {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName
        }.getOrNull() ?: "1.0"
    }
    val settingsActionSearchEntries = listOf(
        SettingsSearchEntry(
            title = stringResource(R.string.play_cue_sheet),
            subtitle = stringResource(R.string.play_cue_sheet_subtitle),
            keywords = listOf("CUE", "sheet", "cue sheet", "CUEシート", "再生"),
            activate = {
                cuePicker.launch(arrayOf("application/x-cue", "text/plain", "application/octet-stream", "*/*"))
            },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.import_m3u_playlist),
            subtitle = stringResource(R.string.import_m3u_subtitle),
            keywords = listOf("M3U", "M3U8", "playlist", "プレイリスト", "取り込み"),
            activate = {
                m3uPicker.launch(
                    arrayOf(
                        "audio/x-mpegurl",
                        "application/vnd.apple.mpegurl",
                        "application/x-mpegurl",
                        "audio/mpegurl",
                        "text/plain",
                        "application/octet-stream",
                        "*/*",
                    ),
                )
            },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.import_musicolet_backup),
            subtitle = stringResource(R.string.import_musicolet_backup_subtitle),
            keywords = listOf("Musicolet", "backup", "バックアップ", "プレイリスト", "ZIP"),
            activate = {
                musicoletBackupPicker.launch(
                    arrayOf("application/zip", "application/x-zip-compressed", "application/octet-stream", "*/*"),
                )
            },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.manage_playlist_order),
            subtitle = stringResource(R.string.manage_playlist_order_subtitle),
            keywords = listOf("playlist", "order", "並び替え", "プレイリスト"),
            activate = { showPlaylistOrderDialog = true },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.lyrics_sources),
            subtitle = lyricsSourceOrder
                .filter { it in lyricsSources }
                .joinToString(", ") { it.label }
                .ifEmpty { stringResource(R.string.no_lyrics_sources_enabled) },
            keywords = listOf("lyrics", "source", "歌詞", "検索元"),
            activate = { onLyricsSources() },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.lyrics_ai_settings_title),
            subtitle = stringResource(
                if (OnDeviceLyricsAlignerModel.modelInstalled.collectAsStateWithLifecycle().value) {
                    R.string.lyrics_ai_settings_installed
                } else {
                    R.string.lyrics_ai_settings_not_installed
                },
            ),
            keywords = listOf("lyrics", "ai", "sync", "ctc", "mms", "歌詞", "同期", "オンデバイス", "文字同期"),
            activate = { lyricsAiModelOpenRequest++ },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.preload_album_art_now),
            subtitle = stringResource(R.string.preload_album_art_now_subtitle),
            keywords = listOf("artwork", "preload", "先読み", "アルバムアート"),
            activate = { onPreloadArtworkNow() },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.startup_tab),
            subtitle = stringResource(R.string.startup_tab_subtitle),
            keywords = listOf("startup", "起動", "tab", "タブ"),
            activate = { showStartupTabPicker = true },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.export_data),
            subtitle = stringResource(R.string.export_data_subtitle),
            keywords = listOf("backup", "export", "バックアップ", "書き出し"),
            activate = { exportPicker.launch(Backup.suggestedName()) },
        ),
        SettingsSearchEntry(
            title = stringResource(R.string.import_data),
            subtitle = stringResource(R.string.import_data_subtitle),
            keywords = listOf("backup", "restore", "import", "バックアップ", "復元"),
            activate = { confirmImport = true },
        ),
    )

    Box(modifier = modifier.fillMaxSize()) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(settingsScrollState)
            .padding(contentPadding),
    ) {
        val originalDeveloperLabel = stringResource(R.string.original_developer)
        // No large "Settings" title: like every tab, the page name lives in
        // the top bar's capsule, which stays shown here.

        SettingsSearchHeader(
            query = settingsSearchQuery,
            onQueryChange = { settingsSearchQuery = it },
            byCategory = settingsByCategory,
            openCategory = openSettingsCategory,
            onToggleByCategory = {
                openSettingsCategoryName = null
                AppSettings.setSettingsByCategory(!settingsByCategory)
            },
            onOpenCategory = { category ->
                categoryListScroll = settingsScrollState.value
                openSettingsCategoryName = category.name
                categoryScope.launch { settingsScrollState.scrollTo(0) }
            },
            onCloseCategory = { closeSettingsCategory() },
        )

        if (settingsSearchQuery.isNotBlank()) {
            val matches = (settingsSearchEntries + settingsActionSearchEntries).filter { entry ->
                (entry.title + " " + entry.subtitle + " " + entry.keywords.joinToString(" "))
                    .contains(settingsSearchQuery.trim(), ignoreCase = true)
            }
            SettingsGroup(header = stringResource(R.string.settings_search_results)) {
                if (matches.isEmpty()) {
                    Text(
                        text = stringResource(R.string.settings_search_no_results),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 16.dp),
                    )
                } else {
                    matches.forEachIndexed { index, entry ->
                        if (index > 0) RowDivider()
                        SettingsRow(
                            icon = Icons.Rounded.Tune,
                            title = entry.title,
                            subtitle = entry.subtitle,
                            trailing = entry.checked?.let { checked ->
                                {
                                    Switch(
                                        checked = checked,
                                        enabled = entry.enabled,
                                        onCheckedChange = { entry.activate() },
                                        colors = SwitchDefaults.colors(
                                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                                        ),
                                    )
                                }
                            } ?: entry.valueLabel?.let { valueLabel ->
                                {
                                    Text(
                                        text = valueLabel,
                                        color = MaterialTheme.colorScheme.primary,
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                }
                            },
                            onClick = if (entry.sliderValue == null) entry.activate else null,
                            enabled = entry.enabled,
                        )
                        val sliderValue = entry.sliderValue
                        val onSliderValueChange = entry.onSliderValueChange
                        if (sliderValue != null && onSliderValueChange != null) {
                            Slider(
                                value = sliderValue,
                                onValueChange = onSliderValueChange,
                                steps = entry.sliderSteps,
                                valueRange = entry.sliderValueRange,
                                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                            )
                        }
                    }
                }
            }
        } else {
        val originalDeveloperLabel = stringResource(R.string.original_developer)

        if (shows(SettingsCategory.PLAYBACK)) SettingsGroup(header = stringResource(R.string.playback)) {
            SettingsRow(
                icon = Icons.Rounded.GraphicEq,
                title = stringResource(R.string.output_precision),
                subtitle = buildString {
                    append(outputStatus.sink)
                    append(" · ")
                    append(outputStatus.deviceName)
                    (outputStatus.actualSampleRateHz ?: outputStatus.sampleRatesHz.firstOrNull())
                        ?.let { append(" · ${it / 1000.0} kHz") }
                    append(" · ")
                    append(AudioOutputStatus.encodingLabel(outputStatus))
                    if (bitPerfectPlayback) {
                        append(" · ")
                        append(bitPerfectOutputStatus)
                    }
                },
            )
            SegmentedControl(
                options = OutputPcmMode.entries.map(OutputPcmMode::label),
                selectedIndex = OutputPcmMode.entries.indexOf(outputPcmMode),
                onSelect = { AppSettings.setOutputPcmMode(OutputPcmMode.entries[it]) },
                modifier = Modifier.padding(start = TEXT_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.GraphicEq,
                title = stringResource(R.string.bit_perfect_playback),
                subtitle = stringResource(R.string.bit_perfect_playback_subtitle),
                trailing = {
                    Switch(
                        checked = bitPerfectPlayback,
                        onCheckedChange = AppSettings::setBitPerfectPlayback,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setBitPerfectPlayback(!bitPerfectPlayback) },
            )
            RowDivider()
            SettingsSubRow(
                title = stringResource(R.string.prefer_usb_dac),
                checked = preferUsbDac,
                onCheckedChange = AppSettings::setPreferUsbDac,
                badge = stringResource(R.string.connected).takeIf { outputStatus.isUsb },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.AutoMirrored.Rounded.VolumeOff,
                title = stringResource(R.string.skip_silence),
                subtitle = stringResource(R.string.skip_silence_subtitle),
                trailing = {
                    Switch(
                        checked = skipSilence,
                        onCheckedChange = AppSettings::setSkipSilence,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setSkipSilence(!skipSilence) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.FastForward,
                title = stringResource(R.string.crossfade),
                subtitle = stringResource(R.string.crossfade_subtitle),
                value = if (crossfadeSeconds == 0) stringResource(R.string.off)
                    else stringResource(R.string.crossfade_value, crossfadeSeconds),
            )
            Slider(
                value = crossfadeSeconds.toFloat(),
                onValueChange = { AppSettings.setCrossfadeSeconds(it.roundToInt()) },
                steps = AppSettings.MAX_CROSSFADE_SECONDS - 1,
                valueRange = 0f..AppSettings.MAX_CROSSFADE_SECONDS.toFloat(),
                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.GraphicEq,
                title = stringResource(R.string.resampler_cutoff),
                subtitle = stringResource(R.string.resampler_cutoff_subtitle),
                trailing = {
                    Switch(
                        checked = resamplerCutoffHz > 0,
                        onCheckedChange = { enabled ->
                            AppSettings.setResamplerCutoffHz(if (enabled) 20_000 else 0)
                        },
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = {
                    AppSettings.setResamplerCutoffHz(if (resamplerCutoffHz > 0) 0 else 20_000)
                },
            )
            if (resamplerCutoffHz > 0) {
                SettingsRow(
                    icon = Icons.Rounded.Tune,
                    title = stringResource(R.string.resampler_cutoff),
                    trailing = {
                        Text(
                            text = stringResource(R.string.resampler_cutoff_value, resamplerCutoffHz),
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.labelLarge,
                        )
                    },
                )
                Slider(
                    value = resamplerCutoffHz.toFloat(),
                    onValueChange = { AppSettings.setResamplerCutoffHz(it.roundToInt()) },
                    steps = 13,
                    valueRange = 8_000f..22_000f,
                    modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                )
            }
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Headphones,
                title = stringResource(R.string.audio_focus_level),
                subtitle = stringResource(R.string.audio_focus_level_subtitle),
                trailing = {
                    Text(
                        text = audioFocusLevel.toString(),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.labelLarge,
                    )
                },
            )
            Slider(
                value = audioFocusLevel.toFloat(),
                onValueChange = { AppSettings.setAudioFocusLevel(it.roundToInt()) },
                steps = 3,
                valueRange = 0f..4f,
                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.FastForward,
                title = stringResource(R.string.double_tap_to_seek),
                subtitle = stringResource(R.string.double_tap_to_seek_subtitle),
                trailing = {
                    Switch(
                        checked = doubleTapToSeek,
                        onCheckedChange = AppSettings::setDoubleTapToSeek,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setDoubleTapToSeek(!doubleTapToSeek) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.FastForward,
                title = stringResource(R.string.seek_interval),
                subtitle = stringResource(R.string.seek_interval_subtitle),
                trailing = {
                    Text(
                        text = stringResource(R.string.seek_interval_value, seekIntervalSeconds),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.labelLarge,
                    )
                },
            )
            Slider(
                value = seekIntervalSeconds.toFloat(),
                onValueChange = { AppSettings.setSeekIntervalSeconds(it.roundToInt()) },
                steps = 58,
                valueRange = 1f..60f,
                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.History,
                title = stringResource(R.string.recent_play_threshold),
                subtitle = stringResource(R.string.recent_play_threshold_subtitle),
                trailing = {
                    Text(
                        text = stringResource(R.string.recent_play_threshold_value, recentlyPlayedThresholdSeconds),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.labelLarge,
                    )
                },
            )
            Slider(
                value = recentlyPlayedThresholdSeconds.toFloat(),
                onValueChange = { AppSettings.setRecentlyPlayedThresholdSeconds(it.roundToInt()) },
                valueRange = 0f..AppSettings.MAX_RECENT_PLAY_THRESHOLD_SECONDS.toFloat(),
                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.FastForward,
                title = stringResource(R.string.seek_button_mode),
                subtitle = stringResource(R.string.seek_button_mode_subtitle),
            )
            SegmentedControl(
                options = listOf(
                    stringResource(R.string.seek_buttons_off),
                    stringResource(R.string.seek_buttons_always),
                    stringResource(R.string.seek_buttons_long_tracks),
                ),
                selectedIndex = SeekButtonMode.entries.indexOf(seekButtonMode),
                onSelect = { AppSettings.setSeekButtonMode(SeekButtonMode.entries[it]) },
                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Schedule,
                title = stringResource(R.string.show_track_duration_instead_of_remaining),
                subtitle = stringResource(R.string.show_track_duration_instead_of_remaining_subtitle),
                trailing = {
                    Switch(
                        checked = showTrackDurationInsteadOfRemaining,
                        onCheckedChange = AppSettings::setShowTrackDurationInsteadOfRemaining,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = {
                    AppSettings.setShowTrackDurationInsteadOfRemaining(!showTrackDurationInsteadOfRemaining)
                },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.VisibilityOff,
                title = stringResource(R.string.hide_seek_button_labels),
                subtitle = stringResource(R.string.hide_seek_button_labels_subtitle),
                trailing = {
                    Switch(
                        checked = hideSeekButtonLabels,
                        onCheckedChange = AppSettings::setHideSeekButtonLabels,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setHideSeekButtonLabels(!hideSeekButtonLabels) },
            )
            RowDivider()
            PlaybackAudioEffectsRows(
                onOpenEqualizer = { openEqualizerPage?.invoke() ?: run { showEqualizerSheet = true } },
                onOpenDownmix = { showDownmixSheet = true },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.GraphicEq,
                title = stringResource(R.string.popup_external_audio_player),
                subtitle = stringResource(R.string.popup_external_audio_player_subtitle),
                trailing = {
                    Switch(
                        checked = popupExternalAudioPlayer,
                        onCheckedChange = setPopupExternalAudioPlayerWithPermission,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = {
                    setPopupExternalAudioPlayerWithPermission(!popupExternalAudioPlayer)
                },
            )
        }

        if (shows(SettingsCategory.PLAYER)) SettingsGroup(header = stringResource(R.string.player_controls)) {
            playerControlOrder.forEachIndexed { index, control ->
                if (index > 0) RowDivider()
                val title = when (control) {
                    PlayerControl.SHUFFLE -> stringResource(R.string.player_control_shuffle)
                    PlayerControl.REPEAT -> stringResource(R.string.player_control_repeat)
                    PlayerControl.LYRICS -> stringResource(R.string.player_control_lyrics)
                    PlayerControl.LIKE -> stringResource(R.string.player_control_like)
                    PlayerControl.QUEUE -> stringResource(R.string.player_control_queue)
                    PlayerControl.PLAYLIST -> stringResource(R.string.player_control_playlist)
                    PlayerControl.SEARCH -> stringResource(R.string.player_control_search)
                }
                SettingsRow(
                    icon = Icons.Rounded.Tune,
                    title = title,
                    subtitle = stringResource(R.string.player_control_order_subtitle),
                    trailing = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                enabled = index > 0,
                                onClick = { AppSettings.movePlayerControl(control, -1) },
                            ) {
                                Icon(
                                    Icons.Rounded.ArrowUpward,
                                    stringResource(R.string.move_up),
                                    tint = if (index > 0) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.outlineVariant,
                                )
                            }
                            IconButton(
                                enabled = index < playerControlOrder.lastIndex,
                                onClick = { AppSettings.movePlayerControl(control, 1) },
                            ) {
                                Icon(
                                    Icons.Rounded.ArrowDownward,
                                    stringResource(R.string.move_down),
                                    tint = if (index < playerControlOrder.lastIndex) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.outlineVariant,
                                )
                            }
                            Switch(
                                checked = control in visiblePlayerControls,
                                onCheckedChange = { AppSettings.setPlayerControlVisible(control, it) },
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                                ),
                            )
                        }
                    },
                )
            }
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.LibraryMusic,
                title = stringResource(R.string.player_playlist_library_icon),
                subtitle = stringResource(R.string.player_playlist_library_icon_subtitle),
                trailing = {
                    Switch(
                        checked = useLibraryIconForPlaylistControl,
                        onCheckedChange = AppSettings::setUseLibraryIconForPlaylistControl,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = {
                    AppSettings.setUseLibraryIconForPlaylistControl(!useLibraryIconForPlaylistControl)
                },
            )
            RowDivider()
            SettingsRow(
                icon = BitChordIcons.Star,
                title = stringResource(R.string.favorite_icon_star),
                subtitle = stringResource(R.string.favorite_icon_star_subtitle),
                trailing = {
                    Switch(
                        checked = favoriteUsesStar,
                        onCheckedChange = AppSettings::setFavoriteUsesStar,
                    )
                },
                onClick = { AppSettings.setFavoriteUsesStar(!favoriteUsesStar) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.VolumeOff,
                title = stringResource(R.string.prevent_play_at_zero_volume),
                subtitle = stringResource(R.string.prevent_play_at_zero_volume_subtitle),
                trailing = {
                    Switch(
                        checked = preventPlayAtZeroVolume,
                        onCheckedChange = AppSettings::setPreventPlayAtZeroVolume,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setPreventPlayAtZeroVolume(!preventPlayAtZeroVolume) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.VolumeOff,
                title = stringResource(R.string.pause_playback_at_zero_volume),
                subtitle = stringResource(R.string.pause_playback_at_zero_volume_subtitle),
                trailing = {
                    Switch(
                        checked = pausePlaybackAtZeroVolume,
                        onCheckedChange = AppSettings::setPausePlaybackAtZeroVolume,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setPausePlaybackAtZeroVolume(!pausePlaybackAtZeroVolume) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.VolumeUp,
                title = stringResource(R.string.warn_before_speaker_playback),
                subtitle = stringResource(R.string.warn_before_speaker_playback_subtitle),
                trailing = {
                    Switch(
                        checked = warnBeforeSpeakerPlayback,
                        onCheckedChange = AppSettings::setWarnBeforeSpeakerPlayback,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setWarnBeforeSpeakerPlayback(!warnBeforeSpeakerPlayback) },
            )
            RowDivider()
            PauseOnOutputDeviceChangeRow()
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Person,
                title = stringResource(R.string.hide_player_artist),
                subtitle = stringResource(R.string.hide_player_artist_subtitle),
                trailing = {
                    Switch(
                        checked = hidePlayerArtist,
                        onCheckedChange = AppSettings::setHidePlayerArtist,
                    )
                },
                onClick = { AppSettings.setHidePlayerArtist(!hidePlayerArtist) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Person,
                title = stringResource(R.string.hide_unknown_player_artist),
                subtitle = stringResource(R.string.hide_unknown_player_artist_subtitle),
                trailing = {
                    Switch(
                        checked = hideUnknownPlayerArtist,
                        onCheckedChange = AppSettings::setHideUnknownPlayerArtist,
                    )
                },
                onClick = { AppSettings.setHideUnknownPlayerArtist(!hideUnknownPlayerArtist) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Tune,
                title = stringResource(R.string.center_player_track_info),
                subtitle = stringResource(R.string.center_player_track_info_subtitle),
                trailing = {
                    Switch(
                        checked = centerPlayerTrackInfo,
                        onCheckedChange = AppSettings::setCenterPlayerTrackInfo,
                    )
                },
                onClick = { AppSettings.setCenterPlayerTrackInfo(!centerPlayerTrackInfo) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.MoreVert,
                title = stringResource(R.string.player_details_vertical_menu),
                subtitle = stringResource(R.string.player_details_vertical_menu_subtitle),
                trailing = {
                    Switch(
                        checked = playerDetailsVerticalMenu,
                        onCheckedChange = AppSettings::setPlayerDetailsVerticalMenu,
                    )
                },
                onClick = {
                    AppSettings.setPlayerDetailsVerticalMenu(!playerDetailsVerticalMenu)
                },
            )
        }

        if (shows(SettingsCategory.PLAYER)) {
            PlayerActionsSettingsGroups(
                quickActions = quickActions,
                audioCutterEnabled = audioCutterEnabled,
                hiddenPlayerDetailsActions = hiddenPlayerDetailsActions,
            )
        }

        if (shows(SettingsCategory.LYRICS)) SettingsGroup(header = stringResource(R.string.lyrics_display)) {
            SettingsRow(
                icon = Icons.AutoMirrored.Rounded.Notes,
                title = stringResource(R.string.lyrics_font_size),
                trailing = {
                    Text(
                        text = stringResource(R.string.lyrics_font_size_value, (lyricsFontScale * 100f).roundToInt()),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.labelLarge,
                    )
                },
            )
            Slider(
                value = lyricsFontScale,
                onValueChange = AppSettings::setLyricsFontScale,
                steps = 19,
                valueRange = 0.6f..1.6f,
                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            RowDivider()
            SettingsRow(
                icon = Icons.AutoMirrored.Rounded.Notes,
                title = stringResource(R.string.lyrics_text_alignment),
            )
            SegmentedControl(
                options = listOf(
                    stringResource(R.string.lyrics_align_left),
                    stringResource(R.string.lyrics_align_center),
                    stringResource(R.string.lyrics_align_right),
                ),
                selectedIndex = LyricsTextAlignment.entries.indexOf(lyricsTextAlignment),
                onSelect = { AppSettings.setLyricsTextAlignment(LyricsTextAlignment.entries[it]) },
                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            RowDivider()
            SettingsRow(
                icon = Icons.AutoMirrored.Rounded.Notes,
                title = stringResource(R.string.lyrics_furigana),
                subtitle = stringResource(R.string.lyrics_furigana_subtitle),
                trailing = { Switch(checked = showLyricsFurigana, onCheckedChange = AppSettings::setShowLyricsFurigana) },
                onClick = { AppSettings.setShowLyricsFurigana(!showLyricsFurigana) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.AutoMirrored.Rounded.Notes,
                title = stringResource(R.string.lyrics_auto_fit),
                subtitle = stringResource(R.string.lyrics_auto_fit_subtitle),
                trailing = { Switch(checked = autoFitOneLineLyrics, onCheckedChange = AppSettings::setAutoFitOneLineLyrics) },
                onClick = { AppSettings.setAutoFitOneLineLyrics(!autoFitOneLineLyrics) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.BlurOn,
                title = stringResource(R.string.frosted_compact_lyrics),
                subtitle = stringResource(R.string.frosted_compact_lyrics_subtitle),
                trailing = {
                    Switch(
                        checked = frostedCompactLyrics,
                        onCheckedChange = AppSettings::setFrostedCompactLyrics,
                    )
                },
                onClick = { AppSettings.setFrostedCompactLyrics(!frostedCompactLyrics) },
            )
        }

        if (shows(SettingsCategory.LOOKS)) SettingsGroup(header = stringResource(R.string.appearance)) {
            SettingsRow(icon = Icons.Rounded.Brightness4, title = stringResource(R.string.theme))
            SegmentedControl(
                options = ThemeMode.entries.map { it.localizedLabel() },
                selectedIndex = ThemeMode.entries.indexOf(theme),
                onSelect = { AppSettings.setThemeMode(ThemeMode.entries[it]) },
                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            RowDivider()
            CustomFontSettingsRows()
            RowDivider()
            GridSizeSettingsRows()
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.AutoAwesome,
                title = stringResource(R.string.app_icon),
                subtitle = stringResource(R.string.app_icon_subtitle),
                value = com.music.bitchord.ui.components.launcherIconLabel(launcherIcon),
                onClick = { showLauncherIconPicker = true },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.AutoAwesome,
                title = stringResource(R.string.match_button_accent_to_artwork),
                subtitle = stringResource(R.string.match_button_accent_to_artwork_subtitle),
                trailing = {
                    Switch(
                        checked = matchButtonAccentToArtwork,
                        onCheckedChange = AppSettings::setMatchButtonAccentToArtwork,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setMatchButtonAccentToArtwork(!matchButtonAccentToArtwork) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.AutoAwesome,
                title = stringResource(R.string.mini_player_artwork_color),
                subtitle = stringResource(R.string.mini_player_artwork_color_subtitle),
                trailing = {
                    Switch(
                        checked = miniPlayerArtworkColor,
                        onCheckedChange = AppSettings::setMiniPlayerArtworkColor,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setMiniPlayerArtworkColor(!miniPlayerArtworkColor) },
            )
            RowDivider()
            // Which transport buttons the mini player shows. With "play/pause
            // only", tracks change by swiping the artwork / title.
            val miniPlayerPlayPauseOnly by AppSettings.miniPlayerPlayPauseOnly.collectAsStateWithLifecycle()
            SettingsRow(
                icon = Icons.Rounded.SkipPrevious,
                title = stringResource(R.string.mini_player_buttons),
                subtitle = stringResource(R.string.mini_player_buttons_subtitle),
            )
            SegmentedControl(
                options = listOf(
                    stringResource(R.string.mini_player_buttons_all),
                    stringResource(R.string.mini_player_buttons_no_previous),
                    stringResource(R.string.mini_player_buttons_play_only),
                ),
                selectedIndex = when {
                    miniPlayerPlayPauseOnly -> 2
                    !miniPlayerPreviousButton -> 1
                    else -> 0
                },
                onSelect = { index ->
                    AppSettings.setMiniPlayerPlayPauseOnly(index == 2)
                    AppSettings.setMiniPlayerPreviousButton(index == 0)
                },
                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.BlurOn,
                title = stringResource(R.string.frosted_queue_manager),
                subtitle = stringResource(R.string.frosted_queue_manager_subtitle),
                trailing = {
                    Switch(
                        checked = frostedQueueManager,
                        onCheckedChange = AppSettings::setFrostedQueueManager,
                    )
                },
                onClick = { AppSettings.setFrostedQueueManager(!frostedQueueManager) },
            )
            // The player's menu is a glass popup now, so its "artwork colour
            // sheet" setting has nothing to colour and is hidden (its value is
            // kept). Coloured glass, under Liquid Glass, is the closest look.
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.BlurOn,
                title = stringResource(R.string.artwork_backdrop_blur),
                subtitle = stringResource(R.string.artwork_backdrop_blur_subtitle),
                value = stringResource(R.string.artwork_backdrop_blur_value, artworkBackdropBlurDp.roundToInt()),
            )
            Slider(
                value = artworkBackdropBlurDp,
                onValueChange = AppSettings::setArtworkBackdropBlurDp,
                valueRange = 0f..MAX_PLAYER_ARTWORK_BLUR_DP,
                steps = 31,
                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Fullscreen,
                title = stringResource(R.string.keep_screen_on),
                subtitle = stringResource(R.string.keep_screen_on_subtitle),
                trailing = {
                    Switch(checked = keepScreenOn, onCheckedChange = AppSettings::setKeepScreenOn)
                },
                onClick = { AppSettings.setKeepScreenOn(!keepScreenOn) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Fullscreen,
                title = stringResource(R.string.keep_screen_on_during_lyrics),
                subtitle = stringResource(R.string.keep_screen_on_during_lyrics_subtitle),
                trailing = {
                    Switch(
                        checked = keepScreenOnDuringLyrics,
                        onCheckedChange = AppSettings::setKeepScreenOnDuringLyrics,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = {
                    AppSettings.setKeepScreenOnDuringLyrics(!keepScreenOnDuringLyrics)
                },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Fullscreen,
                title = stringResource(R.string.show_status_bar),
                subtitle = stringResource(R.string.system_bar_visibility_subtitle),
                trailing = {
                    Switch(checked = showStatusBar, onCheckedChange = AppSettings::setShowStatusBar)
                },
                onClick = { AppSettings.setShowStatusBar(!showStatusBar) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Fullscreen,
                title = stringResource(R.string.show_navigation_bar),
                subtitle = stringResource(R.string.system_bar_visibility_subtitle),
                trailing = {
                    Switch(checked = showNavigationBar, onCheckedChange = AppSettings::setShowNavigationBar)
                },
                onClick = { AppSettings.setShowNavigationBar(!showNavigationBar) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.DragHandle,
                title = stringResource(R.string.show_player_drag_handle),
                subtitle = stringResource(R.string.show_player_drag_handle_subtitle),
                trailing = {
                    Switch(checked = showPlayerDragHandle, onCheckedChange = AppSettings::setShowPlayerDragHandle)
                },
                onClick = { AppSettings.setShowPlayerDragHandle(!showPlayerDragHandle) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.NotificationsOff,
                title = stringResource(R.string.quiet_mode),
                subtitle = stringResource(R.string.quiet_mode_subtitle),
                trailing = {
                    Switch(checked = quietMode, onCheckedChange = AppSettings::setQuietMode)
                },
                onClick = { AppSettings.setQuietMode(!quietMode) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.ScreenRotation,
                title = stringResource(R.string.screen_orientation),
                subtitle = stringResource(R.string.screen_orientation_subtitle),
            )
            SegmentedControl(
                options = listOf(
                    stringResource(R.string.orientation_system),
                    stringResource(R.string.orientation_portrait),
                    stringResource(R.string.orientation_landscape),
                ),
                selectedIndex = ScreenOrientationMode.entries.indexOf(orientationMode),
                onSelect = { AppSettings.setScreenOrientationMode(ScreenOrientationMode.entries[it]) },
                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Album,
                title = stringResource(R.string.preload_album_art),
                subtitle = stringResource(R.string.preload_album_art_subtitle),
                trailing = {
                    Switch(
                        checked = preloadAlbumArtOnStartup,
                        onCheckedChange = AppSettings::setPreloadAlbumArtOnStartup,
                    )
                },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Album,
                title = stringResource(R.string.persistent_local_artwork),
                subtitle = stringResource(R.string.persistent_local_artwork_subtitle),
                trailing = {
                    Switch(
                        checked = persistentLocalArtwork,
                        onCheckedChange = AppSettings::setPersistentLocalArtwork,
                    )
                },
                onClick = { AppSettings.setPersistentLocalArtwork(!persistentLocalArtwork) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Album,
                title = stringResource(R.string.preload_album_art_now),
                subtitle = stringResource(R.string.preload_album_art_now_subtitle),
                onClick = onPreloadArtworkNow,
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.MotionPhotosOff,
                title = stringResource(R.string.reduce_animation),
                subtitle = stringResource(R.string.reduce_animation_subtitle),
                trailing = {
                    Switch(
                        checked = reduceAnimation,
                        onCheckedChange = AppSettings::setReduceAnimation,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setReduceAnimation(!reduceAnimation) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.BlurOff,
                title = stringResource(R.string.reduce_dynamic_blur),
                subtitle = stringResource(R.string.reduce_dynamic_blur_subtitle),
                trailing = {
                    Switch(
                        checked = reduceDynamicBlur,
                        onCheckedChange = AppSettings::setReduceDynamicBlur,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setReduceDynamicBlur(!reduceDynamicBlur) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.AutoAwesome,
                title = stringResource(R.string.liquid_glass),
                subtitle = stringResource(
                    if (liquidGlassSupported) {
                        R.string.liquid_glass_subtitle
                    } else {
                        R.string.liquid_glass_unavailable
                    },
                ),
                enabled = liquidGlassSupported,
                trailing = {
                    Switch(
                        checked = liquidGlass,
                        onCheckedChange = AppSettings::setLiquidGlass,
                        enabled = liquidGlassSupported,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setLiquidGlass(!liquidGlass) },
            )
            if (liquidGlass && liquidGlassSupported) {
                RowDivider()
                // How the glass treats what is behind it: Tinque's milky glass,
                // or Mornye's clear pane with an optical rim.
                SettingsRow(
                    icon = Icons.Rounded.AutoAwesome,
                    title = stringResource(R.string.glass_render_style),
                    subtitle = stringResource(R.string.glass_render_style_subtitle),
                )
                SegmentedControl(
                    options = listOf(
                        stringResource(R.string.glass_render_style_frosted),
                        stringResource(R.string.glass_render_style_clear),
                    ),
                    selectedIndex = GlassRenderStyle.entries.indexOf(glassRenderStyle),
                    onSelect = { AppSettings.setGlassRenderStyle(GlassRenderStyle.entries[it]) },
                    modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                )
                if (glassRenderStyle == GlassRenderStyle.CLEAR) {
                    RowDivider()
                    SettingsRow(
                        icon = Icons.Rounded.Contrast,
                        title = stringResource(R.string.glass_clarity),
                        subtitle = stringResource(R.string.glass_clarity_subtitle),
                        trailing = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = stringResource(R.string.liquid_glass_opacity_value, (glassClarity * 100).roundToInt()),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                if (glassClarity != DEFAULT_GLASS_CLARITY) {
                                    Spacer(Modifier.width(4.dp))
                                    IconButton(
                                        onClick = { AppSettings.setGlassClarity(DEFAULT_GLASS_CLARITY) },
                                        modifier = Modifier.size(32.dp),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.RestartAlt,
                                            contentDescription = stringResource(R.string.reset_to_default),
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    }
                                }
                            }
                        },
                    )
                    Slider(
                        value = glassClarity,
                        onValueChange = AppSettings::setGlassClarity,
                        valueRange = 0f..1f,
                        steps = 19,
                        modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                    )
                    RowDivider()
                    SettingsRow(
                        icon = Icons.Rounded.Contrast,
                        title = stringResource(R.string.glass_shade),
                        subtitle = stringResource(R.string.glass_shade_subtitle),
                        trailing = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = stringResource(R.string.liquid_glass_opacity_value, (glassShade * 100).roundToInt()),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                if (glassShade != DEFAULT_GLASS_SHADE) {
                                    Spacer(Modifier.width(4.dp))
                                    IconButton(
                                        onClick = { AppSettings.setGlassShade(DEFAULT_GLASS_SHADE) },
                                        modifier = Modifier.size(32.dp),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.RestartAlt,
                                            contentDescription = stringResource(R.string.reset_to_default),
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    }
                                }
                            }
                        },
                    )
                    Slider(
                        value = glassShade,
                        onValueChange = AppSettings::setGlassShade,
                        valueRange = 0f..1f,
                        steps = 19,
                        modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                    )
                }
                if (glassRenderStyle == GlassRenderStyle.FROSTED) {
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.BlurOn,
                    title = stringResource(R.string.liquid_glass_blur),
                    subtitle = stringResource(R.string.liquid_glass_blur_subtitle),
                    trailing = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = stringResource(R.string.liquid_glass_blur_value, liquidGlassBlurDp.roundToInt()),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            if (liquidGlassBlurDp != AppSettings.DEFAULT_LIQUID_GLASS_BLUR_DP) {
                                Spacer(Modifier.width(4.dp))
                                IconButton(
                                    onClick = { AppSettings.setLiquidGlassBlurDp(AppSettings.DEFAULT_LIQUID_GLASS_BLUR_DP) },
                                    modifier = Modifier.size(32.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.RestartAlt,
                                        contentDescription = stringResource(R.string.reset_to_default),
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                            }
                        }
                    },
                )
                Slider(
                    value = liquidGlassBlurDp,
                    onValueChange = AppSettings::setLiquidGlassBlurDp,
                    valueRange = AppSettings.MIN_LIQUID_GLASS_BLUR_DP..AppSettings.MAX_LIQUID_GLASS_BLUR_DP,
                    steps = 21,
                    modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                )
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.Opacity,
                    title = stringResource(R.string.liquid_glass_opacity),
                    subtitle = stringResource(R.string.liquid_glass_opacity_subtitle),
                    trailing = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = stringResource(R.string.liquid_glass_opacity_value, (liquidGlassOpacity * 100).roundToInt()),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            if (liquidGlassOpacity != AppSettings.DEFAULT_LIQUID_GLASS_OPACITY) {
                                Spacer(Modifier.width(4.dp))
                                IconButton(
                                    onClick = { AppSettings.setLiquidGlassOpacity(AppSettings.DEFAULT_LIQUID_GLASS_OPACITY) },
                                    modifier = Modifier.size(32.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.RestartAlt,
                                        contentDescription = stringResource(R.string.reset_to_default),
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                            }
                        }
                    },
                )
                Slider(
                    value = liquidGlassOpacity,
                    onValueChange = AppSettings::setLiquidGlassOpacity,
                    valueRange = AppSettings.MIN_LIQUID_GLASS_OPACITY..AppSettings.MAX_LIQUID_GLASS_OPACITY,
                    steps = 11,
                    modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                )
                }
                // Coloured glass: the playing song's artwork colour over the glass.
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.Palette,
                    title = stringResource(R.string.tinted_glass),
                    subtitle = stringResource(R.string.tinted_glass_subtitle),
                    trailing = {
                        Switch(
                            checked = tintedGlass,
                            onCheckedChange = AppSettings::setTintedGlass,
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    },
                    onClick = { AppSettings.setTintedGlass(!tintedGlass) },
                )
                if (tintedGlass) {
                    RowDivider()
                    SettingsRow(
                        icon = Icons.Rounded.Opacity,
                        title = stringResource(R.string.tinted_glass_amount),
                        subtitle = stringResource(R.string.tinted_glass_amount_subtitle),
                        trailing = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = stringResource(R.string.liquid_glass_opacity_value, (tintedGlassAmount * 100).roundToInt()),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                if (tintedGlassAmount != AppSettings.DEFAULT_TINTED_GLASS_AMOUNT) {
                                    Spacer(Modifier.width(4.dp))
                                    IconButton(
                                        onClick = { AppSettings.setTintedGlassAmount(AppSettings.DEFAULT_TINTED_GLASS_AMOUNT) },
                                        modifier = Modifier.size(32.dp),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.RestartAlt,
                                            contentDescription = stringResource(R.string.reset_to_default),
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    }
                                }
                            }
                        },
                    )
                    Slider(
                        value = tintedGlassAmount,
                        onValueChange = { AppSettings.setTintedGlassAmount((it * 100).roundToInt() / 100f) },
                        valueRange = 0f..AppSettings.MAX_TINTED_GLASS_AMOUNT,
                        steps = 24,
                        modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                    )
                }
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.Speed,
                    title = stringResource(R.string.pill_motion_style),
                    subtitle = stringResource(R.string.pill_motion_style_subtitle),
                )
                SegmentedControl(
                    options = PillMotionStyle.entries.map { it.localizedLabel() },
                    selectedIndex = PillMotionStyle.entries.indexOf(pillMotionStyle),
                    onSelect = { AppSettings.setPillMotionStyle(PillMotionStyle.entries[it]) },
                    modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                )
                val hasCustomLiquidGlassParams = liquidGlassBlurDp != AppSettings.DEFAULT_LIQUID_GLASS_BLUR_DP ||
                    liquidGlassOpacity != AppSettings.DEFAULT_LIQUID_GLASS_OPACITY ||
                    pillMotionStyle != PillMotionStyle.DEFAULT
                AnimatedVisibility(visible = hasCustomLiquidGlassParams) {
                    Column {
                        RowDivider()
                        SettingsRow(
                            icon = Icons.Rounded.RestartAlt,
                            title = stringResource(R.string.liquid_glass_reset),
                            subtitle = stringResource(R.string.liquid_glass_reset_subtitle),
                            onClick = { AppSettings.resetLiquidGlassParams() },
                        )
                    }
                }
            }
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.ViewStream,
                title = stringResource(R.string.classic_nav_bar),
                subtitle = stringResource(R.string.classic_nav_bar_subtitle),
                trailing = {
                    Switch(
                        checked = classicNavBar,
                        onCheckedChange = AppSettings::setClassicNavBar,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setClassicNavBar(!classicNavBar) },
            )
            if (!classicNavBar) {
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.Lock,
                    title = stringResource(R.string.lock_bottom_bar_expanded),
                    subtitle = stringResource(R.string.lock_bottom_bar_expanded_subtitle),
                    trailing = {
                        Switch(
                            checked = lockBottomBarExpanded,
                            onCheckedChange = AppSettings::setLockBottomBarExpanded,
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    },
                    onClick = { AppSettings.setLockBottomBarExpanded(!lockBottomBarExpanded) },
                )
                if (!lockBottomBarExpanded) {
                    val bottomBarBounce by AppSettings.bottomBarBounce.collectAsStateWithLifecycle()
                    RowDivider()
                    SettingsRow(
                        icon = Icons.Rounded.Animation,
                        title = stringResource(R.string.bottom_bar_bounce),
                        subtitle = stringResource(R.string.bottom_bar_bounce_subtitle),
                        trailing = {
                            Switch(
                                checked = bottomBarBounce,
                                onCheckedChange = AppSettings::setBottomBarBounce,
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                                ),
                            )
                        },
                        onClick = { AppSettings.setBottomBarBounce(!bottomBarBounce) },
                    )
                }
                run {
                    val transportAnimation by AppSettings.transportAnimation.collectAsStateWithLifecycle()
                    RowDivider()
                    SettingsRow(
                        icon = Icons.Rounded.Animation,
                        title = stringResource(R.string.transport_animation),
                        subtitle = stringResource(R.string.transport_animation_subtitle),
                        trailing = {
                            Switch(
                                checked = transportAnimation,
                                onCheckedChange = AppSettings::setTransportAnimation,
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                                ),
                            )
                        },
                        onClick = { AppSettings.setTransportAnimation(!transportAnimation) },
                    )
                }
                // Independent of the lock: integrated, the bar is one capsule when expanded and
                // (unless locked) folds into [tab][now playing][search] on scroll.
                run {
                    RowDivider()
                    SettingsRow(
                        icon = Icons.Rounded.ViewStream,
                        title = stringResource(R.string.integrate_standalone_tab),
                        subtitle = stringResource(R.string.integrate_standalone_tab_subtitle),
                        trailing = {
                            Switch(
                                checked = integrateStandaloneTab,
                                onCheckedChange = AppSettings::setIntegrateStandaloneTab,
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                                ),
                            )
                        },
                        onClick = { AppSettings.setIntegrateStandaloneTab(!integrateStandaloneTab) },
                    )
                }
            }
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.LocalOffer,
                title = stringResource(R.string.hide_nav_bar_labels),
                subtitle = stringResource(R.string.hide_nav_bar_labels_subtitle),
                trailing = {
                    Switch(
                        checked = hideNavBarLabels,
                        onCheckedChange = AppSettings::setHideNavigationBarLabels,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setHideNavigationBarLabels(!hideNavBarLabels) },
            )
            RowDivider()
            SettingsRow(
                icon = if (useLucideTabIcons) BitChordIcons.TabHomeFilled else Icons.Rounded.AutoAwesome,
                title = stringResource(R.string.use_lucide_tab_icons),
                subtitle = stringResource(R.string.use_lucide_tab_icons_subtitle),
                trailing = {
                    Switch(
                        checked = useLucideTabIcons,
                        onCheckedChange = AppSettings::setUseLucideTabIcons,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setUseLucideTabIcons(!useLucideTabIcons) },
            )
        }
        if (shows(SettingsCategory.PLAYER)) SettingsGroup(header = stringResource(R.string.settings_category_player)) {
            SettingsRow(
                icon = Icons.Rounded.ViewStream,
                title = stringResource(R.string.phone_landscape_split_player),
                subtitle = stringResource(R.string.phone_landscape_split_player_subtitle),
                trailing = {
                    Switch(
                        checked = phoneLandscapeSplitPlayer,
                        onCheckedChange = AppSettings::setPhoneLandscapeSplitPlayer,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setPhoneLandscapeSplitPlayer(!phoneLandscapeSplitPlayer) },
            )
            RowDivider()
            // Only on a window large enough to have the choice: a phone has
            // one layout whatever this says.
            if (windowHeight != Dp.Unspecified &&
                com.music.bitchord.ui.player.largeScreenPlayerChoiceAvailable(windowWidth, windowHeight)
            ) {
                SettingsRow(
                    icon = Icons.Rounded.Fullscreen,
                    title = stringResource(R.string.large_screen_player),
                    subtitle = stringResource(R.string.large_screen_player_subtitle),
                )
                Text(
                    text = stringResource(R.string.large_screen_player_landscape),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 6.dp),
                )
                SegmentedControl(
                    options = listOf(
                        stringResource(R.string.large_screen_player_side_by_side),
                        stringResource(R.string.large_screen_player_two_column),
                    ),
                    selectedIndex = com.music.bitchord.data.settings.LandscapePlayerLayout.entries.indexOf(landscapePlayerLayout),
                    onSelect = {
                        AppSettings.setLandscapePlayerLayout(com.music.bitchord.data.settings.LandscapePlayerLayout.entries[it])
                    },
                    modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 12.dp),
                )
                Text(
                    text = stringResource(R.string.large_screen_player_portrait),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 6.dp),
                )
                SegmentedControl(
                    options = listOf(
                        stringResource(R.string.large_screen_player_two_column),
                        stringResource(R.string.large_screen_player_phone),
                    ),
                    selectedIndex = com.music.bitchord.data.settings.PortraitPlayerLayout.entries.indexOf(portraitPlayerLayout),
                    onSelect = {
                        AppSettings.setPortraitPlayerLayout(com.music.bitchord.data.settings.PortraitPlayerLayout.entries[it])
                    },
                    modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                )
                RowDivider()
            }
            // Left out where the player won't honour it: a window too wide for
            // the player to fill and too narrow to stand a page beside it keeps
            // the sleeve either way. A docked pane is a phone's width, so it does
            // honour it — see [fullBleedArtworkAvailable].
            if (fullBleedArtworkAvailable(windowWidth)) {
                SettingsRow(
                    icon = Icons.Rounded.Fullscreen,
                    title = stringResource(R.string.full_screen_cover_art),
                    subtitle = stringResource(R.string.full_screen_cover_art_subtitle),
                    trailing = {
                        Switch(
                            checked = fullBleedArtwork,
                            onCheckedChange = AppSettings::setFullBleedArtwork,
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    },
                    onClick = { AppSettings.setFullBleedArtwork(!fullBleedArtwork) },
                )
                RowDivider()
            }
            SettingsRow(
                icon = Icons.Rounded.ViewStream,
                title = stringResource(R.string.keep_original_artwork_aspect_ratio),
                subtitle = stringResource(R.string.keep_original_artwork_aspect_ratio_subtitle),
                trailing = {
                    Switch(
                        checked = keepOriginalArtworkAspectRatio,
                        onCheckedChange = AppSettings::setKeepOriginalArtworkAspectRatio,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = {
                    AppSettings.setKeepOriginalArtworkAspectRatio(!keepOriginalArtworkAspectRatio)
                },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Album,
                title = stringResource(R.string.keep_artwork_full_size_paused),
                subtitle = stringResource(R.string.keep_artwork_full_size_paused_subtitle),
                trailing = {
                    Switch(
                        checked = keepArtworkFullSizeWhenPaused,
                        onCheckedChange = AppSettings::setKeepArtworkFullSizeWhenPaused,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = {
                    AppSettings.setKeepArtworkFullSizeWhenPaused(!keepArtworkFullSizeWhenPaused)
                },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Gradient,
                title = stringResource(R.string.legacy_mesh_gradient),
                subtitle = stringResource(R.string.legacy_mesh_gradient_subtitle),
                trailing = {
                    Switch(
                        checked = legacyMeshGradient,
                        onCheckedChange = AppSettings::setLegacyMeshGradient,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setLegacyMeshGradient(!legacyMeshGradient) },
            )

        }
        if (shows(SettingsCategory.LYRICS)) SettingsGroup(header = stringResource(R.string.settings_category_lyrics)) {
            SettingsRow(
                icon = Icons.AutoMirrored.Rounded.Notes,
                title = stringResource(R.string.synced_lyrics),
                subtitle = stringResource(R.string.synced_lyrics_subtitle),
                trailing = {
                    Switch(
                        checked = syncedLyrics,
                        onCheckedChange = AppSettings::setSyncedLyrics,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setSyncedLyrics(!syncedLyrics) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.AutoMirrored.Rounded.Notes,
                title = stringResource(R.string.player_lyrics_strip),
                subtitle = stringResource(R.string.player_lyrics_strip_subtitle),
                trailing = {
                    Switch(
                        checked = showPlayerLyricsStrip,
                        onCheckedChange = AppSettings::setShowPlayerLyricsStrip,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setShowPlayerLyricsStrip(!showPlayerLyricsStrip) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.AutoMirrored.Rounded.Notes,
                title = stringResource(R.string.artwork_tap_opens_lyrics),
                subtitle = stringResource(R.string.artwork_tap_opens_lyrics_subtitle),
                trailing = {
                    Switch(
                        checked = artworkTapOpensLyrics,
                        onCheckedChange = AppSettings::setArtworkTapOpensLyrics,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setArtworkTapOpensLyrics(!artworkTapOpensLyrics) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.AutoMirrored.Rounded.Notes,
                title = stringResource(R.string.lyrics_replace_artwork_only),
                subtitle = stringResource(R.string.lyrics_replace_artwork_only_subtitle),
                trailing = {
                    Switch(
                        checked = lyricsReplaceArtworkOnly,
                        onCheckedChange = AppSettings::setLyricsReplaceArtworkOnly,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setLyricsReplaceArtworkOnly(!lyricsReplaceArtworkOnly) },
            )
            // Nothing to choose between while the feature is off, and the
            // sources are third-party services being reached on the user's
            // connection — which is the part worth being able to narrow.
            if (syncedLyrics) {
                RowDivider()
                SettingsRow(
                    icon = Icons.AutoMirrored.Rounded.Notes,
                    title = stringResource(R.string.hide_lyrics_status_text),
                    subtitle = stringResource(R.string.hide_lyrics_status_text_subtitle),
                    trailing = {
                        Switch(
                            checked = hideLyricsStatusText,
                            onCheckedChange = AppSettings::setHideLyricsStatusText,
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    },
                    onClick = { AppSettings.setHideLyricsStatusText(!hideLyricsStatusText) },
                )
                RowDivider()
            }
            SettingsRow(
                icon = Icons.AutoMirrored.Rounded.Notes,
                title = stringResource(R.string.hide_lyrics_saved_message),
                subtitle = stringResource(R.string.hide_lyrics_saved_message_subtitle),
                trailing = {
                    Switch(
                        checked = hideLyricsSavedMessage,
                        onCheckedChange = AppSettings::setHideLyricsSavedMessage,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setHideLyricsSavedMessage(!hideLyricsSavedMessage) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.AutoMirrored.Rounded.Notes,
                title = stringResource(R.string.hide_lyrics_unavailable_label),
                subtitle = stringResource(R.string.hide_lyrics_unavailable_label_subtitle),
                trailing = {
                    Switch(
                        checked = hideLyricsUnavailableLabel,
                        onCheckedChange = AppSettings::setHideLyricsUnavailableLabel,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setHideLyricsUnavailableLabel(!hideLyricsUnavailableLabel) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.MusicNote,
                title = stringResource(R.string.hide_lyrics_gap_note),
                subtitle = stringResource(R.string.hide_lyrics_gap_note_subtitle),
                trailing = {
                    Switch(
                        checked = hideLyricsGapNote,
                        onCheckedChange = AppSettings::setHideLyricsGapNote,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setHideLyricsGapNote(!hideLyricsGapNote) },
            )
            // The lyrics page's own small transport is gone (lyrics now open inside
            // the player, with its controls left in place), so its settings are
            // hidden. Their values are kept.
            if (LYRICS_PAGE_TRANSPORT_SETTINGS && (hideLyricsSavedMessage || hideLyricsUnavailableLabel)) {
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.FastRewind,
                    title = stringResource(R.string.lyrics_show_previous),
                    subtitle = stringResource(R.string.lyrics_transport_visibility_subtitle),
                    trailing = {
                        Switch(
                            checked = showLyricsPreviousControl,
                            onCheckedChange = AppSettings::setShowLyricsPreviousControl,
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    },
                    onClick = { AppSettings.setShowLyricsPreviousControl(!showLyricsPreviousControl) },
                )
                RowDivider()
                SettingsRow(
                    icon = if (showLyricsPlayPauseControl) com.music.bitchord.ui.icons.BitChordIcons.TransportPause else com.music.bitchord.ui.icons.BitChordIcons.TransportPlay,
                    title = stringResource(R.string.lyrics_show_play_pause),
                    subtitle = stringResource(R.string.lyrics_transport_visibility_subtitle),
                    trailing = {
                        Switch(
                            checked = showLyricsPlayPauseControl,
                            onCheckedChange = AppSettings::setShowLyricsPlayPauseControl,
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    },
                    onClick = { AppSettings.setShowLyricsPlayPauseControl(!showLyricsPlayPauseControl) },
                )
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.FastForward,
                    title = stringResource(R.string.lyrics_show_next),
                    subtitle = stringResource(R.string.lyrics_transport_visibility_subtitle),
                    trailing = {
                        Switch(
                            checked = showLyricsNextControl,
                            onCheckedChange = AppSettings::setShowLyricsNextControl,
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    },
                    onClick = { AppSettings.setShowLyricsNextControl(!showLyricsNextControl) },
                )
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.Tune,
                    title = stringResource(R.string.lyrics_transport_controls_centered),
                    subtitle = stringResource(R.string.lyrics_transport_controls_centered_subtitle),
                    trailing = {
                        Switch(
                            checked = lyricsTransportControlsCentered,
                            onCheckedChange = AppSettings::setLyricsTransportControlsCentered,
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    },
                    onClick = {
                        AppSettings.setLyricsTransportControlsCentered(!lyricsTransportControlsCentered)
                    },
                )
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.Tune,
                    title = stringResource(R.string.lyrics_transport_control_size),
                    subtitle = stringResource(R.string.lyrics_transport_control_size_subtitle),
                    trailing = {
                        Text(
                            text = stringResource(
                                R.string.lyrics_transport_control_size_value,
                                lyricsTransportControlSize.roundToInt(),
                            ),
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.labelLarge,
                        )
                    },
                )
                Slider(
                    value = lyricsTransportControlSize,
                    onValueChange = AppSettings::setLyricsTransportControlSize,
                    steps = 49,
                    valueRange = 14f..64f,
                    modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
                )
            }
            // Source ordering and lyric lookup only matter while lyrics are on.
            if (syncedLyrics) {
                RowDivider()
            SettingsRow(
                icon = Icons.Rounded.BlurOn,
                title = stringResource(R.string.blur_unfocused_lyrics),
                subtitle = stringResource(R.string.blur_unfocused_lyrics_subtitle),
                    trailing = {
                        Switch(
                            checked = lyricsBlur,
                            onCheckedChange = AppSettings::setLyricsBlur,
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    },
                    onClick = { AppSettings.setLyricsBlur(!lyricsBlur) },
                )
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.FileDownload,
                    title = stringResource(R.string.auto_embed_lyrics),
                    subtitle = stringResource(R.string.auto_embed_lyrics_subtitle),
                    trailing = {
                        Switch(
                            checked = autoEmbedLyrics,
                            onCheckedChange = AppSettings::setAutoEmbedLyrics,
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    },
                    onClick = { AppSettings.setAutoEmbedLyrics(!autoEmbedLyrics) },
                )
                run {
                    val autoStrictness by AppSettings.lyricsAutoStrictness.collectAsStateWithLifecycle()
                    val saveWordSync by AppSettings.lyricsSaveWordSync.collectAsStateWithLifecycle()
                    val levels = com.music.bitchord.data.lyrics.LyricsStrictness.entries
                    val current = levels.firstOrNull { it.name == autoStrictness } ?: com.music.bitchord.data.lyrics.LyricsStrictness.STANDARD
                    val manualForLocal by AppSettings.lyricsManualForLocal.collectAsStateWithLifecycle()
                    RowDivider()
                    SettingsRow(
                        icon = Icons.Rounded.Language,
                        title = stringResource(R.string.lyrics_manual_for_local_title),
                        subtitle = stringResource(R.string.lyrics_manual_for_local_subtitle),
                        trailing = {
                            Switch(
                                checked = manualForLocal,
                                onCheckedChange = AppSettings::setLyricsManualForLocal,
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                                ),
                            )
                        },
                        onClick = { AppSettings.setLyricsManualForLocal(!manualForLocal) },
                    )
                    RowDivider()
                    SettingsRow(
                        icon = Icons.Rounded.Language,
                        title = stringResource(R.string.lyrics_auto_strictness_title),
                        subtitle = stringResource(R.string.lyrics_auto_strictness_subtitle),
                        value = stringResource(
                            when (current) {
                                com.music.bitchord.data.lyrics.LyricsStrictness.STRICT -> R.string.lyrics_strict_strict
                                com.music.bitchord.data.lyrics.LyricsStrictness.STANDARD -> R.string.lyrics_strict_standard
                                com.music.bitchord.data.lyrics.LyricsStrictness.LOOSE -> R.string.lyrics_strict_loose
                                com.music.bitchord.data.lyrics.LyricsStrictness.TITLE_ONLY -> R.string.lyrics_strict_title_only
                            },
                        ),
                        // Each tap steps to the next level, round.
                        onClick = { AppSettings.setLyricsAutoStrictness(levels[(current.ordinal + 1) % levels.size].name) },
                    )
                    RowDivider()
                    SettingsRow(
                        icon = Icons.Rounded.FileDownload,
                        title = stringResource(R.string.lyrics_save_word_sync_title),
                        subtitle = stringResource(R.string.lyrics_save_word_sync_subtitle),
                        trailing = {
                            Switch(
                                checked = saveWordSync,
                                onCheckedChange = AppSettings::setLyricsSaveWordSync,
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                                ),
                            )
                        },
                        onClick = { AppSettings.setLyricsSaveWordSync(!saveWordSync) },
                    )
                }
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.Language,
                    title = stringResource(R.string.lyrics_sources),
                    subtitle = lyricsSourceOrder
                        .filter { it in lyricsSources }
                        .joinToString(", ") { it.label }
                        .ifEmpty { stringResource(R.string.no_lyrics_sources_enabled) },
                    trailing = { Chevron() },
                    onClick = onLyricsSources,
                )
                RowDivider()
                LyricsAiModelSettingsRow(onOpen = { lyricsAiModelOpenRequest++ })
            }
        }

        if (shows(SettingsCategory.LOOKS)) SettingsGroup(header = stringResource(R.string.main_navigation_tabs)) {
            val startupTitle = stringResource(when (startupTab) {
                MainNavigationTab.SONGS -> R.string.songs
                MainNavigationTab.ALBUMS -> R.string.albums
                MainNavigationTab.ARTISTS -> R.string.artists
                MainNavigationTab.LIBRARY -> R.string.library
                MainNavigationTab.SEARCH -> R.string.search
                MainNavigationTab.ALBUM_ARTISTS -> R.string.album_artists
                MainNavigationTab.FOLDERS -> R.string.folders
                MainNavigationTab.HOME -> R.string.home
            })
            SettingsRow(
                icon = Icons.Rounded.MusicNote,
                title = stringResource(R.string.startup_tab),
                subtitle = stringResource(R.string.startup_tab_subtitle),
                value = startupTitle,
                onClick = { showStartupTabPicker = true },
            )
            RowDivider()
            mainTabOrder.forEachIndexed { index, tab ->
                if (index > 0) RowDivider()
                val titleRes = when (tab) {
                    MainNavigationTab.SONGS -> R.string.songs
                    MainNavigationTab.ALBUMS -> R.string.albums
                    MainNavigationTab.ARTISTS -> R.string.artists
                    MainNavigationTab.LIBRARY -> R.string.library
                    MainNavigationTab.SEARCH -> R.string.search
                    MainNavigationTab.ALBUM_ARTISTS -> R.string.album_artists
                    MainNavigationTab.FOLDERS -> R.string.folders
                    MainNavigationTab.HOME -> R.string.home
                }
                val checked = if (tab == MainNavigationTab.ALBUM_ARTISTS) {
                    com.music.bitchord.data.settings.LocalLibraryTab.ALBUM_ARTISTS in localTabs
                } else tab in visibleMainTabs
                val icon = when (tab) {
                    MainNavigationTab.SONGS -> if (useLucideTabIcons) {
                        if (checked) BitChordIcons.TabSongsFilled else BitChordIcons.TabSongsOutline
                    } else Icons.Rounded.MusicNote
                    MainNavigationTab.ALBUMS -> if (useLucideTabIcons) {
                        if (checked) BitChordIcons.TabAlbumsFilled else BitChordIcons.TabAlbumsOutline
                    } else Icons.Rounded.Album
                    MainNavigationTab.ARTISTS -> if (useLucideTabIcons) {
                        if (checked) BitChordIcons.TabArtistsFilled else BitChordIcons.TabArtistsOutline
                    } else Icons.Rounded.Person
                    MainNavigationTab.LIBRARY -> if (useLucideTabIcons) {
                        if (checked) BitChordIcons.TabLibraryFilled else BitChordIcons.TabLibraryOutline
                    } else Icons.Rounded.LibraryMusic
                    MainNavigationTab.SEARCH -> if (useLucideTabIcons) {
                        if (checked) BitChordIcons.TabSearchFilled else BitChordIcons.TabSearchOutline
                    } else BitChordIcons.Search
                    MainNavigationTab.ALBUM_ARTISTS -> if (useLucideTabIcons) {
                        if (checked) BitChordIcons.TabAlbumArtistsFilled else BitChordIcons.TabAlbumArtistsOutline
                    } else Icons.Rounded.Person
                    MainNavigationTab.FOLDERS -> if (useLucideTabIcons) {
                        if (checked) BitChordIcons.TabFoldersFilled else BitChordIcons.TabFoldersOutline
                    } else Icons.Rounded.Folder
                    MainNavigationTab.HOME -> if (useLucideTabIcons) {
                        if (checked) BitChordIcons.TabHomeFilled else BitChordIcons.TabHomeOutline
                    } else Icons.Rounded.Home
                }
                val visibleMainCount = visibleMainTabs.size + if (
                    com.music.bitchord.data.settings.LocalLibraryTab.ALBUM_ARTISTS in localTabs
                ) 1 else 0
                SettingsRow(
                    icon = icon,
                    title = stringResource(titleRes),
                    subtitle = stringResource(R.string.navigation_tab_order_subtitle),
                    enabled = checked || visibleMainCount > 1,
                    trailing = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                enabled = index > 0,
                                onClick = { AppSettings.moveMainNavigationTab(tab, -1) },
                            ) {
                                Icon(
                                    Icons.Rounded.ArrowUpward,
                                    stringResource(R.string.move_up),
                                    tint = if (index > 0) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.outlineVariant,
                                )
                            }
                            IconButton(
                                enabled = index < mainTabOrder.lastIndex,
                                onClick = { AppSettings.moveMainNavigationTab(tab, 1) },
                            ) {
                                Icon(
                                    Icons.Rounded.ArrowDownward,
                                    stringResource(R.string.move_down),
                                    tint = if (index < mainTabOrder.lastIndex) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.outlineVariant,
                                )
                            }
                            Switch(
                                checked = checked,
                                enabled = checked || visibleMainTabs.size > 1,
                                onCheckedChange = { AppSettings.setMainNavigationTabVisible(tab, it) },
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                                ),
                            )
                        }
                    },
                )
            }
        }

        if (shows(SettingsCategory.SYSTEM)) SettingsGroup(header = stringResource(R.string.performance)) {
            SettingsRow(
                icon = BitChordIcons.Performance,
                title = stringResource(R.string.high_performance_mode),
                subtitle = if (highPerformanceMode) {
                    stringResource(R.string.high_performance_active, selectedPerformanceRefreshRate)
                } else {
                    stringResource(R.string.high_performance_subtitle)
                },
                badge = stringResource(R.string.beta),
                trailing = {
                    Switch(
                        checked = highPerformanceMode,
                        onCheckedChange = { enabled ->
                            if (enabled) {
                                showPerformanceWarning = true
                            } else {
                                AppSettings.setHighPerformanceMode(false)
                            }
                        },
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = {
                    if (highPerformanceMode) {
                        AppSettings.setHighPerformanceMode(false)
                    } else {
                        showPerformanceWarning = true
                    }
                },
            )
            if (highPerformanceMode) {
                RowDivider()
                SettingsRow(
                    icon = BitChordIcons.FrameRate,
                    title = stringResource(R.string.refresh_rate),
                )
                SegmentedControl(
                    options = supportedRefreshRates.map { "$it Hz" },
                    selectedIndex = supportedRefreshRates.indexOf(selectedPerformanceRefreshRate),
                    onSelect = { index ->
                        AppSettings.setPerformanceRefreshRate(supportedRefreshRates[index])
                    },
                    modifier = Modifier.padding(
                        start = TEXT_INSET,
                        end = ROW_INSET,
                        bottom = 14.dp,
                    ),
                )
            }
        }

        if (shows(SettingsCategory.LOCAL)) SettingsGroup(header = stringResource(R.string.local_music)) {
            SettingsRow(
                icon = Icons.Rounded.Folder,
                title = stringResource(R.string.music_folders),
                subtitle = stringResource(R.string.music_folders_subtitle),
                trailing = { Chevron() },
                onClick = { manageFoldersOpenRequest++ },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Tune,
                title = stringResource(R.string.local_library_tabs),
                subtitle = stringResource(R.string.local_library_tabs_subtitle),
            )
            localTabOrder.forEachIndexed { index, tab ->
                if (index > 0) RowDivider()
                val titleRes = when (tab) {
                    LocalLibraryTab.SONGS -> R.string.songs
                    LocalLibraryTab.ALBUMS -> R.string.albums
                    LocalLibraryTab.ARTISTS -> R.string.artists
                    LocalLibraryTab.FOLDERS -> R.string.folders
                    LocalLibraryTab.PLAYLISTS -> R.string.playlists
                    LocalLibraryTab.ALBUM_ARTISTS -> R.string.album_artists
                }
                val tabChecked = tab in localTabs
                val tabIcon = when (tab) {
                    LocalLibraryTab.SONGS -> if (useLucideTabIcons) {
                        if (tabChecked) BitChordIcons.TabSongsFilled else BitChordIcons.TabSongsOutline
                    } else Icons.Rounded.MusicNote
                    LocalLibraryTab.ALBUMS -> if (useLucideTabIcons) {
                        if (tabChecked) BitChordIcons.TabAlbumsFilled else BitChordIcons.TabAlbumsOutline
                    } else Icons.Rounded.Album
                    LocalLibraryTab.ARTISTS -> if (useLucideTabIcons) {
                        if (tabChecked) BitChordIcons.TabArtistsFilled else BitChordIcons.TabArtistsOutline
                    } else Icons.Rounded.Person
                    LocalLibraryTab.ALBUM_ARTISTS -> if (useLucideTabIcons) {
                        if (tabChecked) BitChordIcons.TabAlbumArtistsFilled else BitChordIcons.TabAlbumArtistsOutline
                    } else Icons.Rounded.Person
                    LocalLibraryTab.FOLDERS -> if (useLucideTabIcons) {
                        if (tabChecked) BitChordIcons.TabFoldersFilled else BitChordIcons.TabFoldersOutline
                    } else Icons.Rounded.Folder
                    LocalLibraryTab.PLAYLISTS -> if (useLucideTabIcons) {
                        if (tabChecked) BitChordIcons.TabPlaylistsFilled else BitChordIcons.TabPlaylistsOutline
                    } else Icons.Rounded.PlaylistPlay
                }
                val visible = tab in localTabs
                SettingsRow(
                    icon = tabIcon,
                    title = stringResource(titleRes),
                    subtitle = stringResource(R.string.navigation_tab_order_subtitle),
                    enabled = visible || localTabs.size > 1,
                    trailing = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                enabled = index > 0,
                                onClick = { AppSettings.moveLocalLibraryTab(tab, -1) },
                            ) {
                                Icon(Icons.Rounded.ArrowUpward, stringResource(R.string.move_up),
                                    tint = if (index > 0) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.outlineVariant)
                            }
                            IconButton(
                                enabled = index < localTabOrder.lastIndex,
                                onClick = { AppSettings.moveLocalLibraryTab(tab, 1) },
                            ) {
                                Icon(Icons.Rounded.ArrowDownward, stringResource(R.string.move_down),
                                    tint = if (index < localTabOrder.lastIndex) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.outlineVariant)
                            }
                            Switch(
                                checked = visible,
                                enabled = visible || localTabs.size > 1,
                                onCheckedChange = { AppSettings.setLocalLibraryTabVisible(tab, it) },
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                                ),
                            )
                        }
                    },
                )
            }
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Folder,
                title = stringResource(R.string.local_folder_hierarchy),
                subtitle = stringResource(R.string.local_folder_hierarchy_subtitle),
                trailing = {
                    Switch(checked = localFolderHierarchy, onCheckedChange = AppSettings::setLocalFolderHierarchy)
                },
                onClick = { AppSettings.setLocalFolderHierarchy(!localFolderHierarchy) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.FolderOpen,
                title = stringResource(R.string.music_folder_root),
                subtitle = if (localMusicFolderUri.isNotBlank()) localMusicFolderUri else stringResource(R.string.auto_detected),
                trailing = {
                    if (localMusicFolderUri.isNotBlank()) {
                        IconButton(onClick = { AppSettings.setLocalMusicFolderPath("") }) {
                            Icon(
                                imageVector = Icons.Rounded.Clear,
                                contentDescription = "Reset",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    } else {
                        Chevron()
                    }
                },
                onClick = { musicFolderPicker.launch(null) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Album,
                title = stringResource(R.string.full_screen_collection_artwork),
                subtitle = stringResource(R.string.full_screen_collection_artwork_subtitle),
                trailing = {
                    Switch(checked = fullScreenCollectionArtwork, onCheckedChange = AppSettings::setFullScreenCollectionArtwork)
                },
                onClick = { AppSettings.setFullScreenCollectionArtwork(!fullScreenCollectionArtwork) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.VisibilityOff,
                title = stringResource(R.string.hide_collection_top_bar),
                subtitle = stringResource(R.string.hide_collection_top_bar_subtitle),
                trailing = {
                    Switch(
                        checked = hideCollectionTopBar,
                        onCheckedChange = AppSettings::setHideCollectionTopBar,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setHideCollectionTopBar(!hideCollectionTopBar) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Person,
                title = stringResource(R.string.artists_open_albums),
                subtitle = stringResource(R.string.artists_open_albums_subtitle),
                trailing = {
                    Switch(checked = artistsOpenAlbums, onCheckedChange = AppSettings::setArtistsOpenAlbums)
                },
                onClick = { AppSettings.setArtistsOpenAlbums(!artistsOpenAlbums) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Album,
                title = stringResource(R.string.shuffle_artist_albums),
                subtitle = stringResource(R.string.shuffle_artist_albums_subtitle),
                trailing = {
                    Switch(checked = shuffleArtistAlbums, onCheckedChange = AppSettings::setShuffleArtistAlbums)
                },
                onClick = { AppSettings.setShuffleArtistAlbums(!shuffleArtistAlbums) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Cloud,
                title = stringResource(R.string.online_album_artist_artwork),
                subtitle = stringResource(R.string.online_album_artist_artwork_subtitle),
                trailing = {
                    Switch(
                        checked = onlineAlbumArtistArtwork,
                        onCheckedChange = AppSettings::setOnlineAlbumArtistArtwork,
                    )
                },
                onClick = { AppSettings.setOnlineAlbumArtistArtwork(!onlineAlbumArtistArtwork) },
            )
            RowDivider()
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
                SettingsRow(
                    icon = Icons.Rounded.FolderSpecial,
                    title = stringResource(R.string.all_files_access),
                    subtitle = if (hasAllFiles) {
                        "Granted — tags and lyrics are edited directly without prompts"
                    } else {
                        "Grant access to edit tags and embed lyrics without system prompts"
                    },
                    trailing = {
                        if (hasAllFiles) {
                            Icon(
                                Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                            )
                        } else {
                            Chevron()
                        }
                    },
                    onClick = {
                        runCatching {
                            allFilesSettingsLauncher.launch(LocalMediaRepository.createAllFilesAccessIntent(context))
                        }.onFailure {
                            LocalMediaRepository.requestAllFilesAccess(context)
                        }
                    },
                )
                RowDivider()
            }
            SettingsRow(
                icon = Icons.Rounded.FilterAlt,
                title = stringResource(R.string.filter_non_music_audio),
                subtitle = stringResource(R.string.filter_non_music_audio_subtitle),
                trailing = {
                    Switch(
                        checked = filterNonMusicAudio,
                        onCheckedChange = AppSettings::setFilterNonMusicAudio,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setFilterNonMusicAudio(!filterNonMusicAudio) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Album,
                title = stringResource(R.string.playlist_song_artwork),
                subtitle = stringResource(R.string.playlist_song_artwork_subtitle),
                trailing = {
                    Switch(
                        checked = showPlaylistSongArtwork,
                        onCheckedChange = AppSettings::setShowPlaylistSongArtwork,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setShowPlaylistSongArtwork(!showPlaylistSongArtwork) },
            )
        }

        if (shows(SettingsCategory.SYSTEM)) SettingsGroup(header = stringResource(R.string.storage)) {
            SettingsRow(
                icon = Icons.Rounded.DeleteSweep,
                title = stringResource(R.string.clear_image_cache),
                subtitle = stringResource(R.string.clear_image_cache_subtitle),
                onClick = {
                    val loader = SingletonImageLoader.get(context)
                    loader.memoryCache?.clear()
                    loader.diskCache?.clear()
                    Toast.makeText(context, context.getString(R.string.image_cache_cleared), Toast.LENGTH_SHORT).show()
                },
            )
        }

        if (shows(SettingsCategory.LOCAL)) SettingsGroup(header = stringResource(R.string.playlist_tools)) {
            SettingsRow(
                icon = Icons.Rounded.FileUpload,
                title = stringResource(R.string.import_m3u_playlist),
                subtitle = stringResource(R.string.import_m3u_subtitle),
                onClick = {
                    m3uPicker.launch(
                        arrayOf(
                            "audio/x-mpegurl",
                            "application/vnd.apple.mpegurl",
                            "application/x-mpegurl",
                            "audio/mpegurl",
                            "text/plain",
                            "application/octet-stream",
                            "*/*",
                        ),
                    )
                },
            )
            RowDivider()
            SettingsRow(
                icon = com.music.bitchord.ui.icons.BitChordIcons.TransportPlay,
                title = stringResource(R.string.play_cue_sheet),
                subtitle = stringResource(R.string.play_cue_sheet_subtitle),
                onClick = {
                    cuePicker.launch(arrayOf("application/x-cue", "text/plain", "application/octet-stream", "*/*"))
                },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.PlaylistPlay,
                title = stringResource(R.string.import_musicolet_backup),
                subtitle = stringResource(R.string.import_musicolet_backup_subtitle),
                onClick = {
                    musicoletBackupPicker.launch(
                        arrayOf("application/zip", "application/x-zip-compressed", "application/octet-stream", "*/*"),
                    )
                },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.PlaylistPlay,
                title = stringResource(R.string.manage_playlist_order),
                subtitle = stringResource(R.string.manage_playlist_order_subtitle),
                onClick = { showPlaylistOrderDialog = true },
            )
        }

        if (shows(SettingsCategory.DATA)) SettingsGroup(header = stringResource(R.string.your_data)) {
            SettingsRow(
                icon = Icons.Rounded.BarChart,
                title = stringResource(R.string.replay),
                subtitle = stringResource(R.string.replay_subtitle),
                onClick = onOpenReplay,
            )
            RowDivider()
            HeatSettingsRows(
                onOpenMusic2Emo = { music2EmoOpenRequest++ },
                onOpenExcludedFolders = { recommendationFoldersOpenRequest++ },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.LocalOffer,
                title = stringResource(R.string.work_out_genres),
                subtitle = if (replayGenres) {
                    stringResource(R.string.replay_genres_enabled_subtitle)
                } else {
                    stringResource(R.string.replay_genres_disabled_subtitle)
                },
                trailing = {
                    Switch(
                        checked = replayGenres,
                        onCheckedChange = AppSettings::setReplayGenres,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setReplayGenres(!replayGenres) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.FileUpload,
                title = stringResource(R.string.export_data),
                subtitle = exportStatus ?: stringResource(R.string.export_data_subtitle),
                onClick = { exportPicker.launch(Backup.suggestedName()) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.FileDownload,
                title = stringResource(R.string.import_data),
                subtitle = importStatus ?: stringResource(R.string.import_data_subtitle),
                onClick = { confirmImport = true },
            )
        }

        if (shows(SettingsCategory.OTHER)) SettingsGroup(
            header = stringResource(R.string.miscellaneous),
            footer = stringResource(R.string.miscellaneous_footer),
        ) {
            SettingsRow(
                icon = Icons.Rounded.PlaylistPlay,
                title = stringResource(R.string.play_next_on_swipe),
                subtitle = if (swipeToPlayNext) {
                    stringResource(R.string.swipe_plays_next)
                } else {
                    stringResource(R.string.swipe_adds_to_queue)
                },
                trailing = {
                    Switch(
                        checked = swipeToPlayNext,
                        onCheckedChange = AppSettings::setSwipeToPlayNext,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setSwipeToPlayNext(!swipeToPlayNext) },
            )
            RowDivider()
            VolumeHandoffRows()
            RowDivider()
            SettingsRow(
                icon = com.music.bitchord.ui.icons.BitChordIcons.Infinity,
                title = stringResource(R.string.autoplay),
                subtitle = stringResource(R.string.autoplay_settings_subtitle),
            )
            SegmentedControl(
                options = listOf(
                    stringResource(R.string.autoplay_source_off),
                    stringResource(R.string.autoplay_source_youtube_music),
                    stringResource(R.string.autoplay_source_device),
                ),
                selectedIndex = com.music.bitchord.data.settings.AutoplaySource.entries.indexOf(autoplaySource),
                onSelect = { AppSettings.setAutoplaySource(com.music.bitchord.data.settings.AutoplaySource.entries[it]) },
                modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
            )
            // Only AutoPlay suggests anything, so with it off this has nothing to govern.
            if (autoplaySource != com.music.bitchord.data.settings.AutoplaySource.OFF) {
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.History,
                    title = stringResource(R.string.dont_repeat_songs),
                    subtitle = stringResource(R.string.dont_repeat_songs_subtitle),
                    trailing = {
                        Switch(
                            checked = dontRepeatSuggestions,
                            onCheckedChange = AppSettings::setDontRepeatSuggestions,
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    },
                    onClick = { AppSettings.setDontRepeatSuggestions(!dontRepeatSuggestions) },
                )
                ExcludeInstrumentalsSettingRow()
            }
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.MusicOff,
                title = stringResource(R.string.stop_music_on_close),
                subtitle = stringResource(R.string.stop_music_on_close_subtitle),
                trailing = {
                    Switch(
                        checked = stopOnTaskRemoved,
                        onCheckedChange = AppSettings::setStopOnTaskRemoved,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setStopOnTaskRemoved(!stopOnTaskRemoved) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.VolumeOff,
                title = stringResource(R.string.hide_volume_bar),
                subtitle = stringResource(R.string.hide_volume_bar_subtitle),
                trailing = {
                    Switch(
                        checked = hideVolumeBar,
                        onCheckedChange = AppSettings::setHideVolumeBar,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setHideVolumeBar(!hideVolumeBar) },
            )
            if (songTrimEnabled && !hideVolumeBar) {
                RowDivider()
                SettingsRow(
                    icon = Icons.Rounded.VolumeOff,
                    title = stringResource(R.string.song_trim_first),
                    subtitle = stringResource(R.string.song_trim_first_subtitle),
                    trailing = {
                        Switch(
                            checked = songTrimFirst,
                            onCheckedChange = AppSettings::setSongTrimFirst,
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = MaterialTheme.colorScheme.primary,
                                checkedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                        )
                    },
                    onClick = { AppSettings.setSongTrimFirst(!songTrimFirst) },
                )
            }
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Science,
                title = stringResource(R.string.beta_player_layout),
                subtitle = stringResource(R.string.beta_player_layout_subtitle),
                trailing = {
                    Switch(
                        checked = betaPlayerLayout,
                        onCheckedChange = AppSettings::setBetaPlayerLayout,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setBetaPlayerLayout(!betaPlayerLayout) },
            )
        }

        if (shows(SettingsCategory.OTHER)) SettingsGroup(header = stringResource(R.string.language)) {
            val selectedLanguage = AppCompatDelegate.getApplicationLocales().get(0)?.language
                ?: Locale.getDefault().language
            SettingsRow(
                icon = Icons.Rounded.Language,
                title = stringResource(R.string.app_language),
                subtitle = stringResource(languageDisplayNameRes(selectedLanguage)),
                onClick = onAppLanguage,
            )
        }

        if (shows(SettingsCategory.OTHER)) SettingsGroup(header = stringResource(R.string.advanced_options)) {
            SettingsRow(
                icon = Icons.Rounded.MusicNote,
                title = stringResource(R.string.youtube_music_enabled),
                subtitle = stringResource(R.string.youtube_music_enabled_subtitle),
                trailing = {
                    Switch(
                        checked = youtubeMusicEnabled,
                        onCheckedChange = AppSettings::setYoutubeMusicEnabled,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setYoutubeMusicEnabled(!youtubeMusicEnabled) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.Cloud,
                title = stringResource(R.string.offline_mode),
                subtitle = stringResource(R.string.offline_mode_subtitle),
                trailing = {
                    Switch(
                        checked = offlineMode,
                        onCheckedChange = AppSettings::setOfflineMode,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setOfflineMode(!offlineMode) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.GraphicEq,
                title = stringResource(R.string.show_nerd_stats),
                subtitle = stringResource(R.string.show_nerd_stats_subtitle),
                trailing = {
                    Switch(
                        checked = nerdStats,
                        onCheckedChange = AppSettings::setShowNerdStats,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setShowNerdStats(!nerdStats) },
            )
            RowDivider()
            SettingsRow(
                icon = Icons.Rounded.History,
                title = stringResource(R.string.lyrics_debug_logs),
                subtitle = stringResource(R.string.lyrics_debug_logs_subtitle),
                trailing = {
                    Switch(
                        checked = showLyricsLogs,
                        onCheckedChange = AppSettings::setShowLyricsLogs,
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            checkedBorderColor = MaterialTheme.colorScheme.primary,
                        ),
                    )
                },
                onClick = { AppSettings.setShowLyricsLogs(!showLyricsLogs) },
            )
        }

        Text(
            text = buildAnnotatedString {
                append("Tinque $version  ")
                val linkStyles = TextLinkStyles(
                    style = SpanStyle(
                        color = MaterialTheme.colorScheme.primary,
                        textDecoration = TextDecoration.Underline,
                    ),
                )
                withLink(LinkAnnotation.Url("https://github.com/Kdroidwin/MusicBeatSP", linkStyles)) {
                    append("GitHub")
                }
                append("  ")
                withLink(LinkAnnotation.Url("https://github.com/kushagrasinghx", linkStyles)) {
                    append(originalDeveloperLabel)
                }
                append("  ")
                withLink(LinkAnnotation.Url("https://discord.gg/pDdKfrdHY6", linkStyles)) {
                    append("Discord")
                }
            },
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, bottom = 8.dp),
        )
        }
    }
    FastScroller(
        scrollState = settingsScrollState,
        modifier = Modifier
            .align(Alignment.CenterEnd)
            .fillMaxHeight()
            .padding(
                top = contentPadding.calculateTopPadding(),
                bottom = contentPadding.calculateBottomPadding(),
            ),
    )
    }

    if (showLauncherIconPicker) {
        com.music.bitchord.ui.components.AppIconPicker(
            selected = launcherIcon,
            onPick = AppSettings::setLauncherIcon,
            onDismiss = { showLauncherIconPicker = false },
        )
    }

    if (showStartupTabPicker) {
        GlassAlertDialog(
            onDismissRequest = { showStartupTabPicker = false },
            title = { Text(stringResource(R.string.startup_tab)) },
            text = {
                Column {
                    mainTabOrder.filter {
                        it in visibleMainTabs || (
                            it == MainNavigationTab.ALBUM_ARTISTS &&
                                com.music.bitchord.data.settings.LocalLibraryTab.ALBUM_ARTISTS in localTabs
                        )
                    }.forEach { tab ->
                        val label = when (tab) {
                            MainNavigationTab.SONGS -> stringResource(R.string.songs)
                            MainNavigationTab.ALBUMS -> stringResource(R.string.albums)
                            MainNavigationTab.ARTISTS -> stringResource(R.string.artists)
                            MainNavigationTab.LIBRARY -> stringResource(R.string.library)
                            MainNavigationTab.SEARCH -> stringResource(R.string.search)
                            MainNavigationTab.ALBUM_ARTISTS -> stringResource(R.string.album_artists)
                            MainNavigationTab.FOLDERS -> stringResource(R.string.folders)
                            MainNavigationTab.HOME -> stringResource(R.string.home)
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    AppSettings.setStartupTab(tab)
                                    showStartupTabPicker = false
                                }
                                .padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            RadioButton(
                                selected = startupTab == tab,
                                onClick = {
                                    AppSettings.setStartupTab(tab)
                                    showStartupTabPicker = false
                                },
                            )
                            Text(label, modifier = Modifier.padding(start = 8.dp))
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showStartupTabPicker = false }) {
                    Text(stringResource(R.string.done))
                }
            },
        )
    }

    Music2EmoDialogsHost(openRequest = music2EmoOpenRequest)
    LyricsAiModelDialogsHost(openRequest = lyricsAiModelOpenRequest)
    ManageFoldersSheetHost(openRequest = manageFoldersOpenRequest)
    RecommendationExcludedFoldersSheetHost(openRequest = recommendationFoldersOpenRequest)




    // Asked before the picker opens rather than after a file is chosen: the
    // thing being confirmed is that this device's own history is about to be
    // thrown away, and that is true whichever file gets picked.
    if (confirmImport) {
        GlassAlertDialog(
            onDismissRequest = { confirmImport = false },
            title = { Text(stringResource(R.string.import_backup_title)) },
            text = {
                Text(stringResource(R.string.import_backup_warning))
            },
            confirmButton = {
                TextButton(onClick = {
                    confirmImport = false
                    importPicker.launch(arrayOf("application/json", "text/plain", "*/*"))
                }) {
                    Text(stringResource(R.string.choose_file))
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmImport = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }

    preparedM3uImport?.let { prepared ->
        GlassAlertDialog(
            onDismissRequest = { preparedM3uImport = null },
            title = { Text(stringResource(R.string.import_m3u_playlist)) },
            text = {
                Column {
                    Text(stringResource(R.string.m3u_import_ready, prepared.tracks.size, prepared.skippedCount))
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value = m3uPlaylistName,
                        onValueChange = { m3uPlaylistName = it },
                        label = { Text(stringResource(R.string.m3u_playlist_name)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            },
            confirmButton = {
                TextButton(
                    enabled = m3uPlaylistName.isNotBlank(),
                    onClick = {
                        val playlist = LocalPlaylistStore.createPlaylist(
                            name = m3uPlaylistName,
                            songIds = prepared.tracks.map { it.id },
                            songMetadata = prepared.metadata,
                            coverUrl = prepared.artworkUrl,
                        )
                        preparedM3uImport = null
                        Toast.makeText(
                            context,
                            context.getString(
                                R.string.m3u_import_summary,
                                playlist.songIds.size,
                                prepared.skippedCount,
                            ),
                            Toast.LENGTH_LONG,
                        ).show()
                    },
                ) {
                    Text(stringResource(R.string.import_m3u_playlist))
                }
            },
            dismissButton = {
                TextButton(onClick = { preparedM3uImport = null }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }

    preparedMusicoletBackup?.let { prepared ->
        val allSelected = prepared.playlists.isNotEmpty() &&
            selectedMusicoletPlaylistIds.size == prepared.playlists.size
        GlassAlertDialog(
            onDismissRequest = { preparedMusicoletBackup = null },
            title = { Text(stringResource(R.string.import_musicolet_backup)) },
            text = {
                Column {
                    Text(stringResource(R.string.musicolet_playlists_found, prepared.playlists.size))
                    if (prepared.playlists.sumOf { it.tracks.size } == 0 &&
                        prepared.playlists.any { it.skippedCount > 0 }
                    ) {
                        Text(
                            text = stringResource(R.string.musicolet_no_tracks_match_hint),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(top = 8.dp),
                        )
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selectedMusicoletPlaylistIds = if (allSelected) emptySet()
                                else prepared.playlists.map { it.id }.toSet()
                            }
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Checkbox(
                            checked = allSelected,
                            onCheckedChange = { checked ->
                                selectedMusicoletPlaylistIds = if (checked) prepared.playlists.map { it.id }.toSet()
                                else emptySet()
                            },
                        )
                        Text(stringResource(R.string.select_all_playlists))
                    }
                    Column(
                        modifier = Modifier
                            .heightIn(max = 420.dp)
                            .verticalScroll(rememberScrollState()),
                    ) {
                        prepared.playlists.forEachIndexed { index, playlist ->
                            if (index > 0) HorizontalDivider()
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectedMusicoletPlaylistIds = if (playlist.id in selectedMusicoletPlaylistIds) {
                                            selectedMusicoletPlaylistIds - playlist.id
                                        } else {
                                            selectedMusicoletPlaylistIds + playlist.id
                                        }
                                    }
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Checkbox(
                                    checked = playlist.id in selectedMusicoletPlaylistIds,
                                    onCheckedChange = { checked ->
                                        selectedMusicoletPlaylistIds = if (checked) {
                                            selectedMusicoletPlaylistIds + playlist.id
                                        } else {
                                            selectedMusicoletPlaylistIds - playlist.id
                                        }
                                    },
                                )
                                Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                                    Text(playlist.name, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                    Text(
                                        stringResource(
                                            R.string.musicolet_playlist_track_counts,
                                            playlist.tracks.size,
                                            playlist.skippedCount,
                                        ),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = selectedMusicoletPlaylistIds.isNotEmpty(),
                    onClick = {
                        val selected = prepared.playlists.filter { it.id in selectedMusicoletPlaylistIds }
                        var addedTracks = 0
                        var skippedEntries = 0
                        selected.forEach { playlist ->
                            val imported = LocalPlaylistStore.createPlaylist(
                                name = playlist.name,
                                songIds = playlist.tracks.map { it.id },
                                songMetadata = playlist.metadata,
                                coverUrl = playlist.artworkUrl,
                            )
                            addedTracks += imported.songIds.size
                            skippedEntries += playlist.skippedCount
                        }
                        preparedMusicoletBackup = null
                        Toast.makeText(
                            context,
                            context.getString(
                                R.string.musicolet_import_summary,
                                selected.size,
                                addedTracks,
                                skippedEntries,
                            ),
                            Toast.LENGTH_LONG,
                        ).show()
                    },
                ) { Text(stringResource(R.string.import_selected_playlists)) }
            },
            dismissButton = {
                TextButton(onClick = { preparedMusicoletBackup = null }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }

    if (showPlaylistOrderDialog) {
        GlassAlertDialog(
            onDismissRequest = { showPlaylistOrderDialog = false },
            title = { Text(stringResource(R.string.playlist_order_title)) },
            text = {
                if (localPlaylists.isEmpty()) {
                    Text(stringResource(R.string.no_playlists_to_reorder))
                } else {
                    Column(
                        modifier = Modifier
                            .heightIn(max = 420.dp)
                            .verticalScroll(rememberScrollState()),
                    ) {
                        localPlaylists.forEachIndexed { index, playlist ->
                            if (index > 0) HorizontalDivider()
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = playlist.name,
                                    modifier = Modifier.weight(1f),
                                    maxLines = 2,
                                    style = MaterialTheme.typography.bodyMedium,
                                )
                                Column(horizontalAlignment = Alignment.End) {
                                    TextButton(
                                        enabled = index > 0,
                                        onClick = { LocalPlaylistStore.movePlaylist(playlist.id, -1) },
                                    ) { Text(stringResource(R.string.move_playlist_up)) }
                                    TextButton(
                                        enabled = index < localPlaylists.lastIndex,
                                        onClick = { LocalPlaylistStore.movePlaylist(playlist.id, 1) },
                                    ) { Text(stringResource(R.string.move_playlist_down)) }
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showPlaylistOrderDialog = false }) {
                    Text(stringResource(R.string.close))
                }
            },
        )
    }

    if (showPerformanceWarning) {
        GlassAlertDialog(
            onDismissRequest = { showPerformanceWarning = false },
            title = { Text(stringResource(R.string.high_performance_before_enabling)) },
            text = { Text(stringResource(R.string.high_performance_battery_warning)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showPerformanceWarning = false
                        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                            data = Uri.fromParts("package", context.packageName, null)
                        }
                        val settingsIntent = intent.takeIf {
                            it.resolveActivity(context.packageManager) != null
                        } ?: Intent(Settings.ACTION_SETTINGS)
                        batterySettingsLauncher.launch(settingsIntent)
                    },
                ) {
                    Text(stringResource(R.string.open_battery_settings))
                }
            },
            dismissButton = {
                TextButton(onClick = { showPerformanceWarning = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }

    if (showPerformanceConfirmation) {
        GlassAlertDialog(
            onDismissRequest = { showPerformanceConfirmation = false },
            title = { Text(stringResource(R.string.enable_high_performance_title)) },
            text = { Text(stringResource(R.string.enable_high_performance_confirmation)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showPerformanceConfirmation = false
                        AppSettings.setHighPerformanceMode(true)
                    },
                ) {
                    Text(stringResource(R.string.enable))
                }
            },
            dismissButton = {
                TextButton(onClick = { showPerformanceConfirmation = false }) {
                    Text(stringResource(R.string.not_yet))
                }
            },
        )
    }

    if (showListenBrainzTokenDialog) {
        var tokenInput by remember { mutableStateOf(listenBrainzToken) }
        GlassAlertDialog(
            onDismissRequest = { showListenBrainzTokenDialog = false },
            title = { Text(stringResource(R.string.listenbrainz_token)) },
            text = {
                OutlinedTextField(
                    value = tokenInput,
                    onValueChange = { tokenInput = it },
                    label = { Text(stringResource(R.string.api_token)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    AppSettings.setListenBrainzToken(tokenInput.trim())
                    showListenBrainzTokenDialog = false
                }) {
                    Text(stringResource(R.string.save))
                }
            },
            dismissButton = {
                TextButton(onClick = { showListenBrainzTokenDialog = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }

    if (showLastfmLoginDialog) {
        var usernameInput by remember { mutableStateOf("") }
        var passwordInput by remember { mutableStateOf("") }
        var lastfmError by remember { mutableStateOf<String?>(null) }
        var lastfmLoading by remember { mutableStateOf(false) }
        GlassAlertDialog(
            onDismissRequest = { if (!lastfmLoading) showLastfmLoginDialog = false },
            title = { Text(stringResource(R.string.lastfm_login)) },
            text = {
                Column {
                    if (lastfmError != null) {
                        Text(
                            text = lastfmError!!,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(bottom = 8.dp),
                        )
                    }
                    OutlinedTextField(
                        value = usernameInput,
                        onValueChange = { usernameInput = it },
                        label = { Text(stringResource(R.string.username)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = passwordInput,
                        onValueChange = { passwordInput = it },
                        label = { Text(stringResource(R.string.password)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        lastfmLoading = true
                        lastfmError = null
                        scrobbleScope.launch {
                            try {
                                // Use the credentials supplied for this build.
                                LastFM.initialize(
                                    apiKey = AppSettings.lastfmApiKey.value,
                                    secret = AppSettings.lastfmSecret.value,
                                )
                                LastFM.getMobileSession(usernameInput.trim(), passwordInput)
                                    .onSuccess { auth ->
                                        AppSettings.setLastfmSessionKey(auth.session.key)
                                        AppSettings.setLastfmUsername(auth.session.name)
                                        AppSettings.setLastfmEnabled(true)
                                        showLastfmLoginDialog = false
                                    }
                                    .onFailure { e ->
                                        lastfmError = e.message ?: context.getString(R.string.login_failed)
                                    }
                            } catch (e: Exception) {
                                lastfmError = e.message ?: context.getString(R.string.login_failed)
                            } finally {
                                lastfmLoading = false
                            }
                        }
                    },
                    enabled = !lastfmLoading && usernameInput.isNotBlank() && passwordInput.isNotBlank(),
                ) {
                    Text(stringResource(if (lastfmLoading) R.string.signing_in else R.string.sign_in))
                }
            },
            dismissButton = {
                TextButton(onClick = { showLastfmLoginDialog = false }, enabled = !lastfmLoading) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }

    if (showEqualizerSheet) {
        com.music.bitchord.ui.screens.equalizer.EqualizerSheet(
            onDismiss = { showEqualizerSheet = false },
        )
    }

    if (showDownmixSheet) {
        DownmixSettingsSheet(
            onDismiss = { showDownmixSheet = false },
        )
    }

}

@Composable
private fun PlaybackAudioEffectsRows(
    onOpenEqualizer: () -> Unit,
    onOpenDownmix: () -> Unit,
) {
    val spatialAudio by AppSettings.spatialAudio.collectAsStateWithLifecycle()
    val parametricEqEnabled by AppSettings.parametricEqEnabled.collectAsStateWithLifecycle()
    val reverbEnabled by AppSettings.reverbEnabled.collectAsStateWithLifecycle()
    val hideLosslessLabel by AppSettings.hideLosslessLabel.collectAsStateWithLifecycle()

    SettingsRow(
        icon = Icons.Rounded.SurroundSound,
        title = stringResource(R.string.spatial_audio),
        subtitle = stringResource(R.string.spatial_audio_subtitle),
        trailing = {
            Switch(
                checked = spatialAudio,
                onCheckedChange = AppSettings::setSpatialAudio,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
        onClick = { AppSettings.setSpatialAudio(!spatialAudio) },
    )
    RowDivider()
    SettingsRow(
        icon = Icons.Rounded.GraphicEq,
        title = stringResource(R.string.parametric_eq),
        subtitle = stringResource(R.string.parametric_eq_subtitle),
        trailing = {
            Switch(
                checked = parametricEqEnabled,
                onCheckedChange = AppSettings::setParametricEqEnabled,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
        onClick = { AppSettings.setParametricEqEnabled(!parametricEqEnabled) },
    )
    RowDivider()
    SettingsRow(
        icon = Icons.Rounded.SurroundSound,
        title = stringResource(R.string.reverb),
        subtitle = stringResource(R.string.reverb_subtitle),
        trailing = {
            Switch(
                checked = reverbEnabled,
                onCheckedChange = AppSettings::setReverbEnabled,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
        onClick = { AppSettings.setReverbEnabled(!reverbEnabled) },
    )
    RowDivider()
    SettingsRow(
        icon = Icons.Rounded.Tune,
        title = stringResource(R.string.equalizer),
        subtitle = stringResource(R.string.equalizer_subtitle),
        onClick = onOpenEqualizer,
    )
    RowDivider()
    DownmixSettingsRow(onOpen = onOpenDownmix)
    RowDivider()
    SettingsRow(
        icon = Icons.Rounded.Headphones,
        title = stringResource(R.string.hide_lossless_label),
        subtitle = stringResource(R.string.hide_lossless_label_subtitle),
        trailing = {
            Switch(
                checked = hideLosslessLabel,
                onCheckedChange = AppSettings::setHideLosslessLabel,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
        onClick = { AppSettings.setHideLosslessLabel(!hideLosslessLabel) },
    )
}

@Composable
private fun PauseOnOutputDeviceChangeRow() {
    val pauseOnOutputDeviceChange by AppSettings.pauseOnOutputDeviceChange.collectAsStateWithLifecycle()
    SettingsRow(
        icon = Icons.Rounded.Headphones,
        title = stringResource(R.string.pause_on_output_device_change),
        subtitle = stringResource(R.string.pause_on_output_device_change_subtitle),
        trailing = {
            Switch(
                checked = pauseOnOutputDeviceChange,
                onCheckedChange = AppSettings::setPauseOnOutputDeviceChange,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
        onClick = { AppSettings.setPauseOnOutputDeviceChange(!pauseOnOutputDeviceChange) },
    )
}

/**
 * Grid size per page, as columns per row (2–5). The same values the pinch
 * gesture on a grid changes, so the two always agree.
 */
@Composable
private fun GridSizeSettingsRows() {
    SettingsRow(
        icon = Icons.Rounded.ViewStream,
        title = stringResource(R.string.grid_size),
        subtitle = stringResource(R.string.grid_size_subtitle),
    )
    val kinds = listOf(
        com.music.bitchord.data.settings.GridKind.SONGS to R.string.grid_size_songs,
        com.music.bitchord.data.settings.GridKind.ALBUMS to R.string.grid_size_albums,
        com.music.bitchord.data.settings.GridKind.ARTISTS to R.string.grid_size_artists,
        com.music.bitchord.data.settings.GridKind.LIBRARY to R.string.grid_size_library,
        com.music.bitchord.data.settings.GridKind.COLLECTION_SONGS to R.string.grid_size_collection,
    )
    kinds.forEach { (kind, labelRes) ->
        val columns = com.music.bitchord.ui.components.rememberGridColumns(kind)
        Column(modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = stringResource(labelRes),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = stringResource(R.string.grid_columns_value, columns),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            androidx.compose.material3.Slider(
                value = columns.toFloat(),
                onValueChange = { v -> AppSettings.setGridColumns(kind, v.roundToInt()) },
                valueRange = com.music.bitchord.data.settings.GridKind.MIN_COLUMNS.toFloat()..
                    com.music.bitchord.data.settings.GridKind.MAX_COLUMNS.toFloat(),
                steps = com.music.bitchord.data.settings.GridKind.MAX_COLUMNS - com.music.bitchord.data.settings.GridKind.MIN_COLUMNS - 1,
            )
        }
    }
    // Where a grid tile's title goes: under the artwork, or on it (square tiles).
    val titleOverlay by AppSettings.gridTitleOverlay.collectAsStateWithLifecycle()
    SettingsRow(
        icon = Icons.Rounded.ViewStream,
        title = stringResource(R.string.grid_titles),
        subtitle = stringResource(R.string.grid_titles_subtitle),
    )
    SegmentedControl(
        options = listOf(
            stringResource(R.string.grid_titles_below),
            stringResource(R.string.grid_titles_on_art),
        ),
        selectedIndex = if (titleOverlay) 1 else 0,
        onSelect = { AppSettings.setGridTitleOverlay(it == 1) },
        modifier = Modifier.padding(start = ROW_INSET, end = ROW_INSET, bottom = 14.dp),
    )
}

/**
 * App font: pick a .ttf / .otf to use everywhere, or go back to the built-in
 * face. The file is copied into app storage by [com.music.bitchord.ui.theme.CustomFont].
 */
@Composable
private fun CustomFontSettingsRows() {
    val context = LocalContext.current
    val fontName by AppSettings.customFontName.collectAsStateWithLifecycle()
    val fontPath by AppSettings.customFontPath.collectAsStateWithLifecycle()
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        com.music.bitchord.ui.theme.CustomFont.import(context, uri)
            .onSuccess { name ->
                android.widget.Toast.makeText(context, context.getString(R.string.font_applied, name), android.widget.Toast.LENGTH_SHORT).show()
            }
            .onFailure { err ->
                android.widget.Toast.makeText(context, context.getString(R.string.font_load_error, err.message.orEmpty()), android.widget.Toast.LENGTH_LONG).show()
            }
    }
    SettingsRow(
        icon = Icons.Rounded.TextFields,
        title = stringResource(R.string.font_title),
        subtitle = stringResource(R.string.font_subtitle),
        value = if (fontPath.isNotEmpty()) fontName.ifBlank { stringResource(R.string.font_custom) } else stringResource(R.string.font_default),
        onClick = {
            // Some file managers label fonts application/octet-stream, so accept anything
            // and let the import check the file.
            picker.launch(arrayOf("font/ttf", "font/otf", "font/sfnt", "application/x-font-ttf", "application/octet-stream", "*/*"))
        },
    )
    if (fontPath.isNotEmpty()) {
        RowDivider()
        SettingsRow(
            icon = Icons.Rounded.RestartAlt,
            title = stringResource(R.string.font_reset),
            onClick = { com.music.bitchord.ui.theme.CustomFont.reset(context) },
        )
    }
}

/** "3 months of listening" — the unit a backup is actually measured in. */
private fun Context.countOfMonths(months: Int): String = if (months == 0) {
    getString(R.string.no_listening_history)
} else {
    resources.getQuantityString(R.plurals.listening_month_count, months, months)
}



@Composable
private fun ThemeMode.localizedLabel(): String = stringResource(
    when (this) {
        ThemeMode.SYSTEM -> R.string.system
        ThemeMode.LIGHT -> R.string.light
        ThemeMode.DARK -> R.string.dark
        ThemeMode.AMOLED -> R.string.theme_amoled
        ThemeMode.ARTWORK -> R.string.theme_match_artwork
    },
)

@Composable
private fun PillMotionStyle.localizedLabel(): String = stringResource(
    when (this) {
        PillMotionStyle.FAST -> R.string.pill_motion_fast
        PillMotionStyle.FLUID -> R.string.pill_motion_fluid
        PillMotionStyle.RELAXED -> R.string.pill_motion_relaxed
    },
)

private fun openEqualizer(context: Context, sessionId: Int) {
    val intent = Intent(AudioEffect.ACTION_DISPLAY_AUDIO_EFFECT_CONTROL_PANEL).apply {
        putExtra(AudioEffect.EXTRA_AUDIO_SESSION, sessionId)
        putExtra(AudioEffect.EXTRA_PACKAGE_NAME, context.packageName)
        putExtra(AudioEffect.EXTRA_CONTENT_TYPE, AudioEffect.CONTENT_TYPE_MUSIC)
    }
    runCatching { context.startActivity(intent) }.onFailure {
        Toast.makeText(context, context.getString(R.string.no_equalizer), Toast.LENGTH_SHORT).show()
    }
}



// ---- Building blocks --------------------------------------------------------

internal val GroupShape = RoundedCornerShape(14.dp)
internal val GROUP_INSET = 16.dp
internal val ROW_INSET = 16.dp
internal val ICON_SIZE = 22.dp
internal val ICON_GAP = 14.dp

/** Where a row's text starts — dividers are inset to match, as on iOS. */
internal val TEXT_INSET = ROW_INSET + ICON_SIZE + ICON_GAP

/**
 * One inset card of rows, with an uppercase header above and an optional
 * plain-language [footer] below. Rows are separated by [RowDivider].
 */
@Composable
internal fun SettingsGroup(
    header: String? = null,
    footer: String? = null,
    content: @Composable () -> Unit,
) {
    if (header != null) {
        Text(
            text = header.uppercase(Locale.ROOT),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(
                start = GROUP_INSET + 4.dp,
                end = GROUP_INSET,
                top = 26.dp,
                bottom = 8.dp,
            ),
        )
    } else {
        Spacer(Modifier.height(26.dp))
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = GROUP_INSET)
            .clip(GroupShape)
            .background(MaterialTheme.colorScheme.surfaceVariant),
    ) {
        // A plain background does not establish LocalContentColor. Explicitly
        // provide the theme's foreground so default click ripples and controls
        // stay visible in both dark surfaces and AMOLED black.
        CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurface) {
            content()
        }
    }
    if (footer != null) {
        Text(
            text = footer,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(
                start = GROUP_INSET + 4.dp,
                end = GROUP_INSET + 4.dp,
                top = 8.dp,
            ),
        )
    }
}

@Composable
internal fun RowDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = TEXT_INSET),
        thickness = 0.5.dp,
        color = MaterialTheme.colorScheme.outline,
    )
}

/**
 * The standard row: glyph, title, optional subtitle, and on the right either
 * [trailing] (a switch, say) or the current [value] followed by a chevron.
 *
 * [iconPainter] is for the handful of rows whose glyph is a drawable rather
 * than a Material icon — the Dolby double-D, which is a mark and not something
 * to approximate with the nearest speaker outline. Exactly one of it and [icon]
 * is expected; the painter wins where both are given.
 */
@Composable
internal fun SettingsRow(
    icon: ImageVector? = null,
    title: String,
    subtitle: String? = null,
    subtitleContent: (@Composable () -> Unit)? = null,
    value: String? = null,
    badge: String? = null,
    enabled: Boolean = true,
    iconPainter: Painter? = null,
    onClick: (() -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (onClick != null && enabled) Modifier.clickable(onClick = onClick) else Modifier)
            .alpha(if (enabled) 1f else 0.45f)
            .heightIn(min = 52.dp)
            .padding(horizontal = ROW_INSET, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (iconPainter != null) {
            Icon(
                painter = iconPainter,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(ICON_SIZE),
            )
        } else if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(ICON_SIZE),
            )
        }
        Spacer(Modifier.width(ICON_GAP))
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false),
                )
                if (badge != null) {
                    Spacer(Modifier.width(8.dp))
                    Badge(badge)
                }
            }
            if (subtitleContent != null) {
                subtitleContent()
            } else if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 5,
                )
            }
        }
        Spacer(Modifier.width(12.dp))
        if (trailing != null) {
            trailing()
        } else if (value != null || onClick != null) {
            if (value != null) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                )
                Spacer(Modifier.width(4.dp))
            }
            Chevron()
        }
    }
}

/**
 * A toggle that reads as part of the option above it rather than a setting
 * of its own: no icon, no divider, and pulled up close against its parent
 * instead of getting the same breathing room a full [SettingsRow] gets.
 */
@Composable
internal fun SettingsSubRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    badge: String? = null,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(start = ROW_INSET, end = ROW_INSET, top = 0.dp, bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (badge != null) {
                Spacer(Modifier.width(8.dp))
                Badge(badge)
            }
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedTrackColor = MaterialTheme.colorScheme.primary,
                checkedBorderColor = MaterialTheme.colorScheme.primary,
            ),
        )
    }
}

/** Marks the connection whose ceiling is actually in force right now. */
@Composable
internal fun Badge(text: String) {
    Text(
        text = text.uppercase(Locale.ROOT),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier
            .clip(RoundedCornerShape(5.dp))
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.16f))
            .padding(horizontal = 6.dp, vertical = 2.dp),
    )
}

@Composable
internal fun Chevron() {
    Icon(
        Icons.Rounded.ChevronRight,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
        modifier = Modifier.size(20.dp),
    )
}

/** A continuous setting: label and current value on one line, track beneath. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SliderRow(
    icon: ImageVector,
    title: String,
    value: String,
    sliderValue: Float,
    onSliderValue: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    steps: Int,
    subtitle: String? = null,
) {
    val colors = SliderDefaults.colors(
        thumbColor = MaterialTheme.colorScheme.primary,
        activeTrackColor = MaterialTheme.colorScheme.primary,
        inactiveTrackColor = MaterialTheme.colorScheme.outline,
    )
    Column(Modifier.padding(start = ROW_INSET, end = ROW_INSET, top = 12.dp, bottom = 4.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(ICON_SIZE),
            )
            Spacer(Modifier.width(ICON_GAP))
            Column(Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                if (subtitle != null) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Spacer(Modifier.width(12.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Slider(
            value = sliderValue,
            onValueChange = onSliderValue,
            valueRange = valueRange,
            steps = steps,
            colors = colors,
            // Bare track: the step ticks and the end-stop dot are noise when the
            // value is already spelled out on the line above.
            track = { state ->
                SliderDefaults.Track(
                    sliderState = state,
                    colors = colors,
                    drawStopIndicator = null,
                    drawTick = { _, _ -> },
                )
            },
            modifier = Modifier.padding(start = ICON_SIZE + ICON_GAP),
        )
    }
}

/** Sign out: centered, accent-coloured, no glyph — the shape of a real one. */
@Composable
internal fun DestructiveRow(label: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 15.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}

/** Sliding pill selector, for the handful of settings with two or three states. */
@Composable
private fun SegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val haptics = LocalHapticFeedback.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(MaterialTheme.colorScheme.outline)
            .padding(2.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        options.forEachIndexed { index, label ->
            val chosen = index == selectedIndex
            val pill by animateColorAsState(
                targetValue = if (chosen) {
                    MaterialTheme.colorScheme.primary
                } else {
                    Color.Transparent
                },
                animationSpec = tween(160),
                label = "segmentPill",
            )
            val labelColor by animateColorAsState(
                targetValue = if (chosen) {
                    MaterialTheme.colorScheme.onPrimary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                animationSpec = tween(160),
                label = "segmentLabel",
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(pill)
                    .clickable {
                        if (!chosen) {
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onSelect(index)
                        }
                    }
                    .padding(vertical = 9.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    color = labelColor,
                    maxLines = 1,
                )
            }
        }
    }
}

/** The old lyrics page's transport settings: off since the page went away. */
private const val LYRICS_PAGE_TRANSPORT_SETTINGS = false


/**
 * A media volume for Tinque apart from the other apps' (VolumeHandoff), and,
 * on Android 12+, the "nearby devices" permission that lets it turn a
 * Bluetooth device back down when it connects with Tinque closed.
 */
@Composable
private fun VolumeHandoffRows() {
    val context = LocalContext.current
    val enabled by AppSettings.volumeHandoff.collectAsStateWithLifecycle()
    var canHear by remember { mutableStateOf(com.music.bitchord.playback.VolumeHandoff.canHearConnections(context)) }
    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        canHear = granted
    }
    SettingsRow(
        icon = Icons.Rounded.VolumeUp,
        title = stringResource(R.string.volume_handoff),
        subtitle = stringResource(R.string.volume_handoff_subtitle),
        trailing = {
            Switch(
                checked = enabled,
                onCheckedChange = AppSettings::setVolumeHandoff,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
        onClick = { AppSettings.setVolumeHandoff(!enabled) },
    )
    if (enabled && !canHear && android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
        SettingsRow(
            icon = Icons.Rounded.Bluetooth,
            title = stringResource(R.string.volume_handoff_bluetooth),
            subtitle = stringResource(R.string.volume_handoff_bluetooth_subtitle),
            onClick = { permission.launch(android.Manifest.permission.BLUETOOTH_CONNECT) },
        )
    }
}


/** The pages the settings split into when shown by category. */
private enum class SettingsCategory(val title: Int, val examples: Int, val icon: ImageVector) {
    PLAYBACK(R.string.playback, R.string.settings_category_playback_examples, Icons.Rounded.GraphicEq),
    PLAYER(R.string.settings_category_player, R.string.settings_category_player_examples, Icons.Rounded.Fullscreen),
    LYRICS(R.string.settings_category_lyrics, R.string.settings_category_lyrics_examples, Icons.AutoMirrored.Rounded.Notes),
    LOOKS(R.string.appearance, R.string.settings_category_looks_examples, Icons.Rounded.Brightness4),
    LOCAL(R.string.local_music, R.string.settings_category_local_examples, Icons.Rounded.MusicNote),
    SYSTEM(R.string.settings_category_system, R.string.settings_category_system_examples, Icons.Rounded.Tune),
    DATA(R.string.your_data, R.string.settings_category_data_examples, Icons.Rounded.FileDownload),
    OTHER(R.string.settings_category_other, R.string.settings_category_other_examples, Icons.Rounded.Language),
}

/**
 * The settings search as a Material 3 Expressive search bar: a filled pill
 * with no outline, whose corners tighten and whose fill lifts a step, on a
 * spring, while it is being typed in.
 */
@Composable
private fun ExpressiveSettingsSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val interaction = remember { MutableInteractionSource() }
    val focused by interaction.collectIsFocusedAsState()
    val springy = spring(dampingRatio = 0.6f, stiffness = 500f, visibilityThreshold = 0.05.dp)
    val corner by animateDpAsState(if (focused) 16.dp else 28.dp, springy, label = "searchCorner")
    val height by animateDpAsState(if (focused) 56.dp else 52.dp, springy, label = "searchHeight")
    val colors = MaterialTheme.colorScheme
    val fill by animateColorAsState(
        if (focused) colors.surfaceContainerHighest else colors.surfaceContainerHigh,
        label = "searchFill",
    )
    val iconTint by animateColorAsState(
        if (focused) colors.primary else colors.onSurfaceVariant,
        label = "searchIcon",
    )
    androidx.compose.foundation.text.BasicTextField(
        value = query,
        onValueChange = onQueryChange,
        singleLine = true,
        interactionSource = interaction,
        textStyle = MaterialTheme.typography.bodyLarge.copy(color = colors.onSurface),
        cursorBrush = androidx.compose.ui.graphics.SolidColor(colors.primary),
        modifier = modifier
            .height(height)
            .clip(RoundedCornerShape(corner))
            .background(fill),
        decorationBox = { field ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(start = 18.dp, end = 4.dp),
            ) {
                Icon(
                    imageVector = BitChordIcons.Search,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp),
                )
                Spacer(Modifier.width(12.dp))
                Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                    if (query.isEmpty()) {
                        Text(
                            text = stringResource(R.string.search_settings),
                            style = MaterialTheme.typography.bodyLarge,
                            color = colors.onSurfaceVariant,
                            maxLines = 1,
                        )
                    }
                    field()
                }
                if (query.isNotEmpty()) {
                    IconButton(onClick = { onQueryChange("") }) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = stringResource(R.string.settings_search_clear),
                            tint = colors.onSurfaceVariant,
                        )
                    }
                } else {
                    Spacer(Modifier.width(14.dp))
                }
            }
        },
    )
}

/** The round button beside the search bar that shows the settings by category. */
@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
private fun SettingsCategoryToggle(checked: Boolean, onToggle: () -> Unit) {
    val context = LocalContext.current
    val label = stringResource(R.string.settings_by_category)
    val colors = MaterialTheme.colorScheme
    val corner by animateDpAsState(
        if (checked) 16.dp else 26.dp,
        spring(dampingRatio = 0.55f, stiffness = 500f, visibilityThreshold = 0.05.dp),
        label = "categoryCorner",
    )
    val fill by animateColorAsState(if (checked) colors.primary else colors.surfaceContainerHigh, label = "categoryFill")
    val tint by animateColorAsState(if (checked) colors.onPrimary else colors.onSurfaceVariant, label = "categoryTint")
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(52.dp)
            .clip(RoundedCornerShape(corner))
            .background(fill)
            .semantics { contentDescription = label }
            .combinedClickable(
                role = androidx.compose.ui.semantics.Role.Switch,
                onClick = onToggle,
                onLongClick = { android.widget.Toast.makeText(context, label, android.widget.Toast.LENGTH_SHORT).show() },
            ),
    ) {
        Icon(
            imageVector = Icons.Rounded.GridView,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(22.dp),
        )
    }
}

/** The search bar, the by-category button, and the category list or open category's title. */
@Composable
private fun SettingsSearchHeader(
    query: String,
    onQueryChange: (String) -> Unit,
    byCategory: Boolean,
    openCategory: SettingsCategory?,
    onToggleByCategory: () -> Unit,
    onOpenCategory: (SettingsCategory) -> Unit,
    onCloseCategory: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 4.dp),
    ) {
        ExpressiveSettingsSearchBar(query = query, onQueryChange = onQueryChange, modifier = Modifier.weight(1f))
        SettingsCategoryToggle(checked = byCategory, onToggle = onToggleByCategory)
    }
    if (!byCategory || query.isNotBlank()) return
    if (openCategory == null) {
        SettingsGroup(header = stringResource(R.string.settings_categories)) {
            SettingsCategory.entries.forEachIndexed { index, category ->
                if (index > 0) RowDivider()
                SettingsRow(
                    icon = category.icon,
                    title = stringResource(category.title),
                    subtitle = stringResource(category.examples),
                    trailing = { Chevron() },
                    onClick = { onOpenCategory(category) },
                )
            }
        }
    } else {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp, end = 20.dp, top = 8.dp),
        ) {
            IconButton(onClick = onCloseCategory) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = stringResource(R.string.settings_categories),
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
            Text(
                text = stringResource(openCategory.title),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }
    }
}

@Composable
private fun PlayerActionsSettingsGroups(
    quickActions: List<PlayerQuickAction>,
    audioCutterEnabled: Boolean,
    hiddenPlayerDetailsActions: Set<PlayerDetailsAction>,
) {
    SettingsGroup(
        header = stringResource(R.string.player_quick_actions),
        footer = stringResource(R.string.player_quick_actions_subtitle),
    ) {
        PlayerQuickAction.entries.forEachIndexed { actionIndex, action ->
            if (actionIndex > 0) RowDivider()
            val titleRes = when (action) {
                PlayerQuickAction.LYRICS -> R.string.quick_action_lyrics
                PlayerQuickAction.ADD_TO_PLAYLIST -> R.string.quick_action_add_to_playlist
                PlayerQuickAction.PLAYBACK_TUNING -> R.string.quick_action_playback_tuning
                PlayerQuickAction.QUEUE -> R.string.quick_action_queue
                PlayerQuickAction.PLAYLISTS -> R.string.quick_action_playlists
                PlayerQuickAction.SEARCH -> R.string.quick_action_search
                PlayerQuickAction.ALBUM -> R.string.go_to_album
                PlayerQuickAction.ARTIST -> R.string.go_to_artist
                PlayerQuickAction.FOLDER -> R.string.go_to_folder
                PlayerQuickAction.EQUALIZER -> R.string.equalizer
                PlayerQuickAction.CHROMECAST -> R.string.chromecast
                PlayerQuickAction.SLEEP_TIMER -> R.string.sleep_timer
                PlayerQuickAction.TAG_EDITOR -> R.string.tag_editor
                PlayerQuickAction.EDIT_LYRICS -> R.string.edit_lyrics
                PlayerQuickAction.DETAILS -> R.string.details
                PlayerQuickAction.SHARE_SONG -> R.string.share_song
                PlayerQuickAction.SHARE_FILE -> R.string.share_file
                PlayerQuickAction.FAVORITE -> R.string.quick_action_favorite
            }
            val selectedIndex = quickActions.indexOf(action)
            SettingsRow(
                icon = when (action) {
                    PlayerQuickAction.LYRICS, PlayerQuickAction.EDIT_LYRICS -> Icons.AutoMirrored.Rounded.Notes
                    PlayerQuickAction.ADD_TO_PLAYLIST -> Icons.AutoMirrored.Rounded.PlaylistAdd
                    PlayerQuickAction.PLAYBACK_TUNING -> Icons.Rounded.Speed
                    PlayerQuickAction.QUEUE -> Icons.Rounded.PlaylistPlay
                    PlayerQuickAction.PLAYLISTS -> Icons.Rounded.LibraryMusic
                    PlayerQuickAction.SEARCH -> Icons.Rounded.FilterAlt
                    PlayerQuickAction.ALBUM -> Icons.Rounded.Album
                    PlayerQuickAction.ARTIST -> Icons.Rounded.Person
                    PlayerQuickAction.FOLDER -> Icons.Rounded.Folder
                    PlayerQuickAction.EQUALIZER -> Icons.Rounded.GraphicEq
                    PlayerQuickAction.CHROMECAST -> Icons.Rounded.Cast
                    PlayerQuickAction.SLEEP_TIMER -> Icons.Rounded.Bedtime
                    PlayerQuickAction.TAG_EDITOR -> Icons.Rounded.Edit
                    PlayerQuickAction.DETAILS -> Icons.Rounded.Info
                    PlayerQuickAction.SHARE_SONG,
                    PlayerQuickAction.SHARE_FILE -> Icons.Rounded.Share
                    PlayerQuickAction.FAVORITE -> BitChordIcons.Heart
                },
                title = stringResource(titleRes),
                subtitle = if (selectedIndex >= 0) stringResource(R.string.player_quick_action_order_subtitle) else null,
                trailing = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (selectedIndex >= 0) {
                            IconButton(
                                enabled = selectedIndex > 0,
                                onClick = { AppSettings.movePlayerQuickAction(action, -1) },
                            ) {
                                Icon(
                                    Icons.Rounded.ArrowUpward,
                                    stringResource(R.string.move_up),
                                    tint = if (selectedIndex > 0) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.outlineVariant,
                                )
                            }
                            IconButton(
                                enabled = selectedIndex < quickActions.lastIndex,
                                onClick = { AppSettings.movePlayerQuickAction(action, 1) },
                            ) {
                                Icon(
                                    Icons.Rounded.ArrowDownward,
                                    stringResource(R.string.move_down),
                                    tint = if (selectedIndex < quickActions.lastIndex) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.outlineVariant,
                                )
                            }
                        }
                        Switch(
                            checked = selectedIndex >= 0,
                            onCheckedChange = { checked ->
                                AppSettings.setPlayerQuickActions(
                                    if (checked) quickActions + action else quickActions - action,
                                )
                            },
                        )
                    }
                },
            )
        }
    }

    SettingsGroup(
        header = stringResource(R.string.player_details_actions),
        footer = stringResource(R.string.player_details_actions_subtitle),
    ) {
        SettingsRow(
            icon = Icons.Rounded.AudioFile,
            title = stringResource(R.string.audio_cutter_enabled),
            subtitle = stringResource(R.string.audio_cutter_enabled_subtitle),
            trailing = {
                Switch(
                    checked = audioCutterEnabled,
                    onCheckedChange = AppSettings::setAudioCutterEnabled,
                )
            },
            onClick = { AppSettings.setAudioCutterEnabled(!audioCutterEnabled) },
        )
        PlayerDetailsAction.entries.forEach { action ->
            RowDivider()
            val title = stringResource(when (action) {
                PlayerDetailsAction.ALBUM -> R.string.go_to_album
                PlayerDetailsAction.ARTIST -> R.string.go_to_artist
                PlayerDetailsAction.FOLDER -> R.string.go_to_folder
                PlayerDetailsAction.ADD_TO_PLAYLIST -> R.string.add_to_playlist
                PlayerDetailsAction.EQUALIZER -> R.string.equalizer
                PlayerDetailsAction.CHROMECAST -> R.string.chromecast
                PlayerDetailsAction.PLAYBACK_TUNING -> R.string.playback_tuning
                PlayerDetailsAction.SLEEP_TIMER -> R.string.sleep_timer
                PlayerDetailsAction.TAG_EDITOR -> R.string.tag_editor
                PlayerDetailsAction.EDIT_LYRICS -> R.string.edit_lyrics
                PlayerDetailsAction.DETAILS -> R.string.details
                PlayerDetailsAction.SHARE_SONG -> R.string.share_song
                PlayerDetailsAction.SHARE_FILE -> R.string.share_file
            })
            val visible = action !in hiddenPlayerDetailsActions
            SettingsRow(
                icon = Icons.Rounded.MoreVert,
                title = title,
                trailing = {
                    Switch(
                        checked = visible,
                        onCheckedChange = { AppSettings.setPlayerDetailsActionVisible(action, it) },
                    )
                },
                onClick = { AppSettings.setPlayerDetailsActionVisible(action, !visible) },
            )
        }
    }
}

/** The heat meter's rows in "Your data": the switch (and the meter's one explanation), colour, reset. */
@Composable
private fun HeatSettingsRows(
    onOpenMusic2Emo: () -> Unit,
    onOpenExcludedFolders: () -> Unit,
) {
    val context = LocalContext.current
    val heatMeterOn by AppSettings.heatMeterEnabled.collectAsStateWithLifecycle()
    val heatColor by AppSettings.heatColor.collectAsStateWithLifecycle()
    var confirmHeatReset by remember { mutableStateOf(false) }
    SettingsRow(
        icon = Icons.Rounded.Waves,
        title = stringResource(R.string.heat_meter),
        subtitle = stringResource(R.string.heat_meter_subtitle),
        trailing = {
            Switch(
                checked = heatMeterOn,
                onCheckedChange = AppSettings::setHeatMeterEnabled,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
        onClick = { AppSettings.setHeatMeterEnabled(!heatMeterOn) },
    )
    if (heatMeterOn) {
        RowDivider()
        // Orange / pink / the album-art theme's hue, with the meter itself as the preview.
        Column(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.Palette, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.width(16.dp))
                Text(
                    stringResource(R.string.heat_color),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f),
                )
                com.music.bitchord.ui.components.HeatMeter(level = 5f, width = 56.dp)
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    com.music.bitchord.data.settings.HeatColor.ORANGE to R.string.heat_color_orange,
                    com.music.bitchord.data.settings.HeatColor.PINK to R.string.heat_color_pink,
                    com.music.bitchord.data.settings.HeatColor.ARTWORK to R.string.heat_color_artwork,
                ).forEach { (choice, label) ->
                    androidx.compose.material3.FilterChip(
                        selected = heatColor == choice,
                        onClick = { AppSettings.setHeatColor(choice) },
                        label = { Text(stringResource(label)) },
                    )
                }
            }
        }
        RowDivider()
        val heatInPlayer by AppSettings.heatInPlayer.collectAsStateWithLifecycle()
        val homeHeatDailyMixBoost by AppSettings.homeHeatDailyMixBoost.collectAsStateWithLifecycle()
        SettingsRow(
            icon = Icons.Rounded.Waves,
            title = stringResource(R.string.heat_in_player),
            subtitle = stringResource(R.string.heat_in_player_subtitle),
            trailing = {
                Switch(
                    checked = heatInPlayer,
                    onCheckedChange = AppSettings::setHeatInPlayer,
                    colors = SwitchDefaults.colors(
                        checkedTrackColor = MaterialTheme.colorScheme.primary,
                        checkedBorderColor = MaterialTheme.colorScheme.primary,
                    ),
                )
            },
            onClick = { AppSettings.setHeatInPlayer(!heatInPlayer) },
        )
        RowDivider()
        SettingsRow(
            icon = Icons.Rounded.Shuffle,
            title = stringResource(R.string.home_heat_daily_mix_boost),
            subtitle = stringResource(R.string.home_heat_daily_mix_boost_subtitle),
            trailing = {
                Switch(
                    checked = homeHeatDailyMixBoost,
                    onCheckedChange = AppSettings::setHomeHeatDailyMixBoost,
                    colors = SwitchDefaults.colors(
                        checkedTrackColor = MaterialTheme.colorScheme.primary,
                        checkedBorderColor = MaterialTheme.colorScheme.primary,
                    ),
                )
            },
            onClick = { AppSettings.setHomeHeatDailyMixBoost(!homeHeatDailyMixBoost) },
        )
    }
    RowDivider()
    SettingsRow(
        icon = Icons.Rounded.RestartAlt,
        title = stringResource(R.string.heat_reset),
        subtitle = stringResource(R.string.heat_reset_subtitle),
        onClick = { confirmHeatReset = true },
    )
    if (confirmHeatReset) {
        GlassAlertDialog(
            onDismissRequest = { confirmHeatReset = false },
            title = { Text(stringResource(R.string.heat_reset)) },
            text = { Text(stringResource(R.string.heat_reset_subtitle)) },
            confirmButton = {
                TextButton(onClick = {
                    confirmHeatReset = false
                    com.music.bitchord.data.stats.HeatStore.reset()
                    android.widget.Toast.makeText(context, R.string.heat_reset_done, android.widget.Toast.LENGTH_SHORT).show()
                }) { Text(stringResource(R.string.heat_reset)) }
            },
            dismissButton = {
                TextButton(onClick = { confirmHeatReset = false }) { Text(stringResource(R.string.cancel)) }
            },
        )
    }
    val excludeInstrumentalsMixes by AppSettings.excludeInstrumentalsInHomeMixes.collectAsStateWithLifecycle()
    val excludeInstrumentalsAiShelves by AppSettings.excludeInstrumentalsInHomeAiShelves.collectAsStateWithLifecycle()
    val excludedRecFolders by AppSettings.recommendationExcludedFolders.collectAsStateWithLifecycle()
    RowDivider()
    SettingsRow(
        icon = Icons.Rounded.MusicOff,
        title = stringResource(R.string.exclude_instrumentals_home_mixes),
        subtitle = stringResource(R.string.exclude_instrumentals_home_mixes_subtitle),
        trailing = {
            Switch(
                checked = excludeInstrumentalsMixes,
                onCheckedChange = AppSettings::setExcludeInstrumentalsInHomeMixes,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
        onClick = { AppSettings.setExcludeInstrumentalsInHomeMixes(!excludeInstrumentalsMixes) },
    )
    RowDivider()
    SettingsRow(
        icon = Icons.Rounded.MusicOff,
        title = stringResource(R.string.exclude_instrumentals_home_ai_shelves),
        subtitle = stringResource(R.string.exclude_instrumentals_home_ai_shelves_subtitle),
        trailing = {
            Switch(
                checked = excludeInstrumentalsAiShelves,
                onCheckedChange = AppSettings::setExcludeInstrumentalsInHomeAiShelves,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
        onClick = { AppSettings.setExcludeInstrumentalsInHomeAiShelves(!excludeInstrumentalsAiShelves) },
    )
    RowDivider()
    SettingsRow(
        icon = Icons.Rounded.FolderOff,
        title = stringResource(R.string.recommendation_excluded_folders),
        subtitle = if (excludedRecFolders.isNotEmpty()) {
            stringResource(R.string.recommendation_excluded_folders_count, excludedRecFolders.size)
        } else {
            stringResource(R.string.recommendation_excluded_folders_subtitle)
        },
        onClick = onOpenExcludedFolders,
    )
    RowDivider()
    Music2EmoSettingsRow(onOpen = onOpenMusic2Emo)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ManageFoldersSheetHost(openRequest: Int) {
    val context = LocalContext.current.applicationContext
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState()
    var show by remember { mutableStateOf(false) }
    var discoveredFolders by remember { mutableStateOf<List<LocalFolder>>(emptyList()) }

    LaunchedEffect(openRequest) {
        if (openRequest <= 0) return@LaunchedEffect
        discoveredFolders = LocalMediaRepository.getAllDiscoveredFolders(context)
        show = true
    }

    if (show) {
        BlacklistedFoldersSheet(
            folders = discoveredFolders,
            onToggleBlacklist = { path, isBlacklisted ->
                AppSettings.setFolderBlacklisted(path, isBlacklisted)
                scope.launch {
                    discoveredFolders = LocalMediaRepository.getAllDiscoveredFolders(context)
                }
            },
            sheetState = sheetState,
            onDismiss = { show = false },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RecommendationExcludedFoldersSheetHost(openRequest: Int) {
    val context = LocalContext.current.applicationContext
    val excludedFolders by AppSettings.recommendationExcludedFolders.collectAsStateWithLifecycle()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var show by remember { mutableStateOf(false) }
    var discoveredFolders by remember { mutableStateOf<List<LocalFolder>>(emptyList()) }

    LaunchedEffect(openRequest) {
        if (openRequest <= 0) return@LaunchedEffect
        discoveredFolders = LocalMediaRepository.getAllDiscoveredFolders(context)
        show = true
    }

    if (show) {
        RecommendationExcludedFoldersSheet(
            folders = discoveredFolders,
            excludedFolders = excludedFolders,
            onToggleExcluded = AppSettings::setFolderExcludedFromRecommendations,
            sheetState = sheetState,
            onDismiss = { show = false },
        )
    }
}

@Composable
private fun ExcludeInstrumentalsSettingRow() {
    val excludeInstrumentals by AppSettings.excludeInstrumentalsInAutoplay.collectAsStateWithLifecycle()
    RowDivider()
    SettingsRow(
        icon = Icons.Rounded.MusicOff,
        title = stringResource(R.string.exclude_instrumentals_autoplay),
        subtitle = stringResource(R.string.exclude_instrumentals_autoplay_subtitle),
        trailing = {
            Switch(
                checked = excludeInstrumentals,
                onCheckedChange = AppSettings::setExcludeInstrumentalsInAutoplay,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                    checkedBorderColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
        onClick = { AppSettings.setExcludeInstrumentalsInAutoplay(!excludeInstrumentals) },
    )
}

@Composable
private fun Music2EmoSettingsRow(onOpen: () -> Unit) {
    val context = LocalContext.current.applicationContext
    val offlineMode by AppSettings.offlineMode.collectAsStateWithLifecycle()
    val cacheRevision by LocalHomeAi.cacheRevision.collectAsStateWithLifecycle()
    val downloadProgress by LocalHomeAi.downloadProgress.collectAsStateWithLifecycle()
    val analysisProgress by LocalHomeAi.analysisProgress.collectAsStateWithLifecycle()
    val modelInstalledState by LocalHomeAi.modelInstalled.collectAsStateWithLifecycle()
    val excludedRecFolders by AppSettings.recommendationExcludedFolders.collectAsStateWithLifecycle()
    val downloadSupported = remember(context) { LocalHomeAi.isDownloadSupported(context) }
    var modelInstalled by remember { mutableStateOf(modelInstalledState) }
    var summary by remember { mutableStateOf(LocalHomeAi.LibraryAnalysisSummary(0, 0, 0)) }

    LaunchedEffect(context, cacheRevision, modelInstalledState, analysisProgress, excludedRecFolders) {
        val (installed, currentSummary) = withContext(Dispatchers.IO) {
            val ready = LocalHomeAi.isModelInstalled(context)
            ready to if (ready) LocalHomeAi.analysisSummary(context) else LocalHomeAi.LibraryAnalysisSummary(0, 0, 0)
        }
        modelInstalled = installed
        summary = currentSummary
    }

    val subtitle = when {
        downloadProgress != null -> {
            val dp = downloadProgress!!
            stringResource(
                R.string.home_ai_download_progress,
                dp.bytes / (1024f * 1024f),
                dp.totalBytes.coerceAtLeast(1L) / (1024f * 1024f),
            )
        }
        modelInstalled && analysisProgress != null && !analysisProgress!!.finished && !analysisProgress!!.lowMemory && analysisProgress!!.total > 0 -> {
            val ap = analysisProgress!!
            stringResource(R.string.home_ai_analysis_progress, ap.completed, ap.total)
        }
        modelInstalled && summary.total > 0 && summary.failed > 0 -> {
            stringResource(R.string.home_ai_settings_summary_failed, summary.analyzed, summary.total, summary.failed)
        }
        modelInstalled && summary.total > 0 -> {
            stringResource(R.string.home_ai_settings_summary, summary.analyzed, summary.total)
        }
        modelInstalled -> stringResource(R.string.home_ai_settings_installed)
        !downloadSupported -> stringResource(R.string.home_ai_settings_nointernet)
        offlineMode -> stringResource(R.string.home_ai_settings_offline_mode)
        else -> stringResource(R.string.home_ai_settings_not_installed)
    }

    SettingsRow(
        icon = Icons.Rounded.AutoAwesome,
        title = stringResource(R.string.home_ai_settings_title),
        subtitle = subtitle,
        enabled = modelInstalled || (downloadSupported && !offlineMode),
        onClick = onOpen,
    )
}

@Composable
private fun Music2EmoDialogsHost(openRequest: Int) {
    val context = LocalContext.current.applicationContext
    val scope = rememberCoroutineScope()
    val offlineMode by AppSettings.offlineMode.collectAsStateWithLifecycle()
    val cacheRevision by LocalHomeAi.cacheRevision.collectAsStateWithLifecycle()
    val downloadProgress by LocalHomeAi.downloadProgress.collectAsStateWithLifecycle()
    val analysisProgress by LocalHomeAi.analysisProgress.collectAsStateWithLifecycle()
    val excludedRecFolders by AppSettings.recommendationExcludedFolders.collectAsStateWithLifecycle()
    val downloadSupported = remember(context) { LocalHomeAi.isDownloadSupported(context) }

    var showManageDialog by remember { mutableStateOf(false) }
    var showDownloadConfirm by remember { mutableStateOf(false) }
    var showClearCacheConfirm by remember { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }
    var downloadError by remember { mutableStateOf<String?>(null) }
    var summary by remember { mutableStateOf(LocalHomeAi.LibraryAnalysisSummary(0, 0, 0)) }

    LaunchedEffect(openRequest) {
        if (openRequest <= 0) return@LaunchedEffect
        val installed = withContext(Dispatchers.IO) { LocalHomeAi.isModelInstalled(context) }
        if (installed) {
            summary = withContext(Dispatchers.IO) { LocalHomeAi.analysisSummary(context) }
            showManageDialog = true
        } else if (downloadSupported && !offlineMode) {
            showDownloadConfirm = true
        } else {
            val msgRes = if (!downloadSupported) R.string.home_ai_settings_nointernet else R.string.home_ai_settings_offline_mode
            Toast.makeText(context, msgRes, Toast.LENGTH_SHORT).show()
        }
    }

    LaunchedEffect(showManageDialog, cacheRevision, analysisProgress, excludedRecFolders) {
        if (showManageDialog) {
            summary = withContext(Dispatchers.IO) { LocalHomeAi.analysisSummary(context) }
        }
    }

    if (showManageDialog) {
        GlassAlertDialog(
            onDismissRequest = { showManageDialog = false },
            title = { Text(stringResource(R.string.home_ai_settings_title)) },
            text = {
                Column {
                    if (summary.total > 0) {
                        val summaryText = if (summary.failed > 0) {
                            stringResource(R.string.home_ai_manage_summary_failed, summary.analyzed, summary.total, summary.failed)
                        } else {
                            stringResource(R.string.home_ai_manage_summary, summary.analyzed, summary.total)
                        }
                        Text(
                            text = summaryText,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(bottom = 12.dp),
                        )
                    }
                    Music2EmoManageAction(
                        title = stringResource(R.string.home_ai_retry_failed),
                        subtitle = stringResource(R.string.home_ai_retry_failed_subtitle),
                        onClick = {
                            showManageDialog = false
                            LocalHomeAi.retryFailedAnalysis(context)
                            Toast.makeText(context, R.string.home_ai_retry_failed_toast, Toast.LENGTH_SHORT).show()
                        },
                    )
                    RowDivider()
                    Music2EmoManageAction(
                        title = stringResource(R.string.home_ai_clear_cache_action),
                        subtitle = stringResource(R.string.home_ai_clear_cache_subtitle),
                        onClick = {
                            showManageDialog = false
                            showClearCacheConfirm = true
                        },
                    )
                    RowDivider()
                    Music2EmoManageAction(
                        title = stringResource(R.string.home_ai_delete_model_action),
                        subtitle = stringResource(R.string.home_ai_delete_model_subtitle),
                        titleColor = MaterialTheme.colorScheme.error,
                        onClick = {
                            showManageDialog = false
                            showDeleteConfirm = true
                        },
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showManageDialog = false }) {
                    Text(stringResource(R.string.close))
                }
            },
        )
    }

    if (showClearCacheConfirm) {
        GlassAlertDialog(
            onDismissRequest = { showClearCacheConfirm = false },
            title = { Text(stringResource(R.string.home_ai_clear_cache_confirm_title)) },
            text = { Text(stringResource(R.string.home_ai_clear_cache_confirm_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showClearCacheConfirm = false
                        scope.launch {
                            LocalHomeAi.clearAnalysisDataAndRestart(context)
                            Toast.makeText(context, R.string.home_ai_clear_cache_done_toast, Toast.LENGTH_SHORT).show()
                        }
                    },
                ) {
                    Text(stringResource(R.string.home_ai_clear_cache_confirm_button))
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearCacheConfirm = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }

    if (showDownloadConfirm) {
        Music2EmoDownloadDialog(
            dismissLabelRes = R.string.cancel,
            onConfirm = {
                showDownloadConfirm = false
                LocalHomeAi.setModelDecision(context, true)
                scope.launch {
                    try {
                        LocalHomeAi.downloadModels(context)
                    } catch (e: Exception) {
                        downloadError = e.localizedMessage ?: "Download failed"
                    }
                }
            },
            onDismiss = { showDownloadConfirm = false },
        )
    }

    if (showDeleteConfirm) {
        GlassAlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text(stringResource(R.string.home_ai_delete_model_title)) },
            text = { Text(stringResource(R.string.home_ai_delete_model_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirm = false
                        scope.launch {
                            LocalHomeAi.deleteModels(context)
                        }
                    },
                ) {
                    Text(stringResource(R.string.home_ai_delete_model_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }

    downloadProgress?.let { dp ->
        Music2EmoDownloadProgressDialog(progress = dp)
    }

    downloadError?.let { err ->
        Music2EmoDownloadErrorDialog(
            error = err,
            onDismiss = { downloadError = null },
        )
    }
}

@Composable
private fun Music2EmoManageAction(
    title: String,
    subtitle: String,
    titleColor: Color = MaterialTheme.colorScheme.onSurface,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp, horizontal = 4.dp),
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = titleColor,
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun LyricsAiModelSettingsRow(onOpen: () -> Unit) {
    val context = LocalContext.current.applicationContext
    val offlineMode by AppSettings.offlineMode.collectAsStateWithLifecycle()
    val modelInstalledState by OnDeviceLyricsAlignerModel.modelInstalled.collectAsStateWithLifecycle()
    val downloadProgress by OnDeviceLyricsAlignerModel.downloadProgress.collectAsStateWithLifecycle()
    val downloadSupported = remember(context) { OnDeviceLyricsAlignerModel.isDownloadSupported(context) }
    var modelInstalled by remember { mutableStateOf(modelInstalledState) }

    LaunchedEffect(context, modelInstalledState) {
        modelInstalled = withContext(Dispatchers.IO) {
            OnDeviceLyricsAlignerModel.isModelInstalled(context)
        }
    }

    val subtitle = when {
        downloadProgress != null -> {
            val dp = downloadProgress!!
            stringResource(
                R.string.lyrics_ai_download_progress,
                dp.bytes / (1024f * 1024f),
                dp.totalBytes.coerceAtLeast(1L) / (1024f * 1024f),
            )
        }
        modelInstalled -> stringResource(R.string.lyrics_ai_settings_installed)
        !downloadSupported -> stringResource(R.string.lyrics_ai_settings_nointernet)
        offlineMode -> stringResource(R.string.lyrics_ai_settings_offline_mode)
        else -> stringResource(R.string.lyrics_ai_settings_not_installed)
    }

    SettingsRow(
        icon = Icons.Rounded.AutoAwesome,
        title = stringResource(R.string.lyrics_ai_settings_title),
        subtitle = subtitle,
        enabled = modelInstalled || (downloadSupported && !offlineMode),
        onClick = onOpen,
    )
}

@Composable
private fun LyricsAiModelDialogsHost(openRequest: Int) {
    val context = LocalContext.current.applicationContext
    val scope = rememberCoroutineScope()
    val offlineMode by AppSettings.offlineMode.collectAsStateWithLifecycle()
    val downloadProgress by OnDeviceLyricsAlignerModel.downloadProgress.collectAsStateWithLifecycle()
    val downloadSupported = remember(context) { OnDeviceLyricsAlignerModel.isDownloadSupported(context) }

    var showManageDialog by remember { mutableStateOf(false) }
    var showDownloadConfirm by remember { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }
    var downloadError by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(openRequest) {
        if (openRequest <= 0) return@LaunchedEffect
        val installed = withContext(Dispatchers.IO) { OnDeviceLyricsAlignerModel.isModelInstalled(context) }
        if (installed) {
            showManageDialog = true
        } else if (downloadSupported && !offlineMode) {
            showDownloadConfirm = true
        } else {
            val msgRes = if (!downloadSupported) R.string.lyrics_ai_settings_nointernet else R.string.lyrics_ai_settings_offline_mode
            Toast.makeText(context, msgRes, Toast.LENGTH_SHORT).show()
        }
    }

    if (showManageDialog) {
        GlassAlertDialog(
            onDismissRequest = { showManageDialog = false },
            title = { Text(stringResource(R.string.lyrics_ai_manage_title)) },
            text = {
                Column {
                    Text(
                        text = stringResource(R.string.lyrics_ai_manage_message),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 12.dp),
                    )
                    Music2EmoManageAction(
                        title = stringResource(R.string.lyrics_ai_delete_confirm),
                        subtitle = stringResource(R.string.lyrics_ai_delete_message),
                        titleColor = MaterialTheme.colorScheme.error,
                        onClick = {
                            showManageDialog = false
                            showDeleteConfirm = true
                        },
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showManageDialog = false }) {
                    Text(stringResource(R.string.close))
                }
            },
        )
    }

    if (showDownloadConfirm) {
        GlassAlertDialog(
            onDismissRequest = { showDownloadConfirm = false },
            title = { Text(stringResource(R.string.lyrics_ai_download_confirm_title)) },
            text = { Text(stringResource(R.string.lyrics_ai_download_confirm_message)) },
            confirmButton = {
                Button(
                    onClick = {
                        showDownloadConfirm = false
                        scope.launch {
                            val result = OnDeviceLyricsAlignerModel.downloadModel(context)
                            result.onFailure { err ->
                                downloadError = err.localizedMessage ?: "Download failed"
                            }
                        }
                    },
                ) {
                    Text(stringResource(R.string.lyrics_ai_download_confirm_button))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDownloadConfirm = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }

    if (showDeleteConfirm) {
        GlassAlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text(stringResource(R.string.lyrics_ai_delete_title)) },
            text = { Text(stringResource(R.string.lyrics_ai_delete_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirm = false
                        scope.launch(Dispatchers.IO) {
                            OnDeviceLyricsAlignerModel.deleteModel(context)
                        }
                    },
                ) {
                    Text(stringResource(R.string.lyrics_ai_delete_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }

    downloadProgress?.let { dp ->
        val totalMb = dp.totalBytes.coerceAtLeast(1L) / (1024f * 1024f)
        val doneMb = dp.bytes / (1024f * 1024f)
        val fraction = (dp.bytes.toFloat() / dp.totalBytes.coerceAtLeast(1L).toFloat()).coerceIn(0f, 1f)
        GlassAlertDialog(
            onDismissRequest = {},
            title = { Text(stringResource(R.string.lyrics_ai_download_confirm_title)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(stringResource(R.string.lyrics_ai_download_progress, doneMb, totalMb))
                    LinearProgressIndicator(
                        progress = { fraction },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            },
            confirmButton = {},
        )
    }

    downloadError?.let { err ->
        GlassAlertDialog(
            onDismissRequest = { downloadError = null },
            title = { Text(stringResource(R.string.lyrics_ai_download_failed)) },
            text = { Text(err) },
            confirmButton = {
                TextButton(onClick = { downloadError = null }) {
                    Text(stringResource(android.R.string.ok))
                }
            },
        )
    }
}
