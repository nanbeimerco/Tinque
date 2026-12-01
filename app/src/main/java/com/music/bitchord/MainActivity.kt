package com.music.bitchord

import com.music.bitchord.ui.components.GlassAlertDialog
import com.music.bitchord.ui.components.GlassModalBottomSheet
import com.music.bitchord.ui.components.LocalGlassSheets
import com.music.bitchord.ui.components.GlassSheetHost
import com.music.bitchord.ui.components.GlassSheetController
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.Spring
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.material.icons.rounded.Deselect
import androidx.compose.material.icons.rounded.SelectAll
import com.music.bitchord.ui.components.SelectionActionToolbar
import com.music.bitchord.ui.components.LocalSongSelection
import com.music.bitchord.ui.components.SongSelection
import android.Manifest
import android.content.Intent
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import android.net.Uri
import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.session.MediaController
import androidx.core.content.ContextCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.LocalOverscrollFactory
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Sort
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import kotlinx.coroutines.Job
import kotlinx.coroutines.CancellationException
import androidx.compose.material.icons.automirrored.rounded.QueueMusic
import androidx.compose.material.icons.rounded.Album
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Person
import com.music.bitchord.feature.localmusic.ui.components.LocalPermissionCard
import androidx.compose.material.icons.rounded.LibraryMusic
import com.music.bitchord.feature.library.ui.LibraryScreen
import com.music.bitchord.feature.library.ui.components.LibraryFilter
import com.music.bitchord.ui.screens.LOCAL_TAB_SONGS
import com.music.bitchord.ui.screens.LOCAL_TAB_ALBUMS
import com.music.bitchord.ui.screens.LOCAL_TAB_ALBUM_ARTISTS
import com.music.bitchord.ui.screens.LOCAL_TAB_ARTISTS
import com.music.bitchord.ui.screens.LOCAL_TAB_FOLDERS
import com.music.bitchord.ui.screens.LOCAL_TAB_PLAYLISTS
import com.music.bitchord.feature.localsearch.ui.LocalSearchScreen
import com.music.bitchord.feature.localmusic.ui.FolderBrowserScreen
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.SheetValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.layout.layout
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.music.bitchord.feature.localmusic.ui.components.AllFilesPermissionDialog
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.draw.drawBehind
import kotlin.math.roundToInt
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.window.DialogWindowProvider
import androidx.compose.material3.SheetState
import androidx.compose.material3.ModalBottomSheetProperties
import com.music.bitchord.ui.player.PlayerDock
import com.music.bitchord.ui.player.LocalPlayerDock
import com.music.bitchord.ui.player.PlayerSheetMotion
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.music.bitchord.data.LocalMediaRepository
import com.music.bitchord.data.NerdStats
import com.music.bitchord.data.TrackLog
import com.music.bitchord.data.model.BrowseType
import com.music.bitchord.data.model.HomeShelf
import com.music.bitchord.data.model.LikeStatus
import com.music.bitchord.data.model.SearchFilter
import com.music.bitchord.data.model.SearchResult
import com.music.bitchord.data.model.ShelfItem
import com.music.bitchord.data.model.Song
import com.music.bitchord.data.model.UiState
import com.music.bitchord.data.model.durationMillis
import com.music.bitchord.data.scrobbling.LastFM
import com.music.bitchord.data.settings.AppSettings
import com.music.bitchord.data.settings.MainNavigationTab
import com.music.bitchord.data.settings.MainNavigationTabs
import com.music.bitchord.data.settings.PlayerQuickAction
import com.music.bitchord.data.settings.ThemeMode
import com.music.bitchord.ui.screens.SettingsScreen
import com.music.bitchord.playback.LinkRequest
import com.music.bitchord.playback.MusicLink
import com.music.bitchord.playback.OriginalVersion
import com.music.bitchord.playback.PlayerDeepLink
import com.music.bitchord.playback.QueueBuilder
import com.music.bitchord.playback.QueueShuffle
import com.music.bitchord.playback.autoplaySectionStart
import com.music.bitchord.playback.beginRadioQueue
import com.music.bitchord.playback.commitRadioQueue
import com.music.bitchord.playback.fromAutoplay
import com.music.bitchord.playback.hasYouTubeOriginal
import com.music.bitchord.playback.loadAutoplayTracks
import com.music.bitchord.playback.playSongs
import com.music.bitchord.playback.toMediaItem
import com.music.bitchord.playback.toSong
import com.music.bitchord.playback.toDirectYouTubeMediaItem
import com.music.bitchord.playback.previewExternalAudio
import com.music.bitchord.playback.toggleAutoplay
import com.music.bitchord.playback.upgradeQuality
import com.music.bitchord.download.DownloadSession
import com.music.bitchord.download.DownloadStore
import com.music.bitchord.data.stats.heatKey
import com.music.bitchord.download.DownloadTarget
import com.music.bitchord.download.Downloads
import com.music.bitchord.ui.components.BrowseActionsSheet
import com.music.bitchord.ui.components.BrowseTarget
import com.music.bitchord.ui.components.ArtworkBackdrop
import com.music.bitchord.ui.components.DownloadManagerSheet
import com.music.bitchord.ui.components.PlaylistPickerSheet
import com.music.bitchord.playback.rememberMediaController
import com.music.bitchord.playback.rememberPlayerState
import com.music.bitchord.playback.PlayerState
import com.music.bitchord.ui.MainViewModel
import com.music.bitchord.ui.components.BottomFadeScrim
import com.music.bitchord.ui.components.FloatingBarsTapGuard
import com.music.bitchord.ui.components.BottomTab
import com.music.bitchord.ui.components.FLOATING_BAR_MAX_WIDTH
import com.music.bitchord.ui.components.FloatingBottomBar
import com.music.bitchord.ui.components.GlassNavBar
import com.music.bitchord.ui.components.floatingtabbar.FloatingTabBarInlineBehavior
import com.music.bitchord.ui.components.floatingtabbar.rememberFloatingTabBarScrollConnection
import com.music.bitchord.ui.components.FrostedTopBar
import com.music.bitchord.ui.components.TopBarGlassButton
import com.music.bitchord.ui.components.LastfmLoginAlert
import com.music.bitchord.ui.components.LocalAppBackdrop
import com.music.bitchord.ui.components.GlassMenuController
import com.music.bitchord.ui.components.GlassMenuHost
import com.music.bitchord.ui.components.LocalGlassMenu
import com.music.bitchord.feature.localsongactions.ui.components.LocalEditLyricsAction
import com.music.bitchord.ui.components.LocalLiquidGlassEnabled
import com.music.bitchord.ui.components.backdrop.backdrops.LayerBackdrop
import com.music.bitchord.ui.components.backdrop.backdrops.layerBackdrop
import com.music.bitchord.ui.components.backdrop.backdrops.rememberLayerBackdrop
import com.music.bitchord.ui.components.isGlassSupported
import com.music.bitchord.data.sources.SourceConfig
import com.music.bitchord.data.sources.SourceRegistry
import com.music.bitchord.ui.components.ListenBrainzTokenAlert
import com.music.bitchord.ui.components.MiniPlayer
import com.music.bitchord.ui.components.optimizedHazeEffect
import com.music.bitchord.ui.components.TopFadeBlur
import com.music.bitchord.ui.components.topBarContentPadding
import com.music.bitchord.ui.components.AppLanguageDialog
import com.music.bitchord.ui.components.LyricsSourcesDialog
import com.music.bitchord.ui.icons.BitChordIcons
import androidx.compose.ui.zIndex
import androidx.media3.common.Player
import com.music.bitchord.data.YtMusicRepository
import com.music.bitchord.data.innertube.InnertubeParser
import com.music.bitchord.playback.SingleSongPlaybackManager
import com.music.bitchord.ui.player.NowPlayingScreen
import com.music.bitchord.ui.player.dockedPlayerAvailable
import com.music.bitchord.ui.player.dockedPlayerWidth
import com.music.bitchord.data.settings.SongSort
import com.music.bitchord.feature.lyricseditor.ui.LyricsEditorScreen
import com.music.bitchord.feature.localsongactions.ui.LocalSongActionsHelper
import com.music.bitchord.feature.localsongactions.ui.components.LocalAddToPlaylistSheet
import com.music.bitchord.feature.localsongactions.ui.components.LocalArtistPickerSheet
import com.music.bitchord.feature.localsongactions.ui.components.LocalSongActionsSheet
import com.music.bitchord.feature.localsongactions.ui.components.PlayerActionsMenu
import com.music.bitchord.feature.localsongactions.ui.components.LocalSongDetailsSheet
import com.music.bitchord.feature.localsongactions.ui.components.AudioCutterSheet
import com.music.bitchord.feature.songshare.SongShareSheet
import com.music.bitchord.feature.tageditor.ui.TagEditorScreen
import com.music.bitchord.ui.screens.equalizer.EqualizerSheet
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.music.bitchord.feature.localmusic.ui.components.DrillDownSongList
import com.music.bitchord.widget.QuickPlayTileState
import com.music.bitchord.ui.screens.LocalMusicScreen
import com.music.bitchord.ui.replay.ReplayScreen
import com.music.bitchord.ui.replay.cards
import com.music.bitchord.ui.replay.ReplayShareSheet
import com.music.bitchord.ui.replay.ReplayStories
import com.music.bitchord.ui.replay.ReplayStoryPage
import com.music.bitchord.ui.replay.rememberReplayState
import com.music.bitchord.ui.theme.BitChordTheme
import com.music.bitchord.ui.theme.ArtworkPalette
import com.music.bitchord.ui.theme.rememberArtworkPalette
import com.music.bitchord.ui.theme.SystemBarIcons
import com.music.bitchord.ui.utils.rememberIosOverscrollFactory
import com.music.bitchord.ui.performance.resolvePerformanceRefreshRate
import com.music.bitchord.data.model.PLAYER_ART_PX
import com.music.bitchord.data.model.ROW_ART_PX
import com.music.bitchord.data.model.artworkAt
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.materials.ExperimentalHazeMaterialsApi
import dev.chrisbanes.haze.materials.HazeMaterials
import kotlinx.coroutines.launch
import kotlinx.coroutines.async
import java.util.Locale

/** A full first screen of a native YouTube Music radio before AutoPlay tops it up. */
private const val INITIAL_RADIO_TRACKS = 24

/** M3's own scrim strength, which the player's dim stands in for. */
private const val PLAYER_SCRIM_ALPHA = 0.32f

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        QuickPlayTileState.attach(this)
        enableEdgeToEdge()
        // Before the composition, so a cold launch from a widget's artwork has
        // the request already standing by the time BitChordApp first reads it.
        PlayerDeepLink.consume(intent)
        // Likewise for a link tapped or shared from another app — see [MusicLink].
        MusicLink.retainPersistableAudioPermission(this, intent)
        MusicLink.consume(intent)
        setContent {
            val theme by AppSettings.themeMode.collectAsStateWithLifecycle()
            val matchButtonAccentToArtwork by AppSettings.matchButtonAccentToArtwork.collectAsStateWithLifecycle()
            val controller = rememberMediaController()
            val player = rememberPlayerState(controller)
            val currentArtwork = if (theme == ThemeMode.ARTWORK || matchButtonAccentToArtwork) {
                player.song?.artworkAt(PLAYER_ART_PX)
            } else {
                null
            }
            val highPerformance by AppSettings.highPerformanceMode.collectAsStateWithLifecycle()
            val liquidGlassEnabled by AppSettings.liquidGlass.collectAsStateWithLifecycle()
            val keepScreenOn by AppSettings.keepScreenOn.collectAsStateWithLifecycle()
            val showStatusBar by AppSettings.showStatusBar.collectAsStateWithLifecycle()
            val showNavigationBar by AppSettings.showNavigationBar.collectAsStateWithLifecycle()
            val quietMode by AppSettings.quietMode.collectAsStateWithLifecycle()
            val screenOrientation by AppSettings.screenOrientationMode.collectAsStateWithLifecycle()
            val iosOverscrollFactory = rememberIosOverscrollFactory()
            val performanceRefreshRate by AppSettings.performanceRefreshRate.collectAsStateWithLifecycle()
            val composeView = LocalView.current
            LaunchedEffect(highPerformance, performanceRefreshRate, composeView) {
                applyPerformanceMode(highPerformance, performanceRefreshRate, composeView)
            }
            SideEffect { composeView.keepScreenOn = keepScreenOn }
            DisposableEffect(composeView) {
                onDispose { composeView.keepScreenOn = false }
            }
            LaunchedEffect(showStatusBar, showNavigationBar, quietMode) {
                applySystemBarPreferences()
            }
            LaunchedEffect(screenOrientation) {
                requestedOrientation = when (screenOrientation) {
                    com.music.bitchord.data.settings.ScreenOrientationMode.SYSTEM -> ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
                    com.music.bitchord.data.settings.ScreenOrientationMode.PORTRAIT -> ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                    com.music.bitchord.data.settings.ScreenOrientationMode.LANDSCAPE -> ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
                }
            }
            val darkTheme = when (theme) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK, ThemeMode.AMOLED -> true
                ThemeMode.ARTWORK -> isSystemInDarkTheme()
            }
            BitChordTheme(
                darkTheme = darkTheme,
                amoledBlack = theme == ThemeMode.AMOLED,
                artworkUrl = currentArtwork,
                matchArtwork = theme == ThemeMode.ARTWORK,
                matchButtonAccentToArtwork = matchButtonAccentToArtwork,
            ) {
                // The glass surfaces sample this layer, and a layer records only
                // what is drawn into it — which, for BitChord, is a page that
                // paints no background of its own. Everywhere a page is not
                // showing artwork the recording is transparent, so the glass had
                // nothing to blur there and you saw straight through it to the
                // sharp page underneath: album art came through the bar blurred
                // and text came through it untouched. The window's background is
                // the floor the pages have always been drawn against, so it is
                // laid down here too and the recording is opaque like the screen.
                val windowBackground = MaterialTheme.colorScheme.background
                val paintBackdrop: ContentDrawScope.() -> Unit = remember(windowBackground) {
                    {
                        drawRect(windowBackground)
                        drawContent()
                    }
                }
                val appBackdrop = rememberLayerBackdrop(onDraw = paintBackdrop)
                val glassMenuController = remember { GlassMenuController() }
                val glassSheetController = remember { GlassSheetController() }
                // Coloured glass: the playing song's artwork colour, read only
                // while the setting is on.
                val tintedGlass by AppSettings.tintedGlass.collectAsStateWithLifecycle()
                val glassArtColor: () -> androidx.compose.ui.graphics.Color = if (tintedGlass && liquidGlassEnabled && player.song != null) {
                    val read = rememberArtworkPalette(player.song?.artworkAt(PLAYER_ART_PX), dark = darkTheme).glass
                    // Held while the next sleeve is being read, so the glass
                    // fades from one song's colour to the next rather than
                    // dropping to grey in between.
                    var held by remember { mutableStateOf(androidx.compose.ui.graphics.Color.Unspecified) }
                    if (read != androidx.compose.ui.graphics.Color.Unspecified && read != held) {
                        SideEffect { held = read }
                    }
                    // Handed down as a reader: the fade is read where the glass
                    // is drawn, so it redraws the glass and recomposes nothing.
                    val faded = androidx.compose.animation.animateColorAsState(
                        targetValue = held,
                        animationSpec = if (held == androidx.compose.ui.graphics.Color.Unspecified) {
                            androidx.compose.animation.core.snap()
                        } else {
                            androidx.compose.animation.core.tween(600)
                        },
                        label = "glassArtColor",
                    )
                    remember(faded) {
                        {
                            if (held == androidx.compose.ui.graphics.Color.Unspecified) {
                                androidx.compose.ui.graphics.Color.Unspecified
                            } else {
                                faded.value
                            }
                        }
                    }
                } else {
                    NoGlassArtColor
                }
                CompositionLocalProvider(
                    com.music.bitchord.ui.components.LocalGlassArtColor provides glassArtColor,
                    LocalOverscrollFactory provides iosOverscrollFactory,
                    LocalLiquidGlassEnabled provides liquidGlassEnabled,
                    LocalAppBackdrop provides appBackdrop,
                    LocalGlassMenu provides glassMenuController,
                    LocalGlassSheets provides glassSheetController,
                ) {
                // The window's width, measured rather than asked for.
                //
                // `Configuration.screenWidthDp` is the wrong question here: in a
                // freeform or desktop window it can report the display rather
                // than the window it is actually in, and it lands a beat late
                // when that window is dragged. The layout downstream splits in
                // two on the strength of this number and sizes both halves from
                // it, so a stale one is a player pane sized for a window that no
                // longer exists and a page squeezed to a sliver to pay for it.
                // A measured constraint cannot be stale — it is the very width
                // the split is about to be laid out in.
                BoxWithConstraints(Modifier.fillMaxSize()) {
                    BitChordApp(
                        darkTheme = darkTheme,
                        windowWidth = maxWidth,
                        windowHeight = maxHeight,
                        appBackdrop = appBackdrop,
                        controller = controller,
                        player = player,
                    )
                }
                }
            }
        }
    }

    override fun onDestroy() {
        QuickPlayTileState.detach(this)
        super.onDestroy()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) applySystemBarPreferences()
    }

    private fun applySystemBarPreferences() {
        applySystemBarPreferences(window)
    }

    /**
     * Requests a window refresh rate without forcing a display mode or
     * resolution. Android may still lower it for temperature, battery state or
     * hardware limits, which is why Settings describes this as a preference.
     */
    private fun applyPerformanceMode(enabled: Boolean, refreshRate: Int, composeView: View) {
        val supportedRefreshRate = composeView.display.resolvePerformanceRefreshRate(refreshRate)
        window.attributes = window.attributes.apply {
            preferredRefreshRate = if (enabled) supportedRefreshRate.toFloat() else 0f
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            window.setFrameRatePowerSavingsBalanced(!enabled)
            composeView.requestedFrameRate = if (enabled) {
                supportedRefreshRate.toFloat()
            } else {
                View.REQUESTED_FRAME_RATE_CATEGORY_DEFAULT
            }
        }
    }

    /**
     * The other half of the relay. This activity is `singleTask`, so once it is
     * running a second tap on the widget does not rebuild anything — it arrives
     * here, and [onCreate] never runs again.
     */
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        // Replaces what getIntent() returns, so the extra this consumes is the
        // one that just arrived and not the one the task was started with.
        setIntent(intent)
        PlayerDeepLink.consume(intent)
        MusicLink.retainPersistableAudioPermission(this, intent)
        MusicLink.consume(intent)
    }

    override fun dispatchKeyEvent(event: android.view.KeyEvent): Boolean {
        if (event.keyCode == android.view.KeyEvent.KEYCODE_VOLUME_UP) {
            if (event.action == android.view.KeyEvent.ACTION_DOWN) {
                val pending = com.music.bitchord.playback.SpeakerWarningBus.pendingRequest.value
                if (pending?.trigger == com.music.bitchord.playback.SpeakerWarningTrigger.VOLUME_RAISE_FROM_ZERO) {
                    return true
                }
                if (event.repeatCount == 0 &&
                    com.music.bitchord.playback.SpeakerWarningBus.interceptVolumeRaise(
                        targetVolume = 1,
                        viaHardwareKey = true,
                    )
                ) {
                    return true
                }
            } else if (event.action == android.view.KeyEvent.ACTION_UP) {
                val pending = com.music.bitchord.playback.SpeakerWarningBus.pendingRequest.value
                if (pending?.trigger == com.music.bitchord.playback.SpeakerWarningTrigger.VOLUME_RAISE_FROM_ZERO &&
                    pending.volumeRaiseViaHardwareKey
                ) {
                    return true
                }
            }
        }
        return super.dispatchKeyEvent(event)
    }
}

internal fun applySystemBarPreferences(targetWindow: android.view.Window) {
    // Nothing painted behind the navigation bar, in this window or in the
    // player sheet's: the app draws under it itself. A dialog window does not
    // get this from enableEdgeToEdge, and some systems (HyperOS on tablets)
    // otherwise lay a light band across the foot of the player.
    @Suppress("DEPRECATION")
    targetWindow.navigationBarColor = android.graphics.Color.TRANSPARENT
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        targetWindow.isNavigationBarContrastEnforced = false
    }
    val bars = WindowInsetsControllerCompat(targetWindow, targetWindow.decorView)
    bars.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    // Quiet mode folds the status bar away in addition to whatever the
    // user asked of it on its own: hiding it is the point of the mode,
    // and the bar stays transiently revealable by swipe either way.
    if (AppSettings.showStatusBar.value && !AppSettings.quietMode.value) {
        bars.show(WindowInsetsCompat.Type.statusBars())
    } else {
        bars.hide(WindowInsetsCompat.Type.statusBars())
    }
    if (AppSettings.showNavigationBar.value) bars.show(WindowInsetsCompat.Type.navigationBars())
    else bars.hide(WindowInsetsCompat.Type.navigationBars())
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BitChordApp(
    darkTheme: Boolean,
    /** The width of the window this is laid out in — see the call site. */
    windowWidth: Dp,
    /** Its height, measured the same way — see [playerLayoutFor]. */
    windowHeight: Dp,
    appBackdrop: LayerBackdrop,
    controller: MediaController?,
    player: PlayerState,
    viewModel: MainViewModel = viewModel(),
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val hazeState = remember { HazeState() }
    val playerHazeState = remember { HazeState() }
    // Recording the backdrop layer costs a draw pass, so it only runs when the
    // nav bar's glass surface actually has something to sample.
    val glassActive = LocalLiquidGlassEnabled.current && isGlassSupported()
    // "Reduce dynamic blur" keeps the glass bar's *shape* — the folding
    // now-playing-and-tabs component is a layout, not an effect, and dropping
    // back to the two stacked bars would be answering a question about material
    // with a different screen. What it drops is the sampling: the surfaces fill
    // solid (see [Modifier.liquidGlass]) and the whole-page layer recording
    // below goes with them, which is the part that costs a draw pass.
    val reduceDynamicBlur by AppSettings.reduceDynamicBlur.collectAsStateWithLifecycle()
    val classicNavBar by AppSettings.classicNavBar.collectAsStateWithLifecycle()
    val lockBottomBarExpanded by AppSettings.lockBottomBarExpanded.collectAsStateWithLifecycle()
    val useCollapsibleNavBar = !classicNavBar
    val glassSamplesBackdrop = glassActive && !reduceDynamicBlur
    var selectedTab by rememberSaveable { mutableIntStateOf(AppSettings.startupTab.value.index) }
    // The order the user walked the tabs in, for top-level back: a back gesture
    // from the top of Library or Folders answers "where was I, before this"
    // rather than teleporting to the Songs tab — an edge swipe reads as a back,
    // and a tab the user never visited is not a place a back gesture should
    // land. Saveable so a log of the walk survives recreation too.
    val tabHistory = rememberSaveable(
        saver = listSaver<MutableList<Int>, Int>(
            save = { ArrayList(it) },
            restore = { it.toMutableList() },
        ),
    ) { mutableStateListOf<Int>() }
    LaunchedEffect(selectedTab) {
        if (tabHistory.lastOrNull() != selectedTab) {
            tabHistory.add(selectedTab)
            while (tabHistory.size > 32) tabHistory.removeAt(0)
        }
    }
    val localMusicFolderUri by AppSettings.localMusicFolderUri.collectAsStateWithLifecycle()
    val hideCollectionTopBar by AppSettings.hideCollectionTopBar.collectAsStateWithLifecycle()
    val hideFloatingCollectionControls by AppSettings.hideFloatingCollectionControls.collectAsStateWithLifecycle()
    val collectionBackHandlers = remember { mutableStateMapOf<String, () -> Unit>() }
    var localCollectionArtwork by remember { mutableStateOf<Pair<Int, ArtworkPalette>?>(null) }
    val currentSelectedTabForPalette by rememberUpdatedState(selectedTab)
    val onLocalArtworkPaletteChanged: (ArtworkPalette?) -> Unit = remember {
        { palette -> localCollectionArtwork = palette?.let { currentSelectedTabForPalette to it } }
    }
    val visibleMainNavigationTabs by AppSettings.visibleMainNavigationTabs.collectAsStateWithLifecycle()
    val visibleLocalLibraryTabs by AppSettings.visibleLocalLibraryTabs.collectAsStateWithLifecycle()
    val mainNavigationTabOrder by AppSettings.mainNavigationTabOrder.collectAsStateWithLifecycle()
    val effectiveVisibleMainTabs = remember(visibleMainNavigationTabs, visibleLocalLibraryTabs) {
        if (com.music.bitchord.data.settings.LocalLibraryTab.ALBUM_ARTISTS in visibleLocalLibraryTabs) {
            visibleMainNavigationTabs + MainNavigationTab.ALBUM_ARTISTS
        } else {
            visibleMainNavigationTabs - MainNavigationTab.ALBUM_ARTISTS
        }
    }
    val visibleTabIndices = remember(effectiveVisibleMainTabs, mainNavigationTabOrder) {
        mainNavigationTabOrder
            .filter { it in effectiveVisibleMainTabs }
            .map(MainNavigationTab::index)
    }
    LaunchedEffect(visibleTabIndices, mainNavigationTabOrder) {
        if (selectedTab !in visibleTabIndices && visibleTabIndices.isNotEmpty()) {
            selectedTab = MainNavigationTabs.fallback(
                selectedTab,
                effectiveVisibleMainTabs,
                mainNavigationTabOrder,
            ).index
            viewModel.clearDetail()
        }
    }
    // Whether there is room to keep the player open beside the page rather than
    // raising it over one. Read all over what follows, because most of what the
    // page does about the player is really about which of the two it is: no mini
    // player standing in for one that is already there, no sheet to raise, and
    // the bottom inset the mini player was holding handed back to the page.
    val landscapePlayerLayout by AppSettings.landscapePlayerLayout.collectAsStateWithLifecycle()
    val portraitPlayerLayout by AppSettings.portraitPlayerLayout.collectAsStateWithLifecycle()
    val phoneLandscapeSplitPlayer by AppSettings.phoneLandscapeSplitPlayer.collectAsStateWithLifecycle()
    val playerLayout = com.music.bitchord.ui.player.playerLayoutFor(
        windowWidth, windowHeight, landscapePlayerLayout, portraitPlayerLayout, phoneLandscapeSplitPlayer,
    )
    val playerDocked = playerLayout == com.music.bitchord.ui.player.PlayerLayout.DOCKED
    /**
     * Whether the player's *sheet* is up.
     *
     * Only ever set where there is a sheet to set it for. Docked, the player is
     * open whatever this says, and the things that read it — the light status
     * bar glyphs the artwork needs, the sheet itself — are all asking the one
     * question this used to answer on its own: is the player covering the page?
     */
    var showNowPlaying by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val playerDock = remember { PlayerDock() }
    val reducePlayerMotion by AppSettings.reduceAnimation.collectAsStateWithLifecycle()
    val playerSheetMotion = remember(playerDock, scope) {
        PlayerSheetMotion(
            scope = scope,
            dock = playerDock,
            shown = { showNowPlaying },
            setShown = { showNowPlaying = it },
        )
    }
    val currentWindowInfo = androidx.compose.ui.platform.LocalWindowInfo.current
    val currentDensity = LocalDensity.current
    LaunchedEffect(currentWindowInfo, currentDensity) {
        playerSheetMotion.windowInfo = currentWindowInfo
        playerSheetMotion.flingVelocity = with(currentDensity) { 400.dp.toPx() }
    }
    // The far end of the relay from a widget's artwork. Cleared here rather than
    // where it was set, so the request is spent by being served — see
    // [PlayerDeepLink.handled]. The sheet itself is gated on there being a track,
    // so on a cold launch this simply arms it and it opens as the controller
    // connects. Docked there is nothing to raise: the player is already up, and
    // the tap has been honoured by the time it arrives.
    val openPlayerRequested by PlayerDeepLink.pending.collectAsStateWithLifecycle()
    LaunchedEffect(openPlayerRequested) {
        if (openPlayerRequested) {
            if (!playerDocked) playerSheetMotion.open()
            PlayerDeepLink.handled()
        }
    }

    LaunchedEffect(Unit) {
        SingleSongPlaybackManager.closePlayerEvent.collect {
            playerSheetMotion.close()
        }
    }

    var showSettings by remember { mutableStateOf(false) }
    var showReplay by remember { mutableStateOf(false) }
    var replayStory by remember { mutableStateOf<ReplayStoryPage?>(null) }
    var showReplayShare by remember { mutableStateOf(false) }
    var replaySharePage by remember { mutableStateOf<ReplayStoryPage?>(null) }
    var showLyricsSources by remember { mutableStateOf(false) }
    var showAppLanguage by remember { mutableStateOf(false) }
    var showListenBrainzLogin by remember { mutableStateOf(false) }
    var showLastfmLogin by remember { mutableStateOf(false) }
    var showDownloadManager by remember { mutableStateOf(false) }
    var showEqualizerSheet by remember { mutableStateOf(false) }
    // Tabs opened so far, kept built (see the page host).
    val keptTabs = remember { androidx.compose.runtime.mutableStateListOf<Int>() }
    val homeListState = androidx.compose.foundation.lazy.rememberLazyListState()
    val libraryListState = androidx.compose.foundation.lazy.rememberLazyListState()
    val libraryGridState = androidx.compose.foundation.lazy.grid.rememberLazyGridState()
    val lifecycleForParked = androidx.lifecycle.compose.LocalLifecycleOwner.current
    val parkedBackOwner = remember(lifecycleForParked) {
        object : androidx.activity.OnBackPressedDispatcherOwner {
            override val lifecycle get() = lifecycleForParked.lifecycle
            override val onBackPressedDispatcher = androidx.activity.OnBackPressedDispatcher()
        }
    }
    // The equalizer is a page under the bottom bar. Opened from the player,
    // the player folds down to the mini player first (playback carries on)
    // and comes back up when the equalizer is closed.
    var equalizerReturnsToPlayer by remember { mutableStateOf(false) }
    val openEqualizer: () -> Unit = {
        val fromPlayer = showNowPlaying && !playerDocked
        equalizerReturnsToPlayer = fromPlayer
        if (fromPlayer) {
            if (reducePlayerMotion) showNowPlaying = false else playerSheetMotion.close()
        }
        showEqualizerSheet = true
    }
    val closeEqualizer: () -> Unit = {
        showEqualizerSheet = false
        if (equalizerReturnsToPlayer) {
            equalizerReturnsToPlayer = false
            if (reducePlayerMotion) showNowPlaying = true else playerSheetMotion.open()
        }
    }
    var showPlaybackTuning by remember { mutableStateOf(false) }
    var targetAlbumDrillDown by remember { mutableStateOf<String?>(null) }
    var targetArtistDrillDown by remember { mutableStateOf<String?>(null) }
    var targetFolderDrillDown by remember { mutableStateOf<String?>(null) }
    var songActions by remember { mutableStateOf<Song?>(null) }
    /**
     * Whether the track menu that is up was opened from the player.
     *
     * Its copy of the menu carries rows nothing else offers — a sleep timer,
     * the track log, share — and until now "opened from the player" and "the
     * player is on screen" were the same sentence, because the player was a
     * sheet and nothing else could be up behind it. On a tablet the player is
     * never *the* thing on screen: it is always beside whatever is, so the
     * question has to be answered by whoever opened the menu.
     */
    var menuFromPlayer by remember { mutableStateOf(false) }
    // The player's ⋯ menu is a glass popup on the player's own glass host,
    // opened by the button (see PlayerActionsMenu).
    val playerGlassMenus = remember { com.music.bitchord.ui.components.GlassMenuController() }
    var playerMenuAnchor by remember { mutableStateOf(androidx.compose.ui.geometry.Rect.Zero) }
    var pendingPlayerQuickAction by remember { mutableStateOf<PlayerQuickAction?>(null) }
    LaunchedEffect(songActions) {
        if (songActions == null) pendingPlayerQuickAction = null
    }
    /** Holding a row anywhere but the player — the menu without the player's rows. */
    val openSongMenu: (Song) -> Unit = { song ->
        menuFromPlayer = false
        songActions = song
    }
    // Tracks picked by long-press on the library pages; see [SongSelection].
    val songSelection = remember { SongSelection() }
    // The selection toolbar's "Add to playlist", for several tracks at once.
    var selectionPlaylistSongs by remember { mutableStateOf<List<Song>?>(null) }
    // The ⋮ menu's "Edit lyrics": straight into the editor the long-press sheet opens.
    val openLyricsEditor: (Song) -> Unit = { song ->
        pendingPlayerQuickAction = PlayerQuickAction.EDIT_LYRICS
        menuFromPlayer = false
        songActions = song
    }
    // Whether the player's album/artist lookup (below, for the current track)
    // is still in flight — read by the long-press sheet so it can show a
    // loading row instead of the two just being absent while it waits.
    var linksLoading by remember { mutableStateOf(false) }
    // Which track the playlist picker is adding, or null when it's closed.
    // Separate from [songActions] so the menu can close behind it — the picker
    // is the next step, not a second sheet stacked on the first.
    var playlistTarget by remember { mutableStateOf<Song?>(null) }
    // The picker opened from the Library tab, where there is no track and
    // creating the playlist is the whole errand.
    var creatingPlaylist by remember { mutableStateOf(false) }
    // Which album or playlist the collection menu is open on, or null when it
    // is shut. One slot for every surface that can open it — the shelves on
    // three tabs, the search rows, the artist page's carousels, the release
    // page's own overflow — because only one of them can be held at a time.
    var browseActions by remember { mutableStateOf<BrowseTarget?>(null) }
    val autoplay by AppSettings.autoplay.collectAsStateWithLifecycle()
    val listenBrainzToken by AppSettings.listenBrainzToken.collectAsStateWithLifecycle()
    // Incremented each time the search tab is re-tapped while already selected,
    // which SearchScreen uses as a signal to focus the input field.
    var searchFocusTrigger by remember { mutableIntStateOf(0) }
    var libraryFilterRequest by remember { mutableStateOf<LibraryFilter?>(null) }
    // A playlist (or Favourites) Home asked the Library to open.
    var libraryPlaylistRequest by remember { mutableStateOf<String?>(null) }
    var libraryResetSignal by remember { mutableIntStateOf(0) }
    // Pages with their own large title report when it has scrolled out of
    // view; the top bar shows its title capsule only then.
    var settingsTitleAway by remember { mutableStateOf(false) }
    var libraryTitleAway by remember { mutableStateOf(false) }
    // The open folder's name while below the Folders root, else null.
    var folderTitle by remember { mutableStateOf<String?>(null) }
    // Invalidates an in-flight radio lookup when a later play request wins.
    var playRequestGeneration by remember { mutableIntStateOf(0) }
    // Single-flight playback job to cancel previous in-flight requests on rapid taps
    var playJob by remember { mutableStateOf<Job?>(null) }
    // Starting radio from the item already playing must not replace that media
    // item just to add UI metadata. This temporary label covers that seed; all
    // following radio items carry radioName in their MediaItem extras.
    var activeRadioSeed by remember { mutableStateOf<Pair<String, String>?>(null) }

    // The player fills the screen with dark artwork whichever theme is on, so
    // it keeps light glyphs; every other surface follows the theme. Replay's
    // page and stories are the same case — dark artwork either way.
    SystemBarIcons(dark = !darkTheme && !showNowPlaying && !showReplay && replayStory == null)

    val detailStack by viewModel.detailStack.collectAsStateWithLifecycle()
    val detail = detailStack.lastOrNull()
    // Local Music has no artwork to wash the bar in, so it renders with a
    // plain status bar rather than the artwork-driven blur other detail
    // pages (album/artist/playlist) get. Downloads is the same page, and the
    // tab row it now carries sits directly under the bar, so it needs the same
    // treatment — an artwork blur over it would tint the tabs.
    //
    // A downloaded playlist's page is under `local:` too and is none of that: it
    // has a cover and a track list, so it takes the bar every other release page
    // takes. Hence the folder question rather than the prefix.
    val isLocalDetail = detail?.browseId.isDeviceFolder()
    // Not keyed on the browse id and not remembered here: each page's choice
    // lives in AppSettings keyed by that page — Spotify-style, one playlist's
    // order never imposes itself on another, and every page keeps its own
    // across visits.
    val detailSongSorts by AppSettings.detailSongSorts.collectAsStateWithLifecycle()
    val songSort = detail?.browseId?.let { detailSongSorts[it] } ?: SongSort.DEFAULT
    var songSortMenuOpen by remember { mutableStateOf(false) }
    val likeStatuses by viewModel.likeStatuses.collectAsStateWithLifecycle()
    // Which tracks are being held on YouTube's own upload, so the player's menu
    // offers the way back out of a revert rather than the revert again.
    val pinnedToOriginal by OriginalVersion.pinned.collectAsStateWithLifecycle()
    val playlists by viewModel.playlists.collectAsStateWithLifecycle()
    val playlistsLoading by viewModel.playlistsLoading.collectAsStateWithLifecycle()
    val signedIn by viewModel.signedIn.collectAsStateWithLifecycle()
    val lyrics by viewModel.lyrics.collectAsStateWithLifecycle()
    val lyricsSource by viewModel.lyricsSource.collectAsStateWithLifecycle()
    val lyricsChecked by viewModel.lyricsChecked.collectAsStateWithLifecycle()
    val searchHistory by viewModel.searchHistory.collectAsStateWithLifecycle()

    // Settings has no tab of its own — it sits on top of whatever tab was
    // selected. A pushed album/artist page (from the player, search, etc.)
    // should surface above it rather than being hidden behind it.
    LaunchedEffect(detail) { if (detail != null) showSettings = false }

    // The Downloads page is a snapshot of the folder, taken when it was opened.
    // Saving a track or deleting one while it is on screen changes what belongs
    // on it — and now that the page groups by artist and album, a stale list is
    // stale counts and a missing row in three places rather than one. So it is
    // taken again whenever the record of what's on disk changes.
    val savedDownloads by Downloads.saved.collectAsStateWithLifecycle()
    val filterNonMusicAudio by AppSettings.filterNonMusicAudio.collectAsStateWithLifecycle()
    val librarySort by AppSettings.librarySort.collectAsStateWithLifecycle()
    // The releases those files were asked for as — read here rather than in the
    // page so the Downloads folder recomposes when one is added, the same way it
    // does when a file is.
    val savedCollections by Downloads.collections.collectAsStateWithLifecycle()
    // The playlists among them, for the Library page's On Device shelf. Read off
    // both records: the collection record is what says a playlist was downloaded
    // as a playlist, and what is on disk is what says it still has anything left
    // to open.
    val downloadedPlaylists = remember(savedCollections, savedDownloads) {
        Downloads.savedPlaylists()
    }
    // What a browse id is recorded under in Downloads.collections, when it names
    // a release downloaded whole — see BrowseTarget.downloadId. A downloaded
    // playlist's own page and its card both carry the id under the
    // `local:playlist:` prefix; a release still reachable by its real id (an
    // album's own page, a search hit) is looked up directly under that instead.
    val downloadIdFor: (String?) -> String? = { id ->
        id?.let { Downloads.recordIdOf(it) ?: it }?.takeIf { it in savedCollections }
    }
    LaunchedEffect(savedDownloads, savedCollections, detail?.browseId) {
        val open = detail?.browseId ?: return@LaunchedEffect
        // A downloaded playlist's page is a snapshot of the same folder and goes
        // stale for the same reasons — and it is the one page a delete can empty
        // out entirely, which is worth saying rather than leaving rows behind
        // that play nothing.
        if (open == "local:downloads" || Downloads.recordIdOf(open) != null) {
            viewModel.reloadLocalDetail(open)
        }
    }
    LaunchedEffect(filterNonMusicAudio) {
        if (detail?.browseId == "local:all") {
            viewModel.reloadLocalDetail("local:all")
        }
    }

    val navBarScroll = rememberFloatingTabBarScrollConnection(
        inlineBehavior = if (lockBottomBarExpanded) {
            FloatingTabBarInlineBehavior.Never
        } else {
            FloatingTabBarInlineBehavior.OnScrollDown
        }
    )
    LaunchedEffect(lockBottomBarExpanded) {
        if (lockBottomBarExpanded) {
            navBarScroll.expand()
        }
    }
    val onDismissMusicBar: () -> Unit = {
        controller?.stop()
        controller?.clearMediaItems()
    }
    val shuffleEnabled by QueueShuffle.enabled.collectAsStateWithLifecycle()
    // A conversion is deliberately scoped to the current listening session.
    // Keeping the complete original row here lets Revert restore the exact
    // video upload, including its title and playlist identity, rather than
    // trying to reconstruct it from the catalogue match.
    var convertedFromVideo by remember { mutableStateOf<Song?>(null) }
    var convertedAudioId by remember { mutableStateOf<String?>(null) }
    var switchingAudioVersion by remember { mutableStateOf(false) }

    // Lyrics follow whatever is playing; duration lands a beat after the track.
    // Keyed on the lyric settings too, so turning a source on or off applies to
    // the track already playing rather than only the next one.
    val syncedLyricsEnabled by AppSettings.syncedLyrics.collectAsStateWithLifecycle()
    val lyricsSources by AppSettings.lyricsSources.collectAsStateWithLifecycle()
    LaunchedEffect(player.song?.videoId, player.durationMs, syncedLyricsEnabled, lyricsSources) {
        player.song?.let {
            viewModel.loadLyrics(
                it.videoId,
                it.title,
                it.artist,
                player.durationMs,
                it.albumName,
                it.localUri,
                song = it,
            )
        }
    }

    var hasStoragePermission by remember {
        mutableStateOf(LocalMediaRepository.hasStoragePermission(context))
    }
    var hasAllFilesPermission by remember {
        mutableStateOf(LocalMediaRepository.hasAllFilesPermission(context))
    }
    val allFilesAsked by AppSettings.allFilesPermissionAsked.collectAsStateWithLifecycle()
    var showFirstLaunchPermissionDialog by rememberSaveable {
        mutableStateOf(!allFilesAsked && !LocalMediaRepository.hasAllFilesPermission(context))
    }

    val localSongsState by viewModel.localSongs.collectAsStateWithLifecycle()
    val youtubeMusicSearchResults by viewModel.results.collectAsStateWithLifecycle()
    val isRefreshingLocalMusic by viewModel.isRefreshingLocalMusic.collectAsStateWithLifecycle()
    val localArtworkPreload by viewModel.localArtworkPreload.collectAsStateWithLifecycle()
    val localSongsLoaded = localSongsState !is UiState.Loading
    val localSongs = (localSongsState as? UiState.Success)?.data.orEmpty()
    // The one clock every flowing heat line runs on: only while music plays,
    // and the pages' lines hold still while the player is raised over them.
    com.music.bitchord.ui.components.HeatClockDriver()
    // "Heat details" from any song's ⋮ menu.
    com.music.bitchord.ui.components.HeatDetailsHost()
    val heatClockPlaying = player.isPlaying
    val heatPagesMayMove = playerDocked || !showNowPlaying
    com.music.bitchord.ui.components.SpeakerWarningHost(
        root = true,
        active = heatPagesMayMove,
        onConfirmPlay = { controller?.play() },
    )
    SideEffect {
        com.music.bitchord.ui.components.HeatClock.playing = heatClockPlaying
        com.music.bitchord.ui.components.HeatClock.pagesMayMove = heatPagesMayMove
    }

    // Heat starts from the play counts kept before 2.5.0, once, so the meter
    // is not empty on the first day after the update.
    LaunchedEffect(localSongs.isNotEmpty()) {
        if (localSongs.isEmpty() || !com.music.bitchord.data.stats.HeatStore.needsSeed) return@LaunchedEffect
        val songsNow = localSongs
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            val counts = songsNow.mapNotNull { s ->
                val stats = com.music.bitchord.feature.localsongactions.data.LocalPlayStatsStore
                    .getStats(context, s.localUri ?: s.videoId)
                if (stats.playedCount > 0) Triple(s, stats.playedCount, stats.lastPlayedTimestamp) else null
            }
            com.music.bitchord.data.stats.HeatStore.seedOnce(counts)
        }
    }
    // Pre-warm Home and Library caches as soon as local songs finish loading
    // so neither initial Home open nor tab switching pops in half-built.
    val warmFavoritesLabel = stringResource(R.string.favorites)
    LaunchedEffect(localSongsLoaded, localSongs) {
        if (!localSongsLoaded) return@LaunchedEffect
        val songsNow = localSongs
        val statsRevisionNow = com.music.bitchord.feature.localsongactions.data.LocalPlayStatsStore.revision.value
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            com.music.bitchord.feature.home.data.HomeModel.warm(
                context = context,
                songs = songsNow,
                heat = com.music.bitchord.data.stats.HeatStore.info.value,
                playlists = com.music.bitchord.feature.localmusic.data.LocalPlaylistStore.playlists.value,
                favoriteIds = com.music.bitchord.feature.localmusic.data.LocalFavoritesStore.favoriteIds.value,
                favoritesName = warmFavoritesLabel,
                libraryEntries = com.music.bitchord.feature.library.data.LibraryEntryStore.entries.value,
            )
            com.music.bitchord.feature.library.ui.LibraryHistoryCache.warm(context, songsNow, statsRevisionNow)
        }
    }

    // Keep Music2Emo mood analysis running from the app root regardless of active tab or screen.
    val localHomeAiModelInstalled by com.music.bitchord.feature.homeai.LocalHomeAi.modelInstalled.collectAsStateWithLifecycle()
    val localHomeAiCacheRevision by com.music.bitchord.feature.homeai.LocalHomeAi.cacheRevision.collectAsStateWithLifecycle()
    val offlineModeForHomeAi by AppSettings.offlineMode.collectAsStateWithLifecycle()
    val recommendationExcludedFolders by AppSettings.recommendationExcludedFolders.collectAsStateWithLifecycle()
    LaunchedEffect(context, localHomeAiCacheRevision, offlineModeForHomeAi) {
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            com.music.bitchord.feature.homeai.LocalHomeAi.isModelInstalled(context)
        }
    }
    LaunchedEffect(localHomeAiModelInstalled, localSongs, recommendationExcludedFolders) {
        if (!localHomeAiModelInstalled || localSongs.isEmpty()) return@LaunchedEffect
        val eligibleSongs = localSongs.filterNot {
            AppSettings.isSongPathExcludedFromRecommendations(it.localPath, recommendationExcludedFolders)
        }
        if (eligibleSongs.isEmpty()) return@LaunchedEffect
        val prioritized = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            val heatNow = com.music.bitchord.data.stats.HeatStore.info.value
            val favoriteNow = com.music.bitchord.feature.localmusic.data.LocalFavoritesStore.favoriteIds.value
            val statsMap = com.music.bitchord.feature.localsongactions.data.LocalPlayStatsStore.exportStats(context)
            val heatLevels = heatNow.mapValues { it.value.level }
            val playCounts = statsMap.mapValues { it.value.playedCount }
            com.music.bitchord.feature.homeai.LocalHomeAi.prioritizeLibraryForAnalysis(
                songs = eligibleSongs,
                heatLevels = heatLevels,
                favoriteIds = favoriteNow,
                playCounts = playCounts,
            )
        }
        com.music.bitchord.feature.homeai.LocalHomeAi.requestAnalysis(context, prioritized)
    }
    // The lyrics catalog, opened from the player (its lyrics footer, its ⋮ menu).
    val catalogSong by com.music.bitchord.feature.lyricscatalog.LyricsCatalogRequests.song.collectAsStateWithLifecycle()
    var pendingOpenLyrics by remember { mutableStateOf(false) }
    // A folder's songs open in the tag editor together (its own, with its subfolders').
    var batchTagSongs by remember { mutableStateOf<Pair<List<Song>, List<Song>>?>(null) }
    batchTagSongs?.let { (own, all) ->
        androidx.compose.ui.window.Dialog(
            onDismissRequest = { batchTagSongs = null },
            properties = androidx.compose.ui.window.DialogProperties(
                usePlatformDefaultWidth = false,
                decorFitsSystemWindows = false,
            ),
        ) {
            com.music.bitchord.ui.components.NoDialogDim()
            com.music.bitchord.feature.tageditor.ui.TagEditorScreen(
                song = own.first(),
                batchSongs = own,
                batchSongsWithSubfolders = all,
                onNavigateBack = { batchTagSongs = null },
                onTagsSaved = { viewModel.loadLocalMusic() },
            )
        }
    }
    val localEmptyMessage = (localSongsState as? UiState.Error)?.message
    val preloadArtworkOnStartup by AppSettings.preloadAlbumArtOnStartup.collectAsStateWithLifecycle()

    LaunchedEffect(preloadArtworkOnStartup, hasStoragePermission) {
        if (preloadArtworkOnStartup && hasStoragePermission) {
            viewModel.preloadLocalArtwork(startup = true)
        }
    }

    LaunchedEffect(Unit) {
        if (LocalMediaRepository.hasStoragePermission(context)) {
            hasStoragePermission = true
            viewModel.loadLocalMusic()
        }
    }

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                val currentStorage = LocalMediaRepository.hasStoragePermission(context)
                val currentAllFiles = LocalMediaRepository.hasAllFilesPermission(context)
                hasAllFilesPermission = currentAllFiles
                if (currentStorage != hasStoragePermission) {
                    hasStoragePermission = currentStorage
                    if (currentStorage) {
                        viewModel.reloadLocalDetail("local:all")
                        viewModel.loadLocalMusic()
                    }
                }
                if (currentAllFiles) {
                    showFirstLaunchPermissionDialog = false
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    val searchListState = rememberLazyListState()
    val currentListState = searchListState
    val refreshing = false
    val currentPull = null
    val scrolled by remember(currentListState) {
        derivedStateOf {
            currentListState.firstVisibleItemIndex > 0 ||
                currentListState.firstVisibleItemScrollOffset > 24
        }
    }

    // A pushed album/artist/playlist page has a large header of its own — the
    // sleeve, or an artist's photo running edge to edge — which owns the title
    // until it is scrolled away, exactly as a tab's big heading does. The state
    // is hoisted because the bar lives beside that page rather than inside it,
    // and is rebuilt per page: pushing a second one must not inherit the
    // first's scroll offset.
    // As [detailListState], for Replay: its own large heading owns the title
    // until it is scrolled away, and the bar lives out here rather than on the
    // page. Rebuilt per opening so reopening starts at the top.
    val replayListState = rememberLazyListState()
    val replayScrolled by remember(replayListState) {
        derivedStateOf {
            replayListState.firstVisibleItemIndex > 0 ||
                replayListState.firstVisibleItemScrollOffset > 24
        }
    }

    val detailListState = remember(detail?.browseId) { LazyListState() }
    val detailTitleDrop = with(LocalDensity.current) { DETAIL_TITLE_DROP.toPx() }
    val detailScrolled by remember(detailListState, detailTitleDrop) {
        derivedStateOf {
            detailListState.firstVisibleItemIndex > 0 ||
                detailListState.firstVisibleItemScrollOffset > detailTitleDrop
        }
    }

    // Held, not rebuilt. `listOf` hands back a new instance on every pass, and a
    // List is not a type the compiler can call stable, so under strong skipping
    // the bar this is handed to compares it by identity, never matches, and so
    // can never skip. This composable re-runs on every frame of a scroll — it
    // reads [scrolled] — which made the whole floating bar, both of its states
    // and every glass surface on them recompose once per frame for the length of
    // a fold. Keyed on the labels so a locale change still rebuilds it.
    val songsLabel = stringResource(R.string.songs)
    val albumsLabel = stringResource(R.string.albums)
    val artistsLabel = stringResource(R.string.artists)
    val albumArtistsLabel = stringResource(R.string.album_artists)
    val foldersLabel = stringResource(R.string.folders)
    val libraryLabel = stringResource(R.string.library)
    val searchLabel = stringResource(R.string.search)
    val homeLabel = stringResource(R.string.home)
    val useLucideTabIcons by AppSettings.useLucideTabIcons.collectAsStateWithLifecycle()
    val allTabs = remember(songsLabel, albumsLabel, artistsLabel, albumArtistsLabel, foldersLabel, libraryLabel, searchLabel, homeLabel, useLucideTabIcons) {
        if (useLucideTabIcons) {
            listOf(
                BottomTab(songsLabel, BitChordIcons.TabSongsOutline, BitChordIcons.TabSongsFilled),
                BottomTab(albumsLabel, BitChordIcons.TabAlbumsOutline, BitChordIcons.TabAlbumsFilled),
                BottomTab(artistsLabel, BitChordIcons.TabArtistsOutline, BitChordIcons.TabArtistsFilled),
                BottomTab(libraryLabel, BitChordIcons.TabLibraryOutline, BitChordIcons.TabLibraryFilled),
                BottomTab(searchLabel, BitChordIcons.TabSearchOutline, BitChordIcons.TabSearchFilled),
                BottomTab(albumArtistsLabel, BitChordIcons.TabAlbumArtistsOutline, BitChordIcons.TabAlbumArtistsFilled),
                BottomTab(foldersLabel, BitChordIcons.TabFoldersOutline, BitChordIcons.TabFoldersFilled),
                BottomTab(homeLabel, BitChordIcons.TabHomeOutline, BitChordIcons.TabHomeFilled),
            )
        } else {
            listOf(
                BottomTab(songsLabel, Icons.Rounded.MusicNote),
                BottomTab(albumsLabel, Icons.Rounded.Album),
                BottomTab(artistsLabel, Icons.Rounded.Person),
                BottomTab(libraryLabel, Icons.Rounded.LibraryMusic),
                BottomTab(searchLabel, BitChordIcons.Search),
                BottomTab(albumArtistsLabel, Icons.Rounded.Person),
                BottomTab(foldersLabel, Icons.Rounded.Folder),
                BottomTab(homeLabel, Icons.Rounded.Home),
            )
        }
    }
    val tabs = remember(allTabs, visibleTabIndices) {
        visibleTabIndices.mapNotNull(allTabs::getOrNull)
    }

    val play: (List<Song>, Int) -> Unit = { songs, index ->
        // Takes up (or clears) the playlist a screen said this queue comes from.
        com.music.bitchord.data.stats.PlaySource.queueStarted()
        com.music.bitchord.data.stats.PlayIntent.queueStarting(songs.getOrNull(index))
        playJob?.cancel()
        playRequestGeneration++
        activeRadioSeed = null
        playJob = scope.launch {
            if (songs.isEmpty()) return@launch
            try {
                val resolvedSongs = songs.map { s ->
                    if (s.localUri != null && !Downloads.isMissingLocalFile(s.localUri)) {
                        s
                    } else if (!s.localPath.isNullOrBlank() && java.io.File(s.localPath).isFile) {
                        s.copy(localUri = android.net.Uri.fromFile(java.io.File(s.localPath)).toString())
                    } else {
                        localSongs.firstOrNull { it.videoId == s.videoId }
                            ?: localSongs.firstOrNull { local ->
                                local.title.equals(s.title, ignoreCase = true) &&
                                (s.artist.isBlank() || local.artist.equals(s.artist, ignoreCase = true))
                            }
                            ?: s
                    }
                }

                // A stale file:// entry can survive in an imported/saved playlist.
                // Do not hand that known-missing URI to Media3, where it can fail
                // while the rest of the queue is being prepared. Keep the clicked
                // row's position by starting at the next remaining track.
                val playable = resolvedSongs.mapIndexedNotNull { originalIndex, song ->
                    val fileUri = song.localUri?.takeIf { it.startsWith("file://") }
                        ?: song.videoId.takeIf { it.startsWith("file://") }
                    if (fileUri != null && Downloads.isMissingLocalFile(fileUri)) null
                    else originalIndex to song
                }
                if (playable.isEmpty()) {
                    Toast.makeText(context, R.string.couldnt_load_tracks, Toast.LENGTH_SHORT).show()
                    return@launch
                }
                val requestedIndex = index.coerceIn(songs.indices)
                val startIndex = playable.indexOfFirst { (originalIndex, _) -> originalIndex >= requestedIndex }
                    .takeIf { it >= 0 } ?: 0
                controller?.playSongs(playable.map { it.second }, startIndex)
                // Start playback in the mini-player; the user opens the full view by tapping it.
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                TrackLog.e("Player", "Could not start the selected queue", error)
                Toast.makeText(context, R.string.couldnt_load_tracks, Toast.LENGTH_SHORT).show()
            }
        }
    }
    LaunchedEffect(player.song?.videoId) {
        if (activeRadioSeed?.first != player.song?.videoId) activeRadioSeed = null
        if (player.song?.videoId != convertedAudioId) {
            convertedFromVideo = null
            convertedAudioId = null
            switchingAudioVersion = false
        }
    }

    /**
     * A song picked on its own — off a home card or a search hit — starts a
     * station rather than queueing the list it was shown in. Searching
     * "Perfect" and tapping the top hit otherwise queues twenty covers and
     * remixes of the same song. Album, artist and playlist pages keep [play],
     * where the surrounding list *is* the thing the user asked for.
     */
    val playRadio: (Song) -> Unit = { song ->
        playJob?.cancel()
        playRequestGeneration++
        activeRadioSeed = null
        playJob = scope.launch {
            controller?.playSongs(listOf(song), 0)
            // Start playback in the mini-player; the user opens the full view by tapping it.
        }
    }

    val playSongPreservingQueueAndOpenLyrics: (Song) -> Unit = { target ->
        val resolved = when {
            target.localUri != null && !Downloads.isMissingLocalFile(target.localUri) -> target
            !target.localPath.isNullOrBlank() && java.io.File(target.localPath).isFile ->
                target.copy(localUri = android.net.Uri.fromFile(java.io.File(target.localPath)).toString())
            else -> localSongs.firstOrNull { com.music.bitchord.ui.isSameTrackForLyrics(it, target) } ?: target
        }
        val activePlaying = player.song
        val c = controller
        if (activePlaying != null && com.music.bitchord.ui.isSameTrackForLyrics(activePlaying, resolved)) {
            viewModel.reloadLyrics(resolved)
            if (c != null && !c.isPlaying) c.play()
        } else if (c == null || c.mediaItemCount == 0) {
            play(listOf(resolved), 0)
        } else {
            var existingIdx = -1
            for (i in 0 until c.mediaItemCount) {
                val queuedSong = c.getMediaItemAt(i).toSong()
                if (queuedSong != null && com.music.bitchord.ui.isSameTrackForLyrics(queuedSong, resolved)) {
                    existingIdx = i
                    break
                }
            }
            if (existingIdx >= 0) {
                c.seekTo(existingIdx, 0L)
                c.play()
            } else {
                val insertAt = (c.currentMediaItemIndex + 1).coerceIn(0, c.mediaItemCount)
                val radioName = c.currentMediaItem?.toSong()?.radioName
                c.addMediaItem(insertAt, resolved.copy(radioName = radioName).toMediaItem())
                c.seekTo(insertAt, 0L)
                c.play()
            }
        }
        com.music.bitchord.feature.lyricscatalog.LyricsCatalogRequests.close()
        pendingOpenLyrics = true
        if (!playerDocked && !showNowPlaying) {
            if (reducePlayerMotion) showNowPlaying = true else playerSheetMotion.open()
        }
    }

    catalogSong?.let { target ->
        androidx.compose.ui.window.Dialog(
            onDismissRequest = { com.music.bitchord.feature.lyricscatalog.LyricsCatalogRequests.close() },
            properties = androidx.compose.ui.window.DialogProperties(
                usePlatformDefaultWidth = false,
                decorFitsSystemWindows = false,
            ),
        ) {
            com.music.bitchord.ui.components.GlassWindowScope {
                com.music.bitchord.ui.components.NoDialogDim()
                com.music.bitchord.feature.lyricscatalog.LyricsCatalogScreen(
                    song = target,
                    onDismiss = { com.music.bitchord.feature.lyricscatalog.LyricsCatalogRequests.close() },
                    onApplied = { viewModel.reloadLyrics(it) },
                    onPlayAndOpenLyrics = playSongPreservingQueueAndOpenLyrics,
                )
            }
        }
    }

    /**
     * Starts the explicit station offered by every song overflow menu.
     *
     * The related tracks come from YouTube Music's own RDAMVM watch queue.
     * Loading happens before the player is touched so a failed request cannot
     * destroy the queue already playing. Once ready, the whole old queue is
     * replaced in one Media3 operation.
     */
    val startRadio: (Song) -> Unit = { song ->
        val originalController = controller
        if (originalController != null) {
            val request = ++playRequestGeneration
            // Ignore AutoPlay's tail: it may legitimately grow while the
            // request is in flight and does not mean the listener chose a
            // different queue. A new album/song queue does.
            val originalManualQueue = (0 until originalController.mediaItemCount)
                .map { originalController.getMediaItemAt(it) }
                .filterNot { it.fromAutoplay }
                .map { it.mediaId }
            scope.launch {
                val seed = song.copy(radioName = song.title)
                val related = loadAutoplayTracks(
                    existing = listOf(seed),
                    seedSong = seed,
                    limit = INITIAL_RADIO_TRACKS,
                    context = context,
                ).getOrElse {
                    if (request == playRequestGeneration) {
                        Toast.makeText(context, R.string.couldnt_load_tracks, Toast.LENGTH_SHORT).show()
                    }
                    return@launch
                }
                if (related.isEmpty()) {
                    if (request == playRequestGeneration) {
                        Toast.makeText(context, R.string.couldnt_load_tracks, Toast.LENGTH_SHORT).show()
                    }
                    return@launch
                }
                val activeController = controller
                val activeManualQueue = (0 until activeController.mediaItemCount)
                    .map { activeController.getMediaItemAt(it) }
                    .filterNot { it.fromAutoplay }
                    .map { it.mediaId }
                if (request != playRequestGeneration || activeManualQueue != originalManualQueue) {
                    return@launch
                }
                // Cancel any armed crossfade/AutoPlay work and erase the old
                // cold-start snapshot before the visible queue is replaced.
                activeController.beginRadioQueue()
                val currentIndex = activeController.currentMediaItemIndex
                val currentItem = activeController.currentMediaItem
                if (currentIndex >= 0 && currentItem?.mediaId == song.videoId) {
                    // Keep the current MediaItem itself untouched. Replacing it,
                    // even with the same song, reparses the source at position
                    // zero and audibly stops/restarts the track.
                    if (currentIndex + 1 < activeController.mediaItemCount) {
                        activeController.removeMediaItems(currentIndex + 1, activeController.mediaItemCount)
                    }
                    if (currentIndex > 0) activeController.removeMediaItems(0, currentIndex)
                    activeController.addMediaItems(1, related.map { it.toMediaItem() })
                    activeRadioSeed = song.videoId to song.title
                } else {
                    activeRadioSeed = null
                    activeController.playSongs(listOf(seed) + related, 0)
                }
                // Make this station — never the queue from before it — what a
                // fresh process restores, even if it is killed immediately.
                activeController.commitRadioQueue()
                Toast.makeText(
                    context,
                    context.getString(R.string.radio_started, song.title),
                    Toast.LENGTH_SHORT,
                ).show()
                // Start radio in the mini-player; the user opens the full view by tapping it.
            }
        }
    }
    var queueFeedbackToast by remember { mutableStateOf<Toast?>(null) }
    val showQueueFeedback: (String) -> Unit = { message ->
        queueFeedbackToast?.cancel()
        queueFeedbackToast = Toast.makeText(context, message, Toast.LENGTH_SHORT).also { it.show() }
    }
    val addToQueue: (Song) -> Unit = { song ->
        scope.launch {
            // The end of what the user queued, not the end of the queue: a song
            // asked for by name outranks whatever AutoPlay lined up behind it.
            controller?.let {
                val queued = song.copy(radioName = it.currentMediaItem?.toSong()?.radioName)
                it.addMediaItem(it.autoplaySectionStart(), queued.toMediaItem())
                showQueueFeedback(context.getString(R.string.added_to_queue_named, song.title))
            }
        }
    }
    val playNext: (Song) -> Unit = { song ->
        scope.launch {
            controller?.let {
                val queued = song.copy(radioName = it.currentMediaItem?.toSong()?.radioName)
                it.addMediaItem(
                    (it.currentMediaItemIndex + 1).coerceAtMost(it.mediaItemCount),
                    queued.toMediaItem(),
                )
                showQueueFeedback(context.getString(R.string.playing_next_named, song.title))
            }
        }
    }
    val onSongSwipe: (Song) -> Unit = { song ->
        if (AppSettings.swipeToPlayNext.value) playNext(song) else addToQueue(song)
    }

    /**
     * Opens an artist or release page given its browse id — or, failing that,
     * its name.
     *
     * Replay's charts are the reason this exists. An artist there is counted by
     * *name*, because a name is the only thing every track carries: a browse id
     * rides along only when the row that queued the track happened to have one,
     * which for a home-feed card or an AutoPlay suggestion it does not. So half
     * the rows on a chart would have nothing to open, and a row that does
     * nothing when tapped is worse than a row that isn't tappable — it reads as
     * the app having failed rather than as the app not offering.
     *
     * Searching for the name is what the user would do next anyway, and it is
     * what the app already does to find a video's catalogue release (see
     * [YtMusicRepository.resolveAudio]). A search that finds nothing says so,
     * which is at least an answer.
     */
    val closePlayerSheetIfOpen: () -> Unit = {
        if (showNowPlaying && !playerDocked) {
            if (reducePlayerMotion) showNowPlaying = false else playerSheetMotion.close()
        }
    }

    val openLocalAlbum: (String, String?) -> Unit = { albumName, _ ->
        val clean = albumName.trim()
        if (clean.isNotBlank()) {
            closePlayerSheetIfOpen()
            showSettings = false
            showReplay = false
            viewModel.clearDetail()
            targetAlbumDrillDown = clean
            selectedTab = TAB_ALBUMS
        }
    }

    val openLocalArtist: (String, String?) -> Unit = { artistName, _ ->
        val clean = artistName.trim()
        if (clean.isNotBlank()) {
            closePlayerSheetIfOpen()
            showSettings = false
            showReplay = false
            viewModel.clearDetail()
            targetArtistDrillDown = clean
            selectedTab = TAB_ARTISTS
        }
    }

    val openLocalFolder: (String) -> Unit = { folderPath ->
        val clean = folderPath.trim()
        if (clean.isNotBlank()) {
            closePlayerSheetIfOpen()
            showSettings = false
            showReplay = false
            viewModel.clearDetail()
            targetFolderDrillDown = clean
            selectedTab = TAB_FOLDERS
        }
    }

    fun openByName(
        browseId: String?,
        name: String,
        subtitle: String?,
        type: BrowseType,
        artwork: String? = null,
    ) {
        val cleanName = name.trim()
        if (cleanName.isBlank()) return
        if (type == BrowseType.ARTIST) {
            openLocalArtist(cleanName, artwork)
        } else {
            openLocalAlbum(cleanName, artwork)
        }
    }

    /**
     * A whole album, playlist or library list onto the queue in one go.
     *
     * [next] picks which of the two positions the single-track menu already
     * offers it lands in — straight after the current track, or behind
     * everything else the user queued but still ahead of AutoPlay (see
     * [addToQueue]). The list keeps its own running order either way: this
     * *adds* a release, it doesn't start one, so [QueueShuffle] has no say here.
     *
     * There is usually nothing on screen to show for it — the queue panel is
     * shut, the current track carries on — so the count is said out loud, the
     * same way a batch download is.
     */
    val queueSongs: (List<Song>, Boolean) -> Unit = { songs, next ->
        if (songs.isNotEmpty()) {
            scope.launch {
                val c = controller
                if (c == null || c.mediaItemCount == 0) {
                    // Nothing to queue behind. "Add to queue" on a silent
                    // player can only mean start here — and adding without
                    // preparing would leave the list sitting in a player that
                    // never gets round to it.
                    play(songs, 0)
                } else {
                    val at = if (next) {
                        (c.currentMediaItemIndex + 1).coerceAtMost(c.mediaItemCount)
                    } else {
                        c.autoplaySectionStart()
                    }
                    val radioName = c.currentMediaItem?.toSong()?.radioName
                    c.addMediaItems(at, songs.map { it.copy(radioName = radioName).toMediaItem() })
                    val message = context.resources.getQuantityString(
                        if (next) R.plurals.songs_will_play_next else R.plurals.songs_added_to_queue,
                        songs.size,
                        songs.size,
                    )
                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
    val addSongsToQueue: (List<Song>) -> Unit = { songs -> queueSongs(songs, false) }
    val playSongsNext: (List<Song>) -> Unit = { songs -> queueSongs(songs, true) }

    // ---- Links from outside the app ----

    /**
     * A YouTube Music link tapped elsewhere on the device, a link shared into
     * BitChord, or "play something" said to the assistant — see [MusicLink].
     *
     * Keyed on the controller as well as the request, because a link is as
     * often as not what cold-starts the app: the session it has to play into is
     * still connecting the first time this runs, and returning empty-handed
     * without spending the request is what lets the second run serve it.
     */
    val linkRequest by MusicLink.pending.collectAsStateWithLifecycle()
    LaunchedEffect(linkRequest, controller) {
        val request = linkRequest ?: return@LaunchedEffect
        // Nothing here can be served without somewhere to play it — even the
        // branches that only push a page are a beat away from a tap on one of
        // its rows, and half-serving a request would spend it.
        val session = controller ?: return@LaunchedEffect
        when (request) {
            is LinkRequest.ExternalAudio -> {
                // The service parks and restores the current queue around this
                // one-file preview, so opening a file never loses the user's
                // playlist or its exact playhead.
                session.previewExternalAudio(request.uri)
                if (!playerDocked) showNowPlaying = true
            }
            is LinkRequest.Track -> {
                val song = YtMusicRepository.trackLinks(request.videoId).getOrNull()
                if (song == null) {
                    Toast.makeText(
                        context,
                        context.getString(R.string.couldnt_open_link),
                        Toast.LENGTH_SHORT,
                    ).show()
                } else {
                    // A link is one song named on purpose, which is exactly the
                    // case [playRadio] exists for: play it and let AutoPlay
                    // carry on, rather than queueing something around it.
                    playRadio(song)
                }
            }
            is LinkRequest.Page -> {
                showNowPlaying = false
                // Titled by the page itself once it lands — a link carries a
                // browse id and nothing else. See MainViewModel.openDetail.
                viewModel.openDetail(request.browseId, title = "")
            }
            is LinkRequest.Search -> {
                val songs = if (!request.play) null else {
                    YtMusicRepository.search(request.query, SearchFilter.SONGS).getOrNull()
                        ?.filterIsInstance<SearchResult.Track>()
                }
                val top = songs?.firstOrNull()?.song
                if (top != null) {
                    playRadio(top)
                } else {
                    // Either the link was a search to look at, or "play X"
                    // found nothing to start — and the results are a better
                    // answer to a spoken request than silence is.
                    showNowPlaying = false
                    selectedTab = TAB_SEARCH
                    viewModel.searchFor(request.query)
                }
            }
            // "Play music", nothing named. The playback service restores its
            // bounded queue before the controller connects, so this resumes
            // both a live session and one recovered after process death.
            LinkRequest.Resume -> if (session.mediaItemCount > 0) session.play()
        }
        MusicLink.handled()
    }

    // ---- Album / playlist menu ----

    /**
     * Holding an album or playlist card, wherever one is drawn.
     *
     * Artists are left out. An artist page is a selection of their work rather
     * than a running order, and "add Radiohead to the queue" has no answer that
     * isn't a guess — so holding an artist card does nothing, as it did before.
     */
    val onBrowseLongPress: (ShelfItem) -> Unit = { item ->
        val id = item.browseId
        val type = id?.let { viewModel.browseTypeOf(it) }
        if (id != null && type != BrowseType.ARTIST) {
            browseActions = BrowseTarget(
                browseId = id,
                title = item.title,
                subtitle = item.subtitle,
                thumbnailUrl = item.thumbnailUrl,
                type = type ?: BrowseType.OTHER,
                downloadId = downloadIdFor(id),
            )
        }
    }

    /**
     * The track a song card stands for, or null if the card is a collection.
     *
     * The card's own subtitle is billed as "Song • Chelsea Wolfe"; only the
     * credit belongs in the field the player, mini player and everything
     * downstream read.
     */
    val shelfSong: (ShelfItem) -> Song? = { item ->
        item.videoId?.let { videoId ->
            Song(
                videoId = videoId,
                title = item.title,
                artist = InnertubeParser.artistFromSubtitle(item.subtitle),
                thumbnailUrl = item.thumbnailUrl,
            )
        }
    }

    /**
     * Holding a card on a feed whose shelves mix tracks with collections —
     * Quick picks and Recently played are songs, Listen again is either.
     *
     * [onBrowseLongPress] alone answered only half of them: a track card
     * carries a videoId and no browse id, so holding one fell through its
     * null check and nothing opened. Dispatched on the same test as the tap
     * below, so a card that plays a song offers the track menu and a card that
     * opens a page offers the album / playlist one.
     */
    val onShelfLongPress: (ShelfItem) -> Unit = { item ->
        val song = shelfSong(item)
        if (song != null) openSongMenu(song) else onBrowseLongPress(item)
    }

    /**
     * Hands [action] the target's whole track list.
     *
     * A card has no tracks behind it — its page was never opened — so the
     * listing is fetched first, all of it, and the menu that asked has already
     * closed by the time it lands. A release page's overflow passes the rows it
     * is already showing and this is immediate.
     *
     * Album rows arrive with no album name of their own, the same way they do on
     * the page (see `withAlbum` below), so the title is stamped on here too —
     * otherwise a track queued from an album card reaches the player and the
     * download folder with nothing to file it under.
     */
    val withBrowseSongs: (BrowseTarget, (List<Song>) -> Unit) -> Unit = { target, action ->
        val stamp: (List<Song>) -> Unit = { songs ->
            action(
                if (target.type == BrowseType.ALBUM) {
                    songs.map { it.copy(albumName = it.albumName ?: target.title) }
                } else {
                    songs
                },
            )
        }
        when {
            target.songs.isNotEmpty() -> stamp(target.songs)
            target.browseId == null ->
                Toast.makeText(context, context.getString(R.string.no_tracks_here), Toast.LENGTH_SHORT).show()
            else -> viewModel.collectSongs(target.browseId, target.thumbnailUrl) { result ->
                result.fold(
                    onSuccess = stamp,
                    onFailure = {
                        val message = it.message ?: context.getString(R.string.couldnt_load_tracks)
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    },
                )
            }
        }
    }

    // ---- Downloads ----
    // Two permissions, and never both on one device: writing to the shared
    // Music folder needs storage access below API 29 and none at all from
    // 29 on, where MediaStore grants an app its own rows; notifications are
    // only asked for from API 33. So the branches below are mutually exclusive
    // by SDK level, and nothing here can stack two dialogs on each other.
    var downloadPending by remember { mutableStateOf<List<Song>>(emptyList()) }
    /**
     * What the pending batch was asked for as, held alongside it for the same
     * reason: the storage-permission dialog is a round trip through another
     * process, and the release has to survive it or a whole album granted
     * permission arrives as forty loose tracks.
     */
    var downloadPendingFrom by remember { mutableStateOf<DownloadTarget?>(null) }
    val notifyPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { /* Refusing costs the progress notification, not the download. */ }
    val storagePermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        val songs = downloadPending
        val from = downloadPendingFrom
        downloadPending = emptyList()
        downloadPendingFrom = null
        when {
            songs.isEmpty() -> Unit
            granted -> {
                songs.forEach { Downloads.enqueue(context, it, from?.title) }
                if (from != null) Downloads.markRequested(from.id, songs.map { it.videoId })
            }
            // The one case where refusing is fatal: below API 29 there is no
            // other way to reach the Music folder.
            else -> Toast
                .makeText(context, context.getString(R.string.storage_required_save), Toast.LENGTH_SHORT)
                .show()
        }
    }
    val allFilesLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
    ) {
        val granted = LocalMediaRepository.hasStoragePermission(context)
        hasStoragePermission = granted
        hasAllFilesPermission = LocalMediaRepository.hasAllFilesPermission(context)
        if (granted) {
            viewModel.reloadLocalDetail("local:all")
            viewModel.loadLocalMusic()
        }
    }
    val mediaPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        hasStoragePermission = granted
        if (granted) {
            viewModel.reloadLocalDetail("local:all")
            viewModel.loadLocalMusic()
        } else {
            Toast.makeText(context, context.getString(R.string.storage_required_read), Toast.LENGTH_SHORT).show()
        }
    }
    val requestAudioPermission: () -> Unit = {
        val perm = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Manifest.permission.READ_MEDIA_AUDIO
        } else {
            Manifest.permission.READ_EXTERNAL_STORAGE
        }
        mediaPermissionLauncher.launch(perm)
    }
    val requestAllFilesAccess: () -> Unit = {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            runCatching {
                val intent = LocalMediaRepository.createAllFilesAccessIntent(context)
                allFilesLauncher.launch(intent)
            }.onFailure {
                LocalMediaRepository.requestAllFilesAccess(context)
            }
        } else {
            requestAudioPermission()
        }
    }
    val requestDefaultPermission: () -> Unit = {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            requestAllFilesAccess()
        } else {
            requestAudioPermission()
        }
    }
    // Shared by the Library tab itself and by a shelf's "Show all" page, so a
    // card opens the same way from either.
    val onLibraryItemClick: (ShelfItem) -> Unit = { item ->
        item.browseId?.let { id ->
            if (id == "local:all" && !LocalMediaRepository.hasStoragePermission(context)) {
                requestDefaultPermission()
            }
            // Left set rather than cleared: a card opened from a shelf's
            // "Show all" page stacks a detail page over it exactly as one
            // opened from the Library tab stacks over that, so back from the
            // release lands on the grid rather than skipping past it. Every
            // place that reads `libraryShowAll` alongside `detail` favours
            // `detail` while both are set — see the AnimatedContent below.
            viewModel.openDetail(
                browseId = id,
                title = item.title,
                subtitle = item.subtitle,
                thumbnailUrl = item.thumbnailUrl,
            )
        }
    }
    // Takes a list so a single tap on an album/playlist header can queue the
    // whole thing — the permission dance only needs to happen once for the
    // batch, not once per track.
    //
    // [from] is what the list *is*, when it is a release rather than a
    // selection: an album or a playlist. It is recorded whole, so the Downloads
    // page can offer the thing that was tapped back rather than the forty rows
    // it decomposed into — see [Downloads.rememberCollection]. Null for a single
    // track, which is not a release however many of them are asked for one at a
    // time.
    val startDownload: (List<Song>, DownloadTarget?) -> Unit = { requested, from ->
        val saved = Downloads.saved.value
        // Already on disk, and already queued or running: neither needs asking
        // again. What's left is what a tap on "Download" actually means.
        //
        // The release's cover is stamped onto any row that hasn't got one, as a
        // last check before the tap becomes a file.
        //
        // An album page bills its artwork once, in the header — its track rows
        // carry no thumbnail at all, see [InnertubeParser.parseResponsiveListItem]
        // — and a row that reaches [MediaTagger.artworkFor] with a null url is a
        // track saved with no cover in the file and none in [SavedSongMetadata]
        // either, so nothing downstream can draw one afterwards.
        // `MainViewModel.withArtwork` normally fills those in as a page loads and
        // covers the usual route here; this is the backstop for a list that
        // reached this function some other way, and it is worth having precisely
        // because the failure is silent and permanent — the file is written
        // without a cover, and re-downloading adopts the untagged copy rather
        // than replacing it.
        val songs = requested
            .filter { it.videoId !in saved }
            .map { song ->
                val cover = from?.thumbnailUrl
                if (song.thumbnailUrl.isNullOrBlank() && !cover.isNullOrBlank()) {
                    song.copy(thumbnailUrl = cover)
                } else {
                    song
                }
            }
        // Asked here as well as inside [Downloads.enqueue] — not instead of it.
        // Enqueue is the invariant and has to refuse whoever calls it, including
        // the storage-permission continuation below, which resumes long enough
        // after this check for the connection to have changed under it. This is
        // the one place that knows the tap was for forty tracks and can say so
        // once, rather than leaving forty identical failed rows to be read.
        val blocked = songs.isNotEmpty() && !AppSettings.downloadsAllowedNow
        if (songs.isNotEmpty() && !blocked) {
            val needsStorage = AppSettings.exportDownloads.value && DownloadStore.needsLegacyPermission() &&
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE,
                ) != PackageManager.PERMISSION_GRANTED

            // Asked for here rather than at launch because here is where it means
            // something: a download is the first thing this app does that the user
            // is expected to walk away from.
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS,
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                notifyPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
            }

            if (needsStorage) {
                downloadPending = songs
                downloadPendingFrom = from
                storagePermission.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
            } else {
                songs.forEach { Downloads.enqueue(context, it, from?.title) }
                if (from != null) Downloads.markRequested(from.id, songs.map { it.videoId })
            }
        }
        // Recorded for everything that was asked for, not just what still has to
        // be fetched: a release whose tracks are already on the device is still
        // that release, and the point of the record is to group them. Skipped
        // only when the whole batch was refused, since then there will be
        // nothing on disk for it to group.
        if (from != null && !blocked) {
            Downloads.rememberCollection(from, requested)
        }
        when {
            // The row's own icon reports a queued download, so a single tap
            // normally needs no toast — but a refused one leaves the row exactly
            // as it was, and a button that visibly does nothing is worse than a
            // long message. So this one is said whatever the count.
            blocked -> Toast.makeText(
                context,
                context.getString(R.string.wifi_only_download_refusal),
                Toast.LENGTH_LONG,
            ).show()
            requested.size > 1 -> {
                val message = if (songs.isEmpty()) {
                    context.getString(R.string.already_downloaded)
                } else {
                    context.resources.getQuantityString(
                        R.plurals.downloading_song_count,
                        songs.size,
                        songs.size,
                    )
                }
                Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
            }
        }
    }
    /**
     * One track on its own, which is never a release.
     *
     * A track reached through AutoPlay or a radio queue often has no duration
     * string at all — YouTube's watch-queue rows don't always send
     * `lengthText` — while the player itself knows exactly how long the same
     * track runs once it has loaded. Backfilled from there when it's the song
     * on screen, so downloading it isn't handed a duration of zero and
     * silently skipped for lyrics — see [LyricsTag.forTrack].
     */
    val downloadSong: (Song) -> Unit = { song ->
        val withDuration = if (song.durationMillis() <= 0L &&
            player.song?.videoId == song.videoId && player.durationMs > 0L
        ) {
            song.copy(durationText = formatDurationText(player.durationMs))
        } else {
            song
        }
        startDownload(listOf(withDuration), null)
    }

    // Content padding leaves room for the frosted bar above and the tab bar
    // (plus mini player) below, so nothing is ever trapped under the glass.
    //
    // The top is measured off the bar rather than guessed at: the bar is pinned
    // under the status bar inset, and that inset varies by device and by window,
    // so a fixed number only ever lines up on the one device it was picked on.
    // See [topBarContentPadding].
    val listPadding = PaddingValues(
        top = topBarContentPadding(),
        bottom = if (player.song != null && !playerDocked) 210.dp else 140.dp,
    )

    // What colour the page currently under the bars is. The fades either end
    // of the screen are flat colour wherever their blur has least to say, so
    // handing them the theme's background puts a black band on a page that is
    // washed in an artwork's colour instead. Off a detail page this resolves
    // to the theme's background anyway, which is exactly right there.
    val detailPalette = rememberArtworkPalette(detail?.thumbnailUrl)
    val localCollectionPalette = localCollectionArtwork
        ?.takeIf { (tab, _) -> tab == selectedTab }
        ?.second

    // One set of numbers for the cards, the page, the stories and the shared
    // picture, so they cannot disagree. Read while any of them is on screen —
    // which includes the Library tab, since the cards live at the top of it.
    // See [rememberReplayState].
    val replayOpen = showReplay || replayStory != null || showReplayShare
    val (replay, setReplayPeriod) = rememberReplayState(replayOpen)
    val replayCards = remember(replay.summary) {
        replay.summary?.takeUnless { it.isEmpty }?.cards(context).orEmpty()
    }

    // ---- The track in the player ----
    // Whatever started this track knew its title and its artwork, but rarely
    // which album or artist page it belongs to. Fill that in while the player
    // is actually up: on a tablet that is from the moment the track starts,
    // since the pane never goes down; on a phone it is when the sheet is
    // raised, so playing an album from the mini player still costs nothing.
    val playerShowing = playerDocked || showNowPlaying
    var links by remember { mutableStateOf<Song?>(null) }
    LaunchedEffect(player.song?.videoId, playerShowing) {
        links = null
        linksLoading = false
        if (!playerShowing) return@LaunchedEffect
        val current = player.song ?: return@LaunchedEffect
        // File-manager previews and local-library tracks already have their
        // metadata on device; never send their content:// or file:// identity
        // to the online track-link resolver.
        if (current.isExternalPreview || !current.localUri.isNullOrBlank() || !current.localPath.isNullOrBlank()) {
            return@LaunchedEffect
        }
        if (current.albumId != null && current.artistId != null) return@LaunchedEffect
        linksLoading = true
        links = YtMusicRepository.trackLinks(current.videoId).getOrNull()
        linksLoading = false
    }
    // Kept as one object while nothing it is made of changes: a fresh copy
    // on every recomposition here made the player see a new song each time
    // and rebuild itself whole.
    val playerSong = remember(player.song, links) { player.song?.let { current ->
        val extra = links?.takeIf { it.videoId == current.videoId }
        val enriched = if (extra != null) {
            current.copy(
                artistId = current.artistId ?: extra.artistId,
                albumId = current.albumId ?: extra.albumId,
                albumName = current.albumName ?: extra.albumName,
            )
        } else {
            current
        }
        // For local songs that never received YouTube browse IDs, synthesize
        // non-null IDs so the title/artist text in NowPlayingScreen remains
        // clickable. The onOpenAlbum/onOpenArtist callbacks use albumName and
        // artist directly and ignore the browse ID parameter, so these are
        // purely a clickability trigger.
        enriched.copy(
            albumId = enriched.albumId
                ?: enriched.albumName?.trim()?.takeIf { it.isNotBlank() }?.let { "local:album:$it" },
            artistId = enriched.artistId
                ?: enriched.artist.trim().takeIf { it.isNotBlank() }?.let { "local:artist:$it" },
        )
    } }
    // The three-dot menu snapshots the track into songActions when it's opened,
    // so a menu opened before the lookup above resolves would otherwise be
    // stuck without album/artist rows even after the ids come in. Keep it in
    // sync while it's showing this track.
    LaunchedEffect(playerSong) {
        if (playerSong != null && songActions?.videoId == playerSong.videoId) {
            songActions = playerSong
        }
    }

    // The player's whole parameter list, in one place because there are two
    // places it can be mounted: the sheet a phone raises over the page, and
    // the pane a tablet keeps beside it. [docked] is the only difference
    // between the two, and only ever one of them is in the tree.
    val nowPlaying: @Composable (Song, Boolean) -> Unit = { song, docked ->
        // The lyrics and the queue as this track knows them: what the previous
        // track left behind is dropped at once, and what arrives in the first
        // moments of a skip is held to land in one update after the skip
        // animation (see rememberHeldThroughTrackChange).
        val trackLyrics = com.music.bitchord.ui.player.rememberHeldThroughTrackChange(
            com.music.bitchord.ui.player.freshForTrack(lyrics, song.videoId, stale = null),
            song.videoId,
        )
        val trackLyricsSource = com.music.bitchord.ui.player.rememberHeldThroughTrackChange(
            com.music.bitchord.ui.player.freshForTrack(lyricsSource, song.videoId, stale = null),
            song.videoId,
        )
        val trackLyricsChecked = com.music.bitchord.ui.player.rememberHeldThroughTrackChange(
            com.music.bitchord.ui.player.freshForTrack(lyricsChecked, song.videoId, stale = false),
            song.videoId,
        )
        val trackQueue = com.music.bitchord.ui.player.rememberHeldThroughTrackChange(player.queue, song.videoId)
        val displayedSong = remember(song, activeRadioSeed) {
            activeRadioSeed
                ?.takeIf { (videoId, _) -> song.radioName == null && videoId == song.videoId }
                ?.let { (_, name) -> song.copy(radioName = name) }
                ?: song
        }
        com.music.bitchord.ui.components.GlassWindowScope(menus = playerGlassMenus) {
        com.music.bitchord.ui.components.HeatDetailsHost(root = false)
        com.music.bitchord.ui.components.SpeakerWarningHost(
            root = false,
            active = showNowPlaying && !playerDocked,
            onConfirmPlay = { controller?.play() },
        )
        NowPlayingScreen(
            song = displayedSong,
            onMenuAnchor = { playerMenuAnchor = it },
            playerHaze = playerHazeState,
            windowWidth = windowWidth,
            twoColumnLayout = playerLayout == com.music.bitchord.ui.player.PlayerLayout.TWO_COLUMN,
            landscapeSplitLayout = playerLayout == com.music.bitchord.ui.player.PlayerLayout.LANDSCAPE_SPLIT,
            isPlaying = player.isPlaying,
            openLyricsPending = pendingOpenLyrics,
            onOpenLyricsConsumed = { pendingOpenLyrics = false },
            isLoading = player.isLoading,
            positionMs = player.position.positionMs,
            durationMs = player.durationMs,
            isAudioVersion = convertedAudioId == song.videoId,
            audioVersionSwitching = switchingAudioVersion,
            qualityUpgraded = player.isQualityUpgraded,
            onToggleAudioVersion = audioVersion@{
                val c = controller ?: return@audioVersion
                val index = c.currentMediaItemIndex
                if (index !in 0 until c.mediaItemCount) return@audioVersion
                val original = convertedFromVideo
                if (original != null && convertedAudioId == song.videoId) {
                    val position = c.currentPosition
                    val wasPlaying = c.isPlaying
                    c.replaceMediaItem(index, original.toMediaItem())
                    c.seekTo(index, position)
                    if (wasPlaying) c.play()
                    convertedFromVideo = null
                    convertedAudioId = null
                    return@audioVersion
                }
                if (!song.isVideo || switchingAudioVersion) return@audioVersion
                scope.launch {
                    switchingAudioVersion = true
                    TrackLog.d("Player", "audio switch requested for '${song.title}'", song.videoId)
                    val audio = runCatching { YtMusicRepository.resolveAudio(song) }.getOrNull()
                    switchingAudioVersion = false
                    // A match can be absent or the listener may have skipped
                    // while it was being found. Neither should change a queue.
                    if (audio == null || audio.videoId == song.videoId) {
                        TrackLog.w("Player", "audio switch found no distinct official song", song.videoId)
                        return@launch
                    }
                    if (c.currentMediaItemIndex != index || c.currentMediaItem?.mediaId != song.videoId) {
                        TrackLog.d("Player", "audio switch discarded; listener changed track", song.videoId)
                        return@launch
                    }
                    val position = c.currentPosition
                    val wasPlaying = c.isPlaying
                    convertedFromVideo = song
                    convertedAudioId = audio.videoId
                    TrackLog.d("Player", "audio switch applying '${audio.title}' (${audio.videoId})", song.videoId)
                    c.replaceMediaItem(index, audio.copy(isVideoOrigin = true).toMediaItem())
                    c.seekTo(index, position)
                    if (wasPlaying) c.play()
                }
            },
            onPlayPause = {
                controller?.let { if (it.isPlaying) it.pause() else it.play() }
            },
            onNext = { controller?.seekToNextMediaItem() },
            onPrevious = { controller?.seekToPrevious() },
            onSeekFraction = { fraction ->
                controller?.let { player ->
                    // Read at the moment of the seek, not from the
                    // polled snapshot the screen draws with: a track
                    // change updates the current item before it updates
                    // the duration, so a fraction dropped seconds after
                    // a transition would otherwise be scaled by the
                    // previous song's length.
                    val duration = player.duration.takeIf { it > 0 }
                        ?: player.currentMediaItem?.toSong()?.durationMillis()
                        ?: playerSong?.durationMillis()
                        ?: 0L
                    if (duration > 0) {
                        player.seekTo(
                            (fraction * duration).toLong()
                                .coerceIn(0L, (duration - SEEK_END_GUARD_MS).coerceAtLeast(0L)),
                        )
                    }
                }
            },
            onSeek = { target ->
                controller?.let { player ->
                    // Clamped here rather than at each caller because
                    // not every caller can clamp. The scrubber's target
                    // is a fraction of the duration and cannot overrun,
                    // but a tapped lyric line seeks to a timestamp from
                    // whichever transcription matched on title, artist
                    // and duration — and a match against a slightly
                    // longer master puts every line late, so a tap near
                    // the end asks for a position past the end of this
                    // stream. Media3 answers that by clamping to the
                    // final millisecond, which ends the track and starts
                    // the next one: tapping the last line of a song
                    // skipped it.
                    val duration = player.duration
                    player.seekTo(
                        if (duration > 0) {
                            target.coerceIn(0L, (duration - SEEK_END_GUARD_MS).coerceAtLeast(0L))
                        } else {
                            target.coerceAtLeast(0L)
                        },
                    )
                }
            },
            queue = trackQueue,
            queueIndex = player.queueIndex,
            hasPrevious = player.hasPrevious,
            hasNext = player.hasNext,
            repeatMode = player.repeatMode,
            shuffleEnabled = shuffleEnabled,
            autoplayEnabled = autoplay,
            signedIn = signedIn,
            likeStatus = likeStatuses[song.videoId] ?: LikeStatus.INDIFFERENT,
            onToggleLike = { viewModel.toggleLike(song.videoId) },
            onToggleShuffle = { controller?.let { it2 -> QueueShuffle.toggle(it2); AppSettings.setShuffleEnabled(QueueShuffle.enabled.value) } },
            onCycleRepeat = {
                controller?.let {
                    val next = when (it.repeatMode) {
                        Player.REPEAT_MODE_OFF -> Player.REPEAT_MODE_ALL
                        Player.REPEAT_MODE_ALL -> Player.REPEAT_MODE_ONE
                        else -> Player.REPEAT_MODE_OFF
                    }
                    // Persist the new repeat mode so it survives app restarts.
                    AppSettings.setRepeatMode(next)
                    // Nothing else to do here: PlaybackService watches the
                    // repeat mode itself and takes AutoPlay's tracks out of
                    // the queue for the duration of repeat-all — and, unlike
                    // this screen, is still around to put them back when the
                    // loop ends.
                    it.repeatMode = next
                }
            },
            onToggleAutoplay = {
                // PlaybackService owns the setting and queue extension so
                // this path and the notification use exactly one loader.
                controller?.toggleAutoplay()
            },
            onJumpTo = { controller?.seekToDefaultPosition(it) },
            onRemoveFromQueue = { controller?.removeMediaItem(it) },
            onMoveInQueue = { from, to -> controller?.moveMediaItem(from, to) },
            // The enriched copy, not player.song — otherwise the menu
            // hides the album and artist rows even once their browse
            // ids have been resolved.
            onOpenMenu = {
                menuFromPlayer = true
                songActions = song
            },
            onQuickAddToPlaylist = { playlistTarget = song },
            onQuickPlaybackTuning = { showPlaybackTuning = true },
            onQuickMenuAction = { action ->
                when (action) {
                    PlayerQuickAction.ALBUM -> {
                        val albumName = song.albumName?.trim().orEmpty()
                        if (albumName.isNotBlank()) {
                            openLocalAlbum(albumName, song.thumbnailUrl)
                        } else {
                            Toast.makeText(context, context.getString(R.string.no_album_information), Toast.LENGTH_SHORT).show()
                        }
                    }
                    PlayerQuickAction.ARTIST -> {
                        val artists = com.music.bitchord.feature.artistimage.util.ArtistSplitter.split(song.artist)
                        if (artists.size > 1) {
                            menuFromPlayer = true
                            songActions = song
                        } else {
                            val artistName = (artists.firstOrNull() ?: song.artist).trim()
                            if (artistName.isNotBlank()) {
                                openLocalArtist(artistName, null)
                            } else {
                                Toast.makeText(context, context.getString(R.string.no_artist_information), Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                    PlayerQuickAction.FOLDER -> {
                        val folderPath = song.localPath?.substringBeforeLast('/')?.trim().orEmpty()
                        if (folderPath.isNotBlank()) {
                            openLocalFolder(folderPath)
                        } else {
                            Toast.makeText(context, context.getString(R.string.streamed_song_no_file), Toast.LENGTH_SHORT).show()
                        }
                    }
                    PlayerQuickAction.EQUALIZER -> openEqualizer()
                    PlayerQuickAction.SHARE_FILE -> {
                        if (song.localUri != null || song.localPath != null) {
                            LocalSongActionsHelper.shareSong(context, song)
                        } else {
                            menuFromPlayer = true
                            songActions = song
                        }
                    }
                    PlayerQuickAction.TAG_EDITOR,
                    PlayerQuickAction.EDIT_LYRICS,
                    PlayerQuickAction.DETAILS,
                    PlayerQuickAction.SHARE_SONG -> {
                        pendingPlayerQuickAction = action
                        menuFromPlayer = true
                        songActions = song
                    }
                    else -> {
                        menuFromPlayer = true
                        songActions = song
                    }
                }
            },
            onLoadSavedQueue = { savedQueue ->
                controller?.let { mediaController ->
                    val wasPlayRequested = mediaController.playWhenReady
                    mediaController.setMediaItems(
                        savedQueue.songs.map { it.toMediaItem() },
                        savedQueue.currentIndex.coerceIn(savedQueue.songs.indices),
                        savedQueue.positionMs,
                    )
                    mediaController.prepare()
                    if (wasPlayRequested) mediaController.play() else mediaController.pause()
                }
            },
            onOpenPlaylists = {
                closePlayerSheetIfOpen()
                showSettings = false
                showReplay = false
                viewModel.clearDetail()
                libraryFilterRequest = LibraryFilter.PLAYLISTS
                selectedTab = TAB_LIBRARY
            },
            onOpenSearch = {
                closePlayerSheetIfOpen()
                showSettings = false
                showReplay = false
                viewModel.clearDetail()
                selectedTab = TAB_SEARCH
                searchFocusTrigger++
            },
            onOpenAlbum = { _ ->
                val albumName = song.albumName?.trim().orEmpty()
                if (albumName.isNotBlank()) {
                    openLocalAlbum(albumName, song.thumbnailUrl)
                } else {
                    Toast.makeText(context, context.getString(R.string.no_album_information), Toast.LENGTH_SHORT).show()
                }
            },
            onOpenArtist = { _ ->
                val artists = com.music.bitchord.feature.artistimage.util.ArtistSplitter.split(song.artist)
                if (artists.size > 1) {
                    menuFromPlayer = true
                    songActions = song
                } else {
                    val artistName = (artists.firstOrNull() ?: song.artist).trim()
                    if (artistName.isNotBlank()) {
                        openLocalArtist(artistName, null)
                    } else {
                        Toast.makeText(context, context.getString(R.string.no_artist_information), Toast.LENGTH_SHORT).show()
                    }
                }
            },
            lyrics = trackLyrics,
            lyricsSource = trackLyricsSource,
            lyricsUnavailable = trackLyricsChecked && trackLyrics.isNullOrEmpty(),
            docked = docked,
            onClearQueue = {
                // Keep what's playing; drop everything queued after it.
                controller?.let { c ->
                    if (c.mediaItemCount > c.currentMediaItemIndex + 1) {
                        c.removeMediaItems(c.currentMediaItemIndex + 1, c.mediaItemCount)
                    }
                }
            },
        )
        }
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        // A pushed album/artist/playlist page replaces the tab content but
        // leaves the tab bar and mini player in place.
        // Replay's three layers unwind in the order they were opened. Ahead of
        // every other handler because they are drawn over everything else.
        BackHandler(enabled = showReplayShare) { showReplayShare = false }
        BackHandler(enabled = replayStory != null && !showReplayShare) { replayStory = null }
        BackHandler(
            enabled = showReplay && !showSettings && replayStory == null && !showReplayShare,
        ) {
            showReplay = false
        }
        BackHandler(
            enabled = detail != null,
        ) { viewModel.closeDetail() }
        // One back step out of Settings returns to the tab it was opened from.
        BackHandler(enabled = showSettings && detail == null) {
            showSettings = false
        }
        // Top-level back: undo the last tab change; with no tab before the
        // current one, hand the app to the background the way a launcher leave
        // does (playback and its notification keep running). This used to snap
        // to the Songs tab, so a back gesture from the top level of Library,
        // Folders or any other collection read as "switch the tab" instead of
        // "go back" — and indeed switched to Songs on an edge swipe.
        BackHandler(
            enabled = detail == null && !showSettings && !showReplay &&
                replayStory == null && !showReplayShare &&
                !showListenBrainzLogin && !showLastfmLogin,
        ) {
            val target = if (tabHistory.size > 1) {
                tabHistory.removeAt(tabHistory.lastIndex)
                tabHistory.lastOrNull()
            } else {
                null
            }
            if (target != null && target != selectedTab) {
                if (target != TAB_SEARCH) searchFocusTrigger = 0
                viewModel.clearDetail()
                selectedTab = target
            } else {
                (context as Activity).moveTaskToBack(true)
            }
        }
        BackHandler(enabled = showListenBrainzLogin) { showListenBrainzLogin = false }
        BackHandler(enabled = showLastfmLogin) { showLastfmLogin = false }

        // On a tablet the page and the player stand side by side rather than
        // one over the other: everything a phone stacks in a single column —
        // the feed, the frosted bars, the tab row — becomes the left half of
        // a row, and the player is the right. Off a tablet the row has the
        // one child it always had and changes nothing.
        val pageStateHolder = androidx.compose.runtime.saveable.rememberSaveableStateHolder()
        // Leaving the page ends a selection, the way back does.
        LaunchedEffect(selectedTab, detail?.browseId, showSettings, showReplay) { songSelection.clear() }
        CompositionLocalProvider(
            LocalEditLyricsAction provides openLyricsEditor,
            LocalSongSelection provides songSelection,
            com.music.bitchord.ui.screens.equalizer.LocalOpenEqualizer provides openEqualizer,
            com.music.bitchord.ui.screens.equalizer.components.LocalSkipToNext provides { controller?.seekToNextMediaItem() },
        ) {
        // The divider between the page and a docked player: where it was left,
        // and, while a finger is on it, how far it has been pulled. A drag does
        // not lay either side out again: both are held at their widths and
        // stretched to the new ones, blurred, and laid out once on release.
        val dockedPageFraction by AppSettings.dockedPageFraction.collectAsStateWithLifecycle()
        val dockPaneWidth = dockedPlayerWidth(windowWidth, dockedPageFraction)
        val dividerDrag = remember { mutableStateOf<Float?>(null) }
        val dividerBlur = remember { androidx.compose.animation.core.Animatable(0f) }
        val dockDensity = LocalDensity.current
        val dockGapPx = with(dockDensity) { com.music.bitchord.ui.player.DOCK_DIVIDER_GAP.toPx() }
        val dockWindowPx = with(dockDensity) { windowWidth.toPx() }
        val dockPanePx = with(dockDensity) { dockPaneWidth.toPx() }
        val dockPagePx = dockWindowPx - dockGapPx - dockPanePx
        val dockPageMinPx = with(dockDensity) { DOCKED_PAGE_MIN_WIDTH_FOR_DIVIDER.toPx() }
        val dockPaneMinPx = with(dockDensity) { DOCKED_PANE_MIN_WIDTH_FOR_DIVIDER.toPx() }
        fun draggedPagePx(): Float = (dockPagePx + (dividerDrag.value ?: 0f))
            .coerceIn(dockPageMinPx, (dockWindowPx - dockGapPx - dockPaneMinPx).coerceAtLeast(dockPageMinPx))
        val dockCorner = 28.dp
        val dockGapColor = MaterialTheme.colorScheme.background.let {
            if (darkTheme) androidx.compose.ui.graphics.lerp(it, Color.Black, 0.4f)
            else androidx.compose.ui.graphics.lerp(it, MaterialTheme.colorScheme.onBackground, 0.08f)
        }
        Box(Modifier.fillMaxSize().then(if (playerDocked) Modifier.background(dockGapColor) else Modifier)) {
        Row(Modifier.fillMaxSize()) {
            Box(
                Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .then(
                        if (playerDocked) {
                            Modifier.dockedPaneLayer(
                                shape = RoundedCornerShape(topEnd = dockCorner, bottomEnd = dockCorner),
                                scaleX = { if (dividerDrag.value == null) 1f else draggedPagePx() / dockPagePx },
                                originX = 0f,
                                blur = { dividerBlur.value },
                            )
                        } else {
                            Modifier
                        },
                    ),
            ) {
                // One page's content, for the page [key] names: a tab ("tab:N"),
                // an opened release, Settings or Replay.
                val pageBody: @Composable (String) -> Unit = { key ->
                    // Each tab/page keeps its saved state (scroll position, opened
                    // playlist, filter…) while another one is showing, so coming
                    // back to a tab lands where it was left.
                    pageStateHolder.SaveableStateProvider(key) {
                    val onCollectionNavigationChanged: (Boolean, (() -> Unit)?) -> Unit = remember(key) {
                        { isOpen, backHandler ->
                            val routeKey = key.toString()
                            if (isOpen && backHandler != null) {
                                collectionBackHandlers[routeKey] = backHandler
                            } else {
                                collectionBackHandlers.remove(routeKey)
                            }
                        }
                    }
                    val live = detailStack.lastOrNull()?.takeIf {
                        it.browseId == key && key != "settings" && key != "replay"
                    }
                    // Held for the same reason, one step further on: a popped
                    // page is off the stack before it has finished animating
                    // out, so `live` goes null under it and it would spend its
                    // exit drawing whatever is underneath instead of itself.
                    // Per slot, since each is remembered against its own key.
                    val held = remember(key) { mutableStateOf(live) }
                    if (live != null) held.value = live
                    val page = held.value
                    if (key == "replay") {
                        ReplayScreen(
                            state = replay,
                            holder = "",
                            onPeriodChange = setReplayPeriod,
                            onOpenStory = { replayStory = it },
                            onPlaySong = { replaySong ->
                                val matched = localSongs.firstOrNull { it.videoId == replaySong.videoId }
                                    ?: localSongs.firstOrNull { local ->
                                        local.title.equals(replaySong.title, ignoreCase = true) &&
                                        (replaySong.artist.isBlank() || local.artist.equals(replaySong.artist, ignoreCase = true))
                                    }
                                    ?: replaySong.takeIf { it.localUri != null || !it.localPath.isNullOrBlank() }
                                if (matched != null) {
                                    play(listOf(matched), 0)
                                } else {
                                    Toast.makeText(context, context.getString(R.string.couldnt_find, replaySong.title), Toast.LENGTH_SHORT).show()
                                }
                            },
                            onOpenArtist = { _, name ->
                                openLocalArtist(name, null)
                            },
                            onOpenAlbum = { _, title, _, art ->
                                openLocalAlbum(title, art)
                            },
                            onShare = {
                                replaySharePage = null
                                showReplayShare = true
                            },
                            contentPadding = listPadding,
                            listState = replayListState,
                        )
                    } else if (key == "settings") {
                        SettingsScreen(
                            windowWidth = windowWidth,
                            windowHeight = windowHeight,
                            onOpenReplay = {
                                showSettings = false
                                showReplay = true
                            },
                            onLyricsSources = { showLyricsSources = true },
                            onAppLanguage = { showAppLanguage = true },
                            onPreloadArtworkNow = { viewModel.preloadLocalArtwork() },
                            onPlayCueSheet = { cueSongs -> play(cueSongs, 0) },
                            contentPadding = listPadding,
                            onTitleScrolledAway = { settingsTitleAway = it },
                        )
                    } else if (page != null && page.browseId.isDeviceFolder()) {
                        // Local Music and Downloads — both the tabbed Songs / Artists /
                        // Albums view. Two folders of tracks already on the device, so
                        // there is nothing to tell them apart on screen beyond what is
                        // in them and what to say when that is nothing.
                        //
                        // A single downloaded playlist is not one of these: it has one
                        // running order and nothing to tab through, so it falls to the
                        // release page below.
                        val localState = page.songs
                        val localSongs = (localState as? com.music.bitchord.data.model.UiState.Success)
                            ?.data.orEmpty()
                        // Only the Downloads folder has releases behind it: Local
                        // Music is files this app never asked for, so there is
                        // nothing on record about how they were grouped. Keyed on
                        // the record as well as the list, so downloading an album
                        // while its folder is open adds the folder rather than
                        // waiting for the page to be reopened.
                        val downloadCollections = remember(localSongs, savedCollections) {
                            if (page.browseId == "local:downloads") {
                                Downloads.collectionsAmong(localSongs)
                            } else {
                                emptyList()
                            }
                        }
                        LocalMusicScreen(
                            songs = localSongs,
                            collections = downloadCollections,
                            isDownloads = page.browseId == "local:downloads",
                            currentSong = player.song,
                            isPlaying = player.isPlaying,
                            playbackPositionMs = player.position.positionMs,
                            playbackDurationMs = player.durationMs,
                            onLyricsEditorPlaybackToggle = { target ->
                                val active = player.song
                                val sameTrack = active?.videoId == target.videoId ||
                                    (active?.localUri != null && active.localUri == target.localUri)
                                controller?.let { c ->
                                    if (sameTrack) {
                                        if (c.isPlaying) c.pause() else c.play()
                                    } else {
                                        play(listOf(target), 0)
                                    }
                                }
                            },
                            onLyricsEditorSeek = { target -> controller?.seekTo(target) },
                            onLyricsEditorPrevious = { controller?.seekToPrevious() },
                            onLyricsEditorNext = { controller?.seekToNextMediaItem() },
                            isRefreshing = isRefreshingLocalMusic,
                            onRefresh = {
                                if (page.browseId == "local:downloads") {
                                    viewModel.reloadLocalDetail("local:downloads", isPullToRefresh = true)
                                } else if (page.browseId == "local:all") {
                                    viewModel.reloadLocalDetail("local:all", isPullToRefresh = true)
                                }
                                viewModel.loadLocalMusic(isPullToRefresh = true)
                            },
                            onDeleteDownloads = { selected ->
                                scope.launch {
                                    selected.forEach { song -> Downloads.delete(context, song.videoId) }
                                }
                            },
                            onSongClick = play,
                            onSongLongPress = openSongMenu,
                            onSongSwipe = onSongSwipe,
                            onShuffle = { songs ->
                                QueueShuffle.enableForNextQueue()
                                play(songs, songs.indices.random())
                            },
                            onShuffleArtist = { songs ->
                                QueueShuffle.enableForNextQueue(preserveOrder = true)
                                play(songs, 0)
                            },
                            emptyMessage = (localState as? com.music.bitchord.data.model.UiState.Error)
                                ?.message,
                            // An album or artist here is a grouping of rows rather than
                            // a page, so the menu is handed the rows themselves — there
                            // is no id anything could be fetched with.
                            onCollectionLongPress = { label, grouped ->
                                // An artist grouping is never one of these — only a
                                // release downloaded whole has a record to match,
                                // which is exactly the distinction `asked` draws in
                                // `albumEntries`.
                                val downloadId = downloadCollections.firstOrNull {
                                    it.title == label && it.songs == grouped
                                }?.id
                                browseActions = BrowseTarget(
                                    browseId = null,
                                    title = label,
                                    subtitle = grouped.firstOrNull()?.artist.orEmpty()
                                        .takeUnless { it == label }
                                        .orEmpty(),
                                    thumbnailUrl = grouped.firstOrNull()?.thumbnailUrl,
                                    songs = grouped,
                                    downloadId = downloadId,
                                )
                            },
                            onSongTagsOrLyricsSaved = { viewModel.reloadLyrics(it) },
                            contentPadding = listPadding,
                            showTabRow = true,
                            onArtworkPaletteChanged = onLocalArtworkPaletteChanged,
                            onCollectionNavigationChanged = onCollectionNavigationChanged,
                        )
                    } else if (page != null) {
                        val withAlbum: (Song) -> Song = { song ->
                            if (page.type == BrowseType.ALBUM) {
                                song.copy(albumName = song.albumName ?: page.title)
                            } else {
                                song
                            }
                        }
                        val pageSongs = (page.songs as? com.music.bitchord.data.model.UiState.Success)
                            ?.data.orEmpty()
                        DrillDownSongList(
                            label = page.title,
                            artworkUrl = page.thumbnailUrl,
                            songs = pageSongs,
                            isArtist = page.type == BrowseType.ARTIST,
                            currentSong = player.song,
                            isPlaying = player.isPlaying,
                            onSongClick = play,
                            onSongLongPress = { openSongMenu(withAlbum(it)) },
                            onSongMore = { openSongMenu(withAlbum(it)) },
                            onSongSwipe = onSongSwipe,
                            onShuffle = { songs ->
                                QueueShuffle.enableForNextQueue()
                                play(songs, songs.indices.random())
                            },
                            onMore = {
                                browseActions = BrowseTarget(
                                    browseId = page.browseId,
                                    title = page.title,
                                    subtitle = page.subtitle,
                                    thumbnailUrl = page.thumbnailUrl,
                                    type = page.type,
                                    songs = pageSongs.map(withAlbum),
                                    fromCard = false,
                                    downloadId = downloadIdFor(page.browseId),
                                )
                            },
                            onBack = { viewModel.closeDetail() },
                            contentPadding = listPadding,
                        )
                    } else when (key.removePrefix(TAB_KEY).toIntOrNull() ?: selectedTab) {
                        TAB_SONGS -> if (!hasStoragePermission) {
                            Box(modifier = Modifier.fillMaxSize().padding(listPadding), contentAlignment = Alignment.Center) {
                                LocalPermissionCard(
                                    onRequestPermission = requestDefaultPermission,
                                    onFallbackPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) requestAudioPermission else null,
                                )
                            }
                        } else {
                            LocalMusicScreen(
                                songs = localSongs,
                                collections = emptyList(),
                                isDownloads = false,
                                currentSong = player.song,
                                isPlaying = player.isPlaying,
                                isRefreshing = isRefreshingLocalMusic,
                                onRefresh = { viewModel.loadLocalMusic(isPullToRefresh = true) },
                                onSongClick = play,
                                onSongLongPress = openSongMenu,
                                onSongSwipe = onSongSwipe,
                                onShuffle = { songs ->
                                    QueueShuffle.enableForNextQueue()
                                    play(songs, songs.indices.random())
                                },
                                emptyMessage = localEmptyMessage,
                                onCollectionLongPress = { label, grouped ->
                                    browseActions = BrowseTarget(
                                        browseId = null,
                                        title = label,
                                        subtitle = grouped.firstOrNull()?.artist.orEmpty()
                                            .takeUnless { it == label }
                                            .orEmpty(),
                                        thumbnailUrl = grouped.firstOrNull()?.thumbnailUrl,
                                        songs = grouped,
                                        downloadId = null,
                                    )
                                },
                                contentPadding = listPadding,
                                initialTab = LOCAL_TAB_SONGS,
                                showTabRow = false,
                                onArtworkPaletteChanged = onLocalArtworkPaletteChanged,
                                onPlayNext = playNext,
                                onAddToQueue = addToQueue,
                                onGoToFolder = openLocalFolder,
                                onDeleteSong = { viewModel.loadLocalMusic() },
                                onSongTagsOrLyricsSaved = { viewModel.reloadLyrics(it) },
                                onCollectionNavigationChanged = onCollectionNavigationChanged,
                            )
                        }
                        TAB_ALBUMS -> if (!hasStoragePermission) {
                            Box(modifier = Modifier.fillMaxSize().padding(listPadding), contentAlignment = Alignment.Center) {
                                LocalPermissionCard(
                                    onRequestPermission = requestDefaultPermission,
                                    onFallbackPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) requestAudioPermission else null,
                                )
                            }
                        } else {
                            LocalMusicScreen(
                                songs = localSongs,
                                collections = emptyList(),
                                isDownloads = false,
                                currentSong = player.song,
                                isPlaying = player.isPlaying,
                                isRefreshing = isRefreshingLocalMusic,
                                onRefresh = { viewModel.loadLocalMusic(isPullToRefresh = true) },
                                onSongClick = play,
                                onSongLongPress = openSongMenu,
                                onSongSwipe = onSongSwipe,
                                onShuffle = { songs ->
                                    QueueShuffle.enableForNextQueue()
                                    play(songs, songs.indices.random())
                                },
                                emptyMessage = localEmptyMessage,
                                onCollectionLongPress = { label, grouped ->
                                    browseActions = BrowseTarget(
                                        browseId = null,
                                        title = label,
                                        subtitle = grouped.firstOrNull()?.artist.orEmpty()
                                            .takeUnless { it == label }
                                            .orEmpty(),
                                        thumbnailUrl = grouped.firstOrNull()?.thumbnailUrl,
                                        songs = grouped,
                                        downloadId = null,
                                    )
                                },
                                contentPadding = listPadding,
                                initialTab = LOCAL_TAB_ALBUMS,
                                showTabRow = false,
                                onArtworkPaletteChanged = onLocalArtworkPaletteChanged,
                                initialDrillDownLabel = targetAlbumDrillDown,
                                onDrillDownDismiss = { targetAlbumDrillDown = null },
                                onPlayNext = playNext,
                                onAddToQueue = addToQueue,
                                onGoToFolder = openLocalFolder,
                                onDeleteSong = { viewModel.loadLocalMusic() },
                                onSongTagsOrLyricsSaved = { viewModel.reloadLyrics(it) },
                                onCollectionNavigationChanged = onCollectionNavigationChanged,
                            )
                        }
                        TAB_ARTISTS -> if (!hasStoragePermission) {
                            Box(modifier = Modifier.fillMaxSize().padding(listPadding), contentAlignment = Alignment.Center) {
                                LocalPermissionCard(
                                    onRequestPermission = requestDefaultPermission,
                                    onFallbackPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) requestAudioPermission else null,
                                )
                            }
                        } else {
                            LocalMusicScreen(
                                songs = localSongs,
                                collections = emptyList(),
                                isDownloads = false,
                                currentSong = player.song,
                                isPlaying = player.isPlaying,
                                isRefreshing = isRefreshingLocalMusic,
                                onRefresh = { viewModel.loadLocalMusic(isPullToRefresh = true) },
                                onSongClick = play,
                                onSongLongPress = openSongMenu,
                                onSongSwipe = onSongSwipe,
                                onShuffle = { songs ->
                                    QueueShuffle.enableForNextQueue()
                                    play(songs, songs.indices.random())
                                },
                                emptyMessage = localEmptyMessage,
                                onCollectionLongPress = { label, grouped ->
                                    browseActions = BrowseTarget(
                                        browseId = null,
                                        title = label,
                                        subtitle = grouped.firstOrNull()?.artist.orEmpty()
                                            .takeUnless { it == label }
                                            .orEmpty(),
                                        thumbnailUrl = grouped.firstOrNull()?.thumbnailUrl,
                                        songs = grouped,
                                        downloadId = null,
                                    )
                                },
                                contentPadding = listPadding,
                                initialTab = LOCAL_TAB_ARTISTS,
                                showTabRow = false,
                                onArtworkPaletteChanged = onLocalArtworkPaletteChanged,
                                initialDrillDownLabel = targetArtistDrillDown,
                                onDrillDownDismiss = { targetArtistDrillDown = null },
                                onPlayNext = playNext,
                                onAddToQueue = addToQueue,
                                onGoToFolder = openLocalFolder,
                                onDeleteSong = { viewModel.loadLocalMusic() },
                                onSongTagsOrLyricsSaved = { viewModel.reloadLyrics(it) },
                                onCollectionNavigationChanged = onCollectionNavigationChanged,
                            )
                        }
                        TAB_ALBUM_ARTISTS -> if (!hasStoragePermission) {
                            Box(modifier = Modifier.fillMaxSize().padding(listPadding), contentAlignment = Alignment.Center) {
                                LocalPermissionCard(
                                    onRequestPermission = requestDefaultPermission,
                                    onFallbackPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) requestAudioPermission else null,
                                )
                            }
                        } else {
                            LocalMusicScreen(
                                songs = localSongs,
                                collections = emptyList(),
                                isDownloads = false,
                                currentSong = player.song,
                                isPlaying = player.isPlaying,
                                isRefreshing = isRefreshingLocalMusic,
                                onRefresh = { viewModel.loadLocalMusic(isPullToRefresh = true) },
                                onSongClick = play,
                                onSongLongPress = openSongMenu,
                                onSongSwipe = onSongSwipe,
                                onShuffle = { songs ->
                                    QueueShuffle.enableForNextQueue()
                                    play(songs, songs.indices.random())
                                },
                                emptyMessage = localEmptyMessage,
                                onCollectionLongPress = { label, grouped ->
                                    browseActions = BrowseTarget(
                                        browseId = null,
                                        title = label,
                                        subtitle = grouped.firstOrNull()?.artist.orEmpty()
                                            .takeUnless { it == label }
                                            .orEmpty(),
                                        thumbnailUrl = grouped.firstOrNull()?.thumbnailUrl,
                                        songs = grouped,
                                        downloadId = null,
                                    )
                                },
                                contentPadding = listPadding,
                                initialTab = LOCAL_TAB_ALBUM_ARTISTS,
                                showTabRow = false,
                                onArtworkPaletteChanged = onLocalArtworkPaletteChanged,
                                onPlayNext = playNext,
                                onAddToQueue = addToQueue,
                                onGoToFolder = openLocalFolder,
                                onDeleteSong = { viewModel.loadLocalMusic() },
                                onSongTagsOrLyricsSaved = { viewModel.reloadLyrics(it) },
                                onCollectionNavigationChanged = onCollectionNavigationChanged,
                            )
                        }
                        TAB_HOME -> if (!hasStoragePermission) {
                            Box(modifier = Modifier.fillMaxSize().padding(listPadding), contentAlignment = Alignment.Center) {
                                LocalPermissionCard(
                                    onRequestPermission = requestDefaultPermission,
                                    onFallbackPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) requestAudioPermission else null,
                                )
                            }
                        } else {
                            com.music.bitchord.feature.home.ui.HomeScreen(
                                songs = localSongs,
                                currentSong = player.song,
                                isPlaying = player.isPlaying,
                                onPlay = play,
                                onShufflePlay = { list ->
                                    if (list.isNotEmpty()) {
                                        QueueShuffle.enableForNextQueue()
                                        play(list, list.indices.random())
                                    }
                                },
                                onOpenAlbum = { album, art -> openLocalAlbum(album, art) },
                                onOpenArtist = { artist -> openLocalArtist(artist, null) },
                                onOpenPlaylist = { id ->
                                    libraryPlaylistRequest = id ?: LIBRARY_FAVORITES_REQUEST
                                    selectedTab = TAB_LIBRARY
                                },
                                onOpenReplay = { showReplay = true },
                                onShowAllRecent = {
                                    libraryFilterRequest = LibraryFilter.RECENTLY_PLAYED
                                    selectedTab = TAB_LIBRARY
                                },
                                contentPadding = listPadding,
                                isRefreshing = isRefreshingLocalMusic,
                                onRefresh = { viewModel.loadLocalMusic(isPullToRefresh = true) },
                                songsLoaded = localSongsLoaded,
                                listState = homeListState,
                            )
                        }
                        TAB_LIBRARY -> if (!hasStoragePermission) {
                            Box(modifier = Modifier.fillMaxSize().padding(listPadding), contentAlignment = Alignment.Center) {
                                LocalPermissionCard(
                                    onRequestPermission = requestDefaultPermission,
                                    onFallbackPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) requestAudioPermission else null,
                                )
                            }
                        } else {
                            LibraryScreen(
                                songs = localSongs,
                                currentSong = player.song,
                                isPlaying = player.isPlaying,
                                onSongClick = play,
                                onSongLongPress = openSongMenu,
                                onSongSwipe = onSongSwipe,
                                onShuffle = { songs ->
                                    QueueShuffle.enableForNextQueue()
                                    play(songs, songs.indices.random())
                                },
                                contentPadding = listPadding,
                                onPlayNext = playNext,
                                onAddToQueue = addToQueue,
                                onGoToAlbum = { album, art -> openLocalAlbum(album, art) },
                                onGoToArtist = { artist -> openLocalArtist(artist, null) },
                                onGoToFolder = openLocalFolder,
                                onOpenTagEditor = { song ->
                                    pendingPlayerQuickAction = PlayerQuickAction.TAG_EDITOR
                                    menuFromPlayer = false
                                    songActions = song
                                },
                                onOpenDetails = { song ->
                                    pendingPlayerQuickAction = PlayerQuickAction.DETAILS
                                    menuFromPlayer = false
                                    songActions = song
                                },
                                onDeleteSong = { viewModel.loadLocalMusic() },
                                onSongTagsOrLyricsSaved = { viewModel.reloadLyrics(it) },
                                initialFilterRequest = libraryFilterRequest,
                                onInitialFilterApplied = { libraryFilterRequest = null },
                                openPlaylistRequest = libraryPlaylistRequest,
                                onPlaylistRequestApplied = { libraryPlaylistRequest = null },
                                onArtworkPaletteChanged = onLocalArtworkPaletteChanged,
                                onCollectionNavigationChanged = onCollectionNavigationChanged,
                                resetToTopSignal = libraryResetSignal,
                                onTitleScrolledAway = { libraryTitleAway = it },
                                songsLoaded = localSongsLoaded,
                                collectionListState = libraryListState,
                                collectionGridState = libraryGridState,
                            )
                        }
                        TAB_SEARCH -> if (!hasStoragePermission) {
                            Box(modifier = Modifier.fillMaxSize().padding(listPadding), contentAlignment = Alignment.Center) {
                                LocalPermissionCard(
                                    onRequestPermission = requestDefaultPermission,
                                    onFallbackPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) requestAudioPermission else null,
                                )
                            }
                        } else {
                            LocalSearchScreen(
                                songs = localSongs,
                                currentSong = player.song,
                                isPlaying = player.isPlaying,
                                onSongClick = play,
                                onSongLongPress = openSongMenu,
                                onSongSwipe = onSongSwipe,
                                onShuffle = { songs ->
                                    QueueShuffle.enableForNextQueue()
                                    play(songs, songs.indices.random())
                                },
                                onPlayNext = playNext,
                                onAddToQueue = addToQueue,
                                onGoToAlbum = { album, art -> openLocalAlbum(album, art) },
                                onGoToArtist = { artist -> openLocalArtist(artist, null) },
                                // An artist found by search opens the same page as
                                // from the Artists tab or the Library (with its
                                // Songs / Albums / Folders switch).
                                onArtistClick = { artist, _ -> openLocalArtist(artist, null) },
                                onGoToFolder = openLocalFolder,
                                onTagEditor = { song ->
                                    pendingPlayerQuickAction = PlayerQuickAction.TAG_EDITOR
                                    menuFromPlayer = false
                                    songActions = song
                                },
                                onDetails = { song ->
                                    pendingPlayerQuickAction = PlayerQuickAction.DETAILS
                                    menuFromPlayer = false
                                    songActions = song
                                },
                                onDeleteSong = { viewModel.loadLocalMusic() },
                                onArtworkPaletteChanged = onLocalArtworkPaletteChanged,
                                onNavigationChanged = onCollectionNavigationChanged,
                                focusTrigger = searchFocusTrigger,
                                recentSearches = searchHistory,
                                onRecordSearch = viewModel::recordSearch,
                                onRemoveSearch = viewModel::removeSearch,
                                onClearSearchHistory = viewModel::clearSearchHistory,
                                youtubeMusicResults = youtubeMusicSearchResults,
                                onYoutubeMusicSearch = { term -> viewModel.searchFor(term, youtubeMusicOnly = true) },
                                onYoutubeMusicTrackClick = playRadio,
                                onYoutubeMusicBrowseClick = { item ->
                                    viewModel.openDetail(
                                        browseId = item.browseId,
                                        title = item.title,
                                        subtitle = item.subtitle,
                                        thumbnailUrl = item.thumbnailUrl,
                                        type = item.type,
                                    )
                                },
                                contentPadding = listPadding,
                            )
                        }
                        TAB_FOLDERS -> if (!hasStoragePermission) {
                            Box(modifier = Modifier.fillMaxSize().padding(listPadding), contentAlignment = Alignment.Center) {
                                LocalPermissionCard(
                                    onRequestPermission = requestDefaultPermission,
                                    onFallbackPermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) requestAudioPermission else null,
                                )
                            }
                        } else {
                            FolderBrowserScreen(
                                songs = localSongs,
                                currentSong = player.song,
                                isPlaying = player.isPlaying,
                                onSongClick = play,
                                onSongLongPress = openSongMenu,
                                onSongSwipe = onSongSwipe,
                                onShuffle = { songs ->
                                    QueueShuffle.enableForNextQueue()
                                    play(songs, songs.indices.random())
                                },
                                contentPadding = listPadding,
                                customRootPath = localMusicFolderUri.ifBlank { null },
                                initialPath = targetFolderDrillDown,
                                onInitialPathConsumed = { targetFolderDrillDown = null },
                                onArtworkPaletteChanged = onLocalArtworkPaletteChanged,
                                onNavigationChanged = onCollectionNavigationChanged,
                                onFolderTitleChanged = { folderTitle = it },
                                onPlayNext = playNext,
                                onAddToQueue = addToQueue,
                                onGoToAlbum = { album, art -> openLocalAlbum(album, art) },
                                onGoToArtist = { artist -> openLocalArtist(artist, null) },
                                onGoToFolder = openLocalFolder,
                                onTagEditor = { song ->
                                    pendingPlayerQuickAction = PlayerQuickAction.TAG_EDITOR
                                    menuFromPlayer = false
                                    songActions = song
                                },
                                onDetails = { song ->
                                    pendingPlayerQuickAction = PlayerQuickAction.DETAILS
                                    menuFromPlayer = false
                                    songActions = song
                                },
                                onDeleteSong = { viewModel.loadLocalMusic() },
                                onBatchTagEditor = { own, all -> batchTagSongs = own to all },
                            )
                        }
                        else -> Box(modifier = Modifier.fillMaxSize())
                    }
                    }
                }
                Box(
                    modifier = Modifier
                        .hazeSource(hazeState)
                        .then(
                            if (useCollapsibleNavBar) {
                                Modifier
                                    .then(
                                        if (glassSamplesBackdrop) {
                                            Modifier.layerBackdrop(appBackdrop)
                                        } else {
                                            Modifier
                                        },
                                    )
                                    .nestedScroll(navBarScroll)
                            } else {
                                Modifier
                            },
                        ),
                ) {
                AnimatedContent(
                    targetState = when {
                        detail != null -> detail.browseId
                        showSettings -> "settings"
                        showReplay -> "replay"
                        // All the tabs are one page: they live side by side in it (see below).
                        else -> TAB_KEY
                    },
                    transitionSpec = {
                        val tabSwap = initialState.startsWith(TAB_KEY) && targetState.startsWith(TAB_KEY)
                        if (tabSwap) {
                            EnterTransition.None togetherWith ExitTransition.None
                        } else {
                            fadeIn(tween(180)) togetherWith fadeOut(tween(180))
                        }
                    },
                    label = "content",
                ) { key ->
                    if (key == TAB_KEY) {
                        // Every tab opened so far stays built, side by side: a tab
                        // switch crossfades cleanly instead of building a page
                        // from nothing or flashing 100% for one frame before fade.
                        val tabsHere = (keptTabs + selectedTab).distinct()
                            .filter { it == selectedTab || it in visibleTabIndices }
                        val initialMountedTab = remember { selectedTab }
                        LaunchedEffect(selectedTab) {
                            if (selectedTab !in keptTabs) keptTabs.add(selectedTab)
                        }
                        Box(Modifier.fillMaxSize()) {
                            tabsHere.forEach { tab ->
                                androidx.compose.runtime.key(tab) {
                                    val showing = tab == selectedTab
                                    val tabAlpha = remember {
                                        androidx.compose.animation.core.Animatable(
                                            if (tab == initialMountedTab) 1f else 0f,
                                        )
                                    }
                                    LaunchedEffect(showing, reducePlayerMotion) {
                                        val target = if (showing) 1f else 0f
                                        if (reducePlayerMotion) {
                                            tabAlpha.snapTo(target)
                                        } else if (tabAlpha.value != target) {
                                            tabAlpha.animateTo(
                                                target,
                                                androidx.compose.animation.core.tween(
                                                    durationMillis = 180,
                                                    easing = androidx.compose.animation.core.FastOutSlowInEasing,
                                                ),
                                            )
                                        }
                                    }
                                    val visibleInLayout = showing || tabAlpha.value > 0.001f
                                    Box(
                                        Modifier
                                            .fillMaxSize()
                                            .then(
                                                if (showing) Modifier.zIndex(1f)
                                                else Modifier,
                                            )
                                            .shownOrParked(visibleInLayout)
                                            .graphicsLayer {
                                                val a = tabAlpha.value
                                                if (a < 1f) alpha = a
                                            },
                                    ) {
                                        if (showing) {
                                            pageBody("$TAB_KEY$tab")
                                        } else {
                                            CompositionLocalProvider(
                                                androidx.activity.compose.LocalOnBackPressedDispatcherOwner provides parkedBackOwner,
                                            ) { pageBody("$TAB_KEY$tab") }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        pageBody(key)
                    }
                }
                // The equalizer, as a page: inside the recorded layer, so the
                // bottom bar's glass shows it, and under the bars.
                com.music.bitchord.ui.screens.equalizer.EqualizerPageHost(
                    visible = showEqualizerSheet,
                    onDismiss = closeEqualizer,
                    bottomPadding = listPadding.calculateBottomPadding(),
                )
                }

                // Every top bar is a fade rather than a pane — see [TopFadeBlur].
                // Drawn before the bar so the bar's own content sits on top of it.
                val isDetailVisible = detail != null && !isLocalDetail && !showSettings && !showReplay
                val isLocalCollectionArtworkVisible = localCollectionPalette != null &&
                    detail == null && !showSettings && !showReplay
                val currentCollectionRouteKey = detail?.browseId ?: "$TAB_KEY$selectedTab"
                val localCollectionBackHandler = collectionBackHandlers[currentCollectionRouteKey]
                // Local collection details are drilled down inside their tab
                // screen rather than pushed onto detailStack, so include the
                // back handler reported by that screen. Root category pages do
                // not report one and keep their labels visible.
                // Only a full-screen-artwork page hides the title capsule (its own
                // big title sits on the art). Intermediate levels — a folder of
                // folders, an artist's album list — keep it.
                val hideCollectionHeaderNow = hideCollectionTopBar && !showSettings && !showReplay &&
                    ((detail != null && !isLocalDetail) || isLocalCollectionArtworkVisible)
                if (!hideCollectionHeaderNow) {
                    TopFadeBlur(
                        hazeState = hazeState,
                        // Replay paints its own full-bleed black backdrop up under the
                        // status bar, exactly as a release page's artwork does.
                        pageColor = when {
                            showReplay -> Color.Black
                            isDetailVisible -> detailPalette.wash
                            isLocalCollectionArtworkVisible -> localCollectionPalette!!.wash
                            else -> MaterialTheme.colorScheme.background
                        },
                        scrimColor = when {
                            showReplay -> Color.Black
                            isDetailVisible -> detailPalette.background
                            isLocalCollectionArtworkVisible -> localCollectionPalette!!.background
                            else -> MaterialTheme.colorScheme.background
                        },
                        modifier = Modifier.align(Alignment.TopCenter),
                    )
                }

                val showCollectionSortAction = detail != null && !isLocalDetail && detail.type != BrowseType.ARTIST
                // Back and settings stay on screen everywhere — including opened
                // albums and folders — each on its own round glass.
                if (!showEqualizerSheet) run {
                    val selecting = songSelection.active
                    FrostedTopBar(
                        title = when {
                            selecting -> stringResource(R.string.selection_count, songSelection.count)
                            showSettings -> stringResource(R.string.settings)
                            showReplay -> stringResource(R.string.replay)
                            detail != null -> detail.title
                            // Inside a folder: that folder's name (the breadcrumbs scroll away).
                            selectedTab == TAB_FOLDERS && folderTitle != null -> folderTitle!!
                            else -> allTabs.getOrElse(selectedTab) { allTabs.first() }.label
                        },
                        scrolled = when {
                            showSettings -> settingsTitleAway
                            showReplay -> replayScrolled
                            detail != null -> detailScrolled
                            else -> scrolled || selectedTab == TAB_SEARCH
                        },
                        // Replay carries its own large title, so the capsule waits
                        // until it has scrolled away. Tabs and Settings always show it.
                        alwaysShowTitle = !showReplay || selecting,
                        refreshing = isRefreshingLocalMusic,
                        pullFraction = { 0f },
                        artworkTint = when {
                            isLocalCollectionArtworkVisible -> localCollectionPalette?.wash
                            isDetailVisible -> detailPalette.wash
                            else -> null
                        },
                        floatingOnly = hideCollectionHeaderNow && !selecting,
                        glassBackdrop = glassSamplesBackdrop && useCollapsibleNavBar,
                        backIcon = if (selecting) Icons.Rounded.Close else Icons.AutoMirrored.Rounded.ArrowBack,
                        backDescription = if (selecting) stringResource(R.string.end_selection) else null,
                        onBack = when {
                            selecting -> ({ songSelection.clear() })
                            showSettings -> ({ showSettings = false })
                            showReplay -> ({ showReplay = false })
                            localCollectionBackHandler != null -> localCollectionBackHandler
                            detail != null -> ({ viewModel.closeDetail(); Unit })
                            else -> null
                        },
                        modifier = Modifier.align(Alignment.TopCenter),
                        actions = {
                            if (selecting) {
                                // "Select all" on this page; again to clear it.
                                if (songSelection.scope.songs.isNotEmpty()) {
                                    val all = songSelection.allInScopeSelected
                                    TopBarGlassButton(
                                        onClick = { songSelection.toggleAll() },
                                        icon = if (all) Icons.Rounded.Deselect else Icons.Rounded.SelectAll,
                                        contentDescription = stringResource(if (all) R.string.deselect_all else R.string.select_all),
                                    )
                                }
                            } else if (!showSettings) {
                                if (showCollectionSortAction) {
                                    TopBarGlassButton(
                                        onClick = { songSortMenuOpen = true },
                                        icon = Icons.Rounded.Sort,
                                        contentDescription = stringResource(R.string.sort_songs),
                                    )
                                }
                                TopBarGlassButton(
                                    onClick = { showSettings = true },
                                    icon = Icons.Rounded.Settings,
                                    contentDescription = stringResource(R.string.settings),
                                )
                            }
                        },
                    )
                }

                // Drawn before the bars so their own glass reads on top of it.
                BottomFadeScrim(
                    withMiniPlayer = player.song != null && !playerDocked,
                    // Not the wash: by the foot of the screen the page has finished
                    // easing out of it and into this, so this is what is actually
                    // under the tab bar.
                    pageColor = if (isDetailVisible) detailPalette.background else MaterialTheme.colorScheme.background,
                    modifier = Modifier.align(Alignment.BottomCenter),
                )

                // One tab handler, whichever bar is drawing it.
                val onTabSelected: (Int) -> Unit = onTabSelected@{ visibleIndex ->
                    val index = visibleTabIndices.getOrNull(visibleIndex) ?: return@onTabSelected
                    // A tab is a place to go: the equalizer page closes on the way,
                    // and does not reopen the player it may have come from.
                    if (showEqualizerSheet) {
                        equalizerReturnsToPlayer = false
                        showEqualizerSheet = false
                    }
                    if (index == TAB_SEARCH && selectedTab == TAB_SEARCH) {
                        searchFocusTrigger++
                    } else {
                        if (index != TAB_SEARCH) {
                            searchFocusTrigger = 0
                        }
                        viewModel.clearDetail()
                        showSettings = false
                        showReplay = false
                        if (index == TAB_ALBUMS && selectedTab == TAB_ALBUMS) {
                            targetAlbumDrillDown = null
                        }
                        if (index == TAB_ARTISTS && selectedTab == TAB_ARTISTS) {
                            targetArtistDrillDown = null
                        }
                        if (index == TAB_FOLDERS && selectedTab == TAB_FOLDERS) {
                            targetFolderDrillDown = null
                        }
                        if (index == TAB_LIBRARY && selectedTab == TAB_LIBRARY) {
                            libraryResetSignal++
                        }
                        selectedTab = index
                    }
                }

                // Whichever bar is drawing reports its height here, for the
                // guard to read at layout — never in composition, see the guard.
                val floatingBarsHeight = remember { mutableIntStateOf(0) }
                FloatingBarsTapGuard(
                    barsHeight = { floatingBarsHeight.intValue },
                    modifier = Modifier.align(Alignment.BottomCenter),
                )

                CompositionLocalProvider(LocalPlayerDock provides playerDock) {
                    // The queue's neighbours, for the mini player's swipe preview.
                    // Wraps around when the player says there is somewhere to go
                    // past an end (repeat-all).
                    val (queuePrevious, queueNext) = remember(player.queue, player.queueIndex, player.hasPrevious, player.hasNext) {
                        val q = player.queue
                        val i = player.queueIndex
                        val prev = if (player.hasPrevious) q.getOrNull(i - 1) ?: q.lastOrNull()?.takeIf { q.size > 1 } else null
                        val next = if (player.hasNext) q.getOrNull(i + 1) ?: q.firstOrNull()?.takeIf { q.size > 1 } else null
                        prev to next
                    }
                    if (useCollapsibleNavBar) {
                        // Collapsible floating bar replaces the two stacked bars with a
                        // unified component: now playing controls dock into the tab bar,
                        // and the pair folds together on scroll. Works with or without liquid glass.
                        GlassNavBar(
                            tabs = tabs,
                            selectedIndex = visibleTabIndices.indexOf(selectedTab).coerceAtLeast(0),
                            onTabSelected = onTabSelected,
                            scrollConnection = navBarScroll,
                            song = player.song?.takeUnless { playerDocked },
                            isPlaying = player.isPlaying,
                            isLoading = player.isLoading,
                            onPlayPause = {
                                controller?.let { if (it.isPlaying) it.pause() else it.play() }
                            },
                            onPrevious = { controller?.seekToPreviousMediaItem() },
                            onNext = { controller?.seekToNextMediaItem() },
                            onExpand = if (reducePlayerMotion) {
                                { showNowPlaying = true }
                            } else {
                                playerSheetMotion::open
                            },
                            onDismiss = onDismissMusicBar,
                            dock = playerDock,
                            pull = playerSheetMotion.takeIf { !reducePlayerMotion },
                            useGlass = glassActive,
                            previousSong = queuePrevious,
                            nextSong = queueNext,
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .widthIn(max = FLOATING_BAR_MAX_WIDTH)
                                .fillMaxWidth()
                                .onSizeChanged { floatingBarsHeight.intValue = it.height },
                        )
                    } else Column(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            // Capped and centred rather than run to the page's edges
                            // — see [FLOATING_BAR_MAX_WIDTH]. It sits on the Column
                            // rather than on each bar so the two are held to the same
                            // width and keep the shared left and right edge they have
                            // on a phone. Before fillMaxWidth, so the fill has
                            // already been bounded by the time it is applied.
                            .widthIn(max = FLOATING_BAR_MAX_WIDTH)
                            .fillMaxWidth()
                            .onSizeChanged { floatingBarsHeight.intValue = it.height },
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        // Only where the player isn't already open beside the page:
                        // a bar whose whole job is to stand in for the player, next
                        // to the player, is a second copy of what is already there.
                        player.song?.takeUnless { playerDocked }?.let { song ->
                            MiniPlayer(
                                song = song,
                                isPlaying = player.isPlaying,
                                isLoading = player.isLoading,
                                hazeState = hazeState,
                                onPlayPause = {
                                    controller?.let { if (it.isPlaying) it.pause() else it.play() }
                                },
                                onPrevious = { controller?.seekToPreviousMediaItem() },
                                onNext = { controller?.seekToNextMediaItem() },
                                onExpand = if (reducePlayerMotion) {
                                    { showNowPlaying = true }
                                } else {
                                    playerSheetMotion::open
                                },
                                onDismiss = onDismissMusicBar,
                                dock = playerDock,
                                pull = playerSheetMotion.takeIf { !reducePlayerMotion },
                                modifier = Modifier.fillMaxWidth(),
                                previousSong = queuePrevious,
                                nextSong = queueNext,
                            )
                        }
                        FloatingBottomBar(
                            tabs = tabs,
                            selectedIndex = visibleTabIndices.indexOf(selectedTab).coerceAtLeast(0),
                            hazeState = hazeState,
                            onTabSelected = onTabSelected,
                        )
                    }
                }
                // Background AI lyrics analysis floating status / completion popup.
                val undoOfferVisible = com.music.bitchord.ui.components.ReorderUndo.offer != null
                com.music.bitchord.feature.lyricscatalog.LyricsAlignFloatingHost(
                    visible = !(!playerDocked && showNowPlaying && playerSong != null) && catalogSong == null,
                    glassBackdrop = glassSamplesBackdrop && useCollapsibleNavBar,
                    currentPlayingSong = player.song,
                    onApplied = { viewModel.reloadLyrics(it) },
                    onPlayAndOpenLyrics = playSongPreservingQueueAndOpenLyrics,
                    onOpenCatalog = { com.music.bitchord.feature.lyricscatalog.LyricsCatalogRequests.open(it) },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(horizontal = 16.dp)
                        .offset {
                            val extraOffsetPx = (
                                (if (undoOfferVisible) 60.dp else 0.dp) +
                                    (if (songSelection.active) 64.dp else 0.dp)
                                ).roundToPx()
                            IntOffset(0, -(floatingBarsHeight.intValue + 10.dp.roundToPx() + extraOffsetPx))
                        },
                )

                // "Undo" after a reorder, in the same floating glass layer.
                com.music.bitchord.ui.components.ReorderUndoHost(
                    glassBackdrop = glassSamplesBackdrop && useCollapsibleNavBar,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .offset {
                            IntOffset(0, -(floatingBarsHeight.intValue + 10.dp.roundToPx()))
                        },
                )
                // The selection's actions, floating over the bottom bars.
                androidx.compose.animation.AnimatedVisibility(
                    visible = songSelection.active,
                    enter = slideInVertically(spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow)) { it } + fadeIn(),
                    exit = slideOutVertically(tween(180)) { it } + fadeOut(tween(140)),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .offset {
                            IntOffset(0, -(floatingBarsHeight.intValue + 10.dp.roundToPx()))
                        },
                ) {
                    SelectionActionToolbar(
                        selection = songSelection,
                        glassBackdrop = glassSamplesBackdrop && useCollapsibleNavBar,
                        onPlayNext = playSongsNext,
                        onAddToQueue = addSongsToQueue,
                        onAddToPlaylist = { picked -> selectionPlaylistSongs = picked },
                    )
                }
                selectionPlaylistSongs?.let { picked ->
                    LocalAddToPlaylistSheet(
                        songs = picked,
                        onDismissRequest = { selectionPlaylistSongs = null },
                    )
                }
                // Floating glass sheets and dialogs (add to playlist, new playlist).
                LocalGlassSheets.current?.let { sheets ->
                    GlassSheetHost(
                        controller = sheets,
                        glassBackdrop = glassSamplesBackdrop && useCollapsibleNavBar,
                    )
                }
                // ⋮ menus (and anything else asking for a glass menu), over everything on the page.
                LocalGlassMenu.current?.let { menus ->
                    GlassMenuHost(
                        controller = menus,
                        glassBackdrop = glassSamplesBackdrop && useCollapsibleNavBar,
                    )
                }
            }

            // The player, open for as long as the app is. There is no way to
            // put it away and nothing to put it away for — the pane is its
            // own space rather than something borrowed from the page.
            if (playerDocked) {
                Spacer(Modifier.width(com.music.bitchord.ui.player.DOCK_DIVIDER_GAP))
                DockedPlayer(
                    song = playerSong,
                    width = dockPaneWidth,
                    modifier = Modifier.dockedPaneLayer(
                        shape = RoundedCornerShape(topStart = dockCorner, bottomStart = dockCorner),
                        scaleX = {
                            if (dividerDrag.value == null) 1f
                            else (dockWindowPx - dockGapPx - draggedPagePx()) / dockPanePx
                        },
                        originX = 1f,
                        blur = { dividerBlur.value },
                    ),
                    content = { current -> nowPlaying(current, true) },
                )
            }
        }
        if (playerDocked) {
            DockDivider(
                centerX = { draggedPagePx() + dockGapPx / 2f },
                dragging = dividerDrag.value != null,
                blur = { dividerBlur.value },
                pageCenterX = { draggedPagePx() / 2f },
                paneCenterX = { (draggedPagePx() + dockGapPx + dockWindowPx) / 2f },
                onDragStart = { dividerDrag.value = 0f },
                onDrag = { dx -> dividerDrag.value = (dividerDrag.value ?: 0f) + dx },
                onDragEnd = {
                    val page = draggedPagePx()
                    // Committed and released together, so the frame that drops
                    // the stretch is the one laid out at the new widths.
                    androidx.compose.runtime.snapshots.Snapshot.withMutableSnapshot {
                        AppSettings.setDockedPageFraction(((page + dockGapPx / 2f) / dockWindowPx).coerceIn(0.05f, 0.95f))
                        dividerDrag.value = null
                    }
                },
                onReset = { AppSettings.setDockedPageFraction(null) },
                blurAnim = dividerBlur,
            )
        }
        }
        }

        // ---- Now Playing ----
        // Raised using PlayerSheetMotion and PlayerDock for smooth BitChord sleeve docking
        val playerRaised = !playerDocked && showNowPlaying && playerSong != null
        // However the player went away, its menu goes with it.
        LaunchedEffect(playerRaised, playerDocked) {
            if (!playerRaised && !playerDocked && menuFromPlayer) songActions = null
        }
        if (playerRaised) {
            val sheetDensity = LocalDensity.current
            val confirmSheetValue: (SheetValue) -> Boolean = { value ->
                if (value == SheetValue.Hidden) {
                    playerSheetMotion.close()
                    false
                } else {
                    true
                }
            }
            val nowPlayingSheetState = rememberSaveable(
                saver = SheetState.Saver(
                    skipPartiallyExpanded = true,
                    // Material 3 1.4 takes the thresholds rather than a
                    // density; these are its own defaults for sheets.
                    positionalThreshold = { with(sheetDensity) { 56.dp.toPx() } },
                    velocityThreshold = { with(sheetDensity) { 125.dp.toPx() } },
                    confirmValueChange = confirmSheetValue,
                    skipHiddenState = false,
                ),
            ) {
                SheetState(
                    skipPartiallyExpanded = true,
                    positionalThreshold = { with(sheetDensity) { 56.dp.toPx() } },
                    velocityThreshold = { with(sheetDensity) { 125.dp.toPx() } },
                    initialValue = if (playerSheetMotion.holding) SheetValue.Expanded else SheetValue.Hidden,
                    confirmValueChange = confirmSheetValue,
                )
            }
            // The player's ⋯ popup belongs to the player: it goes as soon as the
            // sheet starts down, rather than being left open (with the tap
            // catcher that closes it) to greet the next opening.
            LaunchedEffect(nowPlayingSheetState) {
                val threshold = with(sheetDensity) { 24.dp.toPx() }
                snapshotFlow { runCatching { nowPlayingSheetState.requireOffset() }.getOrDefault(0f) }
                    .collect { offset ->
                        if (offset > threshold && menuFromPlayer && songActions != null) songActions = null
                    }
            }
            DisposableEffect(nowPlayingSheetState) {
                playerSheetMotion.sheet = nowPlayingSheetState
                playerDock.sheetOffset = playerSheetMotion::position
                onDispose {
                    playerDock.sheetOffset = null
                    playerSheetMotion.onSheetGone()
                }
            }
            ModalBottomSheet(
                onDismissRequest = { showNowPlaying = false },
                sheetState = nowPlayingSheetState,
                scrimColor = Color.Transparent,
                // The player fills the screen and paints its own background to
                // the very top, so square it is — and not clipped along its top
                // like a plain rectangle would be: collapsing to the mini
                // player, the artwork travels ahead of the sheet, above the
                // sheet's offset top edge, and a rectangle cut it off mid-air
                // there. See [PlayerSheetShape].
                shape = PlayerSheetShape,
                sheetMaxWidth = Dp.Unspecified,
                containerColor = Color.Transparent,
                dragHandle = null,
                contentWindowInsets = { WindowInsets(0, 0, 0, 0) },
                properties = ModalBottomSheetProperties(shouldDismissOnBackPress = false),
            ) {
                BackHandler { playerSheetMotion.close() }
                val sheetView = LocalView.current
                val sheetWindow = (LocalView.current.parent as? DialogWindowProvider)?.window
                val quietMode by AppSettings.quietMode.collectAsStateWithLifecycle()
                val showStatusBar by AppSettings.showStatusBar.collectAsStateWithLifecycle()
                val showNavigationBar by AppSettings.showNavigationBar.collectAsStateWithLifecycle()
                LaunchedEffect(sheetWindow, showStatusBar, showNavigationBar, quietMode) {
                    sheetWindow?.let { applySystemBarPreferences(it) }
                }
                DisposableEffect(sheetWindow) {
                    playerSheetMotion.attachWindow(sheetWindow)
                    if (sheetWindow != null) {
                        applySystemBarPreferences(sheetWindow)
                    }
                    // The sheet paints from its own window, whose surface saw
                    // nothing of the activity's preferred refresh rate: the
                    // same slide that runs at 0.45 a second by design was
                    // paced by whatever the dialog window landed on. Carry
                    // the setting over here, read once per sheet open — the
                    // window goes away with the sheet, so there is nothing
                    // to restore.
                    if (sheetWindow != null && AppSettings.highPerformanceMode.value) {
                        val rate = sheetView.display
                            ?.resolvePerformanceRefreshRate(AppSettings.performanceRefreshRate.value)
                            ?: 0
                        if (rate > 0) {
                            sheetWindow.attributes = sheetWindow.attributes.apply {
                                preferredRefreshRate = rate.toFloat()
                            }
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
                                sheetView.requestedFrameRate = rate.toFloat()
                            }
                        }
                    }
                    onDispose { }
                }
                Box(
                    Modifier
                        .offset { IntOffset(0, playerSheetMotion.contentOffsetPx()) }
                        .drawBehind {
                            val open = playerDock.openFraction()
                            if (open > 0f && !(open >= 1f && playerDock.attached)) {
                                val top = playerSheetMotion.position().takeUnless { it.isNaN() } ?: 0f
                                drawRect(
                                    color = Color.Black.copy(alpha = PLAYER_SCRIM_ALPHA * (open * open)),
                                    topLeft = Offset(0f, -top.toInt().toFloat()),
                                    size = Size(size.width, size.height),
                                )
                            }
                        }
                        .onSizeChanged {
                            playerSheetMotion.onMeasured(it.height.toFloat())
                        },
                ) {
                    // The AI lyrics popup over the player belongs to the open
                    // player only: it goes the moment the player starts down
                    // (rather than riding the sheet down to the mini player),
                    // and the page's own popup takes over above the mini
                    // player once the player has gone. Derived so the sheet's
                    // travel recomposes this twice, not every frame.
                    val playerFullyOpen by remember(playerDock) {
                        derivedStateOf { playerDock.openFraction() >= 0.98f }
                    }
                    val alignQueue by com.music.bitchord.data.lyrics.align.LyricsAlignTaskManager.state
                        .collectAsStateWithLifecycle()
                    val alignPopupInPlayer = playerRaised && catalogSong == null && playerFullyOpen
                    val alignHasWork = alignQueue.active != null || alignQueue.queued.isNotEmpty() ||
                        alignQueue.completed.isNotEmpty() || alignQueue.failed.isNotEmpty()
                    // The player is its own window and cannot see the page's
                    // backdrop, so it records one of its own for the popup's
                    // glass — and only while the popup is up, since recording
                    // the player is a second draw of artwork and lyrics. Not
                    // tied to [playerFullyOpen], so the glass holds through
                    // the popup's fade-out instead of flipping to flat mid-fade.
                    val playerGlassBackdrop = glassActive && !reduceDynamicBlur &&
                        catalogSong == null && alignHasWork
                    val playerBackdrop = rememberLayerBackdrop()
                    Box(
                        if (playerGlassBackdrop) Modifier.layerBackdrop(playerBackdrop) else Modifier,
                    ) {
                        CompositionLocalProvider(LocalPlayerDock provides playerDock) {
                            nowPlaying(playerSong, false)
                        }
                    }
                    CompositionLocalProvider(LocalAppBackdrop provides playerBackdrop) {
                        com.music.bitchord.feature.lyricscatalog.LyricsAlignFloatingHost(
                            visible = alignPopupInPlayer,
                            glassBackdrop = playerGlassBackdrop,
                            currentPlayingSong = player.song,
                            onApplied = { viewModel.reloadLyrics(it) },
                            onPlayAndOpenLyrics = playSongPreservingQueueAndOpenLyrics,
                            onOpenCatalog = { com.music.bitchord.feature.lyricscatalog.LyricsCatalogRequests.open(it) },
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                // Pinned to the screen: cancel the sheet's own travel
                                // so the popup fades out where it stood.
                                .offset {
                                    val travelled = playerSheetMotion.position().takeUnless { it.isNaN() } ?: 0f
                                    IntOffset(0, -travelled.toInt())
                                }
                                .statusBarsPadding()
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                        )
                    }
                }
            }
        }

        // ---- Replay stories ----
        // Mounted out here rather than inside the pane above, because a story
        // covers the window: on a tablet the page is only the left half of the
        // row, and a story laid out inside it would run alongside the player
        // instead of over it.
        replayStory?.let { start ->
            replay.summary?.takeUnless { it.isEmpty }?.let { summary ->
                ReplayStories(
                    summary = summary,
                    start = start,
                    onClose = { replayStory = null },
                    onShare = { card ->
                        replaySharePage = card
                        showReplayShare = true
                    },
                    paused = showReplayShare,
                )
            }
        }

        // ---- Share the Replay ----
        if (showReplayShare) {
            replay.summary?.takeUnless { it.isEmpty }?.let { summary ->
                ModalBottomSheet(
                    onDismissRequest = { showReplayShare = false },
                    // Straight to full height. The sheet is a picture and two
                    // buttons, and half-open it showed the picture with both
                    // buttons below the fold — a sheet whose only two controls
                    // need a drag to reach.
                    sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                    containerColor = MaterialTheme.colorScheme.background,
                ) {
                    ReplayShareSheet(
                        summary = summary,
                        holder = "",
                        memberSince = replay.memberSince,
                        page = replaySharePage,
                        onDismiss = { showReplayShare = false },
                    )
                }
            }
        }

        // ---- Album / playlist detail ----
        // ---- Long-press track actions ----
        // Opened over the player (its own window), glass in the app's window
        // would sit hidden behind it: Material's surfaces there.
        val songActionsOverPlayer = menuFromPlayer || showNowPlaying
        CompositionLocalProvider(
            LocalGlassSheets provides if (songActionsOverPlayer) null else LocalGlassSheets.current,
        ) {
        songActions?.let { originalSong ->
            val resolvedSong = if (originalSong.localUri != null || !originalSong.localPath.isNullOrBlank()) {
                localSongs.firstOrNull { local ->
                    (originalSong.localUri != null && local.localUri == originalSong.localUri) ||
                    local.videoId == originalSong.videoId
                } ?: originalSong
            } else {
                localSongs.firstOrNull { it.videoId == originalSong.videoId }
                    ?: localSongs.firstOrNull { local ->
                        local.title.equals(originalSong.title, ignoreCase = true) &&
                        (originalSong.artist.isBlank() || local.artist.equals(originalSong.artist, ignoreCase = true))
                    }
                    ?: originalSong
            }
            val song = resolvedSong
            var showTagEditor by remember(song.videoId, pendingPlayerQuickAction) {
                mutableStateOf(pendingPlayerQuickAction == PlayerQuickAction.TAG_EDITOR)
            }
            var showLyricsEditor by remember(song.videoId, pendingPlayerQuickAction) {
                mutableStateOf(pendingPlayerQuickAction == PlayerQuickAction.EDIT_LYRICS)
            }
            var showDetailsSheet by remember(song.videoId, pendingPlayerQuickAction) {
                mutableStateOf(pendingPlayerQuickAction == PlayerQuickAction.DETAILS)
            }
            var showShareSongSheet by remember(song.videoId, pendingPlayerQuickAction) {
                mutableStateOf(pendingPlayerQuickAction == PlayerQuickAction.SHARE_SONG)
            }
            var showAudioCutterSheet by remember(song.videoId, pendingPlayerQuickAction) {
                mutableStateOf(false)
            }
            var showAddToPlaylist by remember { mutableStateOf(false) }
            var showArtistPicker by remember { mutableStateOf(false) }

            if (showTagEditor) {
                Dialog(
                    onDismissRequest = {
                        showTagEditor = false
                        songActions = null
                    },
                    properties = DialogProperties(
                        usePlatformDefaultWidth = false,
                        decorFitsSystemWindows = false,
                    ),
                ) {
                    com.music.bitchord.ui.components.NoDialogDim()
                    TagEditorScreen(
                        song = song,
                        onNavigateBack = {
                            showTagEditor = false
                            songActions = null
                        },
                        onTagsSaved = {
                            showTagEditor = false
                            songActions = null
                            viewModel.loadLocalMusic()
                            viewModel.reloadLyrics(song)
                        },
                    )
                }
            } else if (showLyricsEditor) {
                Dialog(
                    onDismissRequest = {
                        showLyricsEditor = false
                        songActions = null
                    },
                    properties = DialogProperties(
                        usePlatformDefaultWidth = false,
                        decorFitsSystemWindows = false,
                    ),
                ) {
                    com.music.bitchord.ui.components.NoDialogDim()
                    val isActiveLyricsTrack = player.song?.videoId == song.videoId ||
                        (song.localUri != null && player.song?.localUri == song.localUri)
                    LyricsEditorScreen(
                        song = song,
                        playbackPositionMs = if (isActiveLyricsTrack) player.position.positionMs else 0L,
                        playbackDurationMs = if (isActiveLyricsTrack) player.durationMs else 0L,
                        playbackIsPlaying = player.isPlaying && isActiveLyricsTrack,
                        onSyncPlaybackToggle = {
                            controller?.let { c ->
                                if (isActiveLyricsTrack) {
                                    if (c.isPlaying) c.pause() else c.play()
                                } else {
                                    play(listOf(song), 0)
                                }
                            }
                        },
                        onSyncSeek = if (isActiveLyricsTrack) ({ target -> controller?.seekTo(target) }) else null,
                        onSyncPrevious = if (isActiveLyricsTrack) ({ controller?.seekToPrevious() }) else null,
                        onSyncNext = if (isActiveLyricsTrack) ({ controller?.seekToNextMediaItem() }) else null,
                        onBackClick = {
                            showLyricsEditor = false
                            songActions = null
                        },
                        onLyricsSaved = {
                            viewModel.reloadLyrics(song)
                        },
                    )
                }
            } else if (showDetailsSheet) {
                LocalSongDetailsSheet(
                    song = song,
                    onDismissRequest = {
                        showDetailsSheet = false
                        songActions = null
                    },
                    onLyricsEditorClick = {
                        showDetailsSheet = false
                        showLyricsEditor = true
                    },
                    onTagEditorClick = {
                        showDetailsSheet = false
                        showTagEditor = true
                    },
                    onAudioCutterClick = {
                        showDetailsSheet = false
                        showAudioCutterSheet = true
                    },
                )
            } else if (showAudioCutterSheet) {
                AudioCutterSheet(
                    song = song,
                    onDismissRequest = {
                        showAudioCutterSheet = false
                        songActions = null
                    },
                )
            } else if (showShareSongSheet) {
                val isActiveShareTrack = player.song?.videoId == song.videoId ||
                    (song.localUri != null && player.song?.localUri == song.localUri)
                SongShareSheet(
                    song = song,
                    playbackPositionMs = if (isActiveShareTrack) player.position.positionMs else 0L,
                    playbackDurationMs = if (isActiveShareTrack) player.durationMs else 0L,
                    onDismissRequest = {
                        showShareSongSheet = false
                        songActions = null
                    },
                )
            } else if (showAddToPlaylist) {
                // Over the open player (its own window) a glass sheet in the
                // app's window would be hidden behind it, so use Material's there.
                val overPlayer = menuFromPlayer || showNowPlaying
                CompositionLocalProvider(
                    LocalGlassSheets provides if (overPlayer) null else LocalGlassSheets.current,
                ) {
                    LocalAddToPlaylistSheet(
                        songs = listOf(song),
                        onDismissRequest = {
                            showAddToPlaylist = false
                            songActions = null
                        },
                    )
                }
            } else if (showArtistPicker) {
                val artists = remember(song.artist) {
                    val split = com.music.bitchord.feature.artistimage.util.ArtistSplitter.split(song.artist)
                    if (split.isEmpty() && song.artist.isNotBlank()) listOf(song.artist) else split
                }
                LocalArtistPickerSheet(
                    song = song,
                    artists = artists,
                    onDismissRequest = {
                        showArtistPicker = false
                        songActions = null
                    },
                    onSelectArtist = { selectedArtist ->
                        showArtistPicker = false
                        songActions = null
                        val cleanArtist = selectedArtist.trim()
                        if (cleanArtist.isNotBlank()) {
                            openLocalArtist(cleanArtist, null)
                        }
                    },
                )
            } else {
                if (menuFromPlayer) {
                    PlayerActionsMenu(
                        controller = playerGlassMenus,
                        anchor = playerMenuAnchor,
                        streamed = song.localUri == null && song.localPath.isNullOrBlank(),
                        onExplainUnavailable = { res -> Toast.makeText(context, context.getString(res), Toast.LENGTH_SHORT).show() },
                        onCopyLog = {
                            songActions = null
                            scope.launch {
                                val text = TrackLog.forTrack(song, null)
                                clipboard.setText(androidx.compose.ui.text.AnnotatedString(text))
                                val count = text.lines().size
                                Toast.makeText(
                                    context,
                                    context.resources.getQuantityString(R.plurals.log_copied_line_count, count, count),
                                    Toast.LENGTH_SHORT,
                                ).show()
                            }
                        },
                        song = song,
                        onDismissRequest = { songActions = null },
                        onGoToAlbum = {
                            songActions = null
                            val albumName = song.albumName?.trim().orEmpty()
                            if (albumName.isNotBlank()) {
                                openLocalAlbum(albumName, song.thumbnailUrl)
                            } else {
                                Toast.makeText(context, context.getString(R.string.no_album_information), Toast.LENGTH_SHORT).show()
                            }
                        },
                        onGoToArtist = {
                            val artists = com.music.bitchord.feature.artistimage.util.ArtistSplitter.split(song.artist)
                            if (artists.size > 1) {
                                showArtistPicker = true
                            } else {
                                songActions = null
                                val artistName = (artists.firstOrNull() ?: song.artist).trim()
                                if (artistName.isNotBlank()) {
                                    openLocalArtist(artistName, null)
                                } else {
                                    Toast.makeText(context, context.getString(R.string.no_artist_information), Toast.LENGTH_SHORT).show()
                                }
                            }
                        },
                        onGoToFolder = {
                            songActions = null
                            val folderPath = song.localPath?.substringBeforeLast('/')?.trim().orEmpty()
                            if (folderPath.isNotBlank()) {
                                openLocalFolder(folderPath)
                            } else {
                                Toast.makeText(context, context.getString(R.string.streamed_song_no_file), Toast.LENGTH_SHORT).show()
                            }
                        },
                        onAddToPlaylist = {
                            if (song.localUri == null && song.localPath.isNullOrBlank()) {
                                // A streamed song cannot join the app's playlists
                                // (they are lists of files); signed in, it goes to
                                // the account's YouTube Music playlists instead.
                                songActions = null
                                playlistTarget = song
                            } else {
                                showAddToPlaylist = true
                            }
                        },
                        onEqualizer = {
                            songActions = null
                            openEqualizer()
                        },
                        onPlaybackTuning = {
                            songActions = null
                            showPlaybackTuning = true
                        },
                        onCastUnavailable = {
                            Toast.makeText(
                                context,
                                context.getString(R.string.chromecast_unavailable),
                                Toast.LENGTH_SHORT,
                            ).show()
                        },
                        onTagEditor = {
                            showTagEditor = true
                        },
                        onEditLyrics = {
                            showLyricsEditor = true
                        },
                        onDetails = {
                            showDetailsSheet = true
                        },
                        onShareSong = {
                            showShareSongSheet = true
                        },
                        onShareFile = {
                            songActions = null
                            LocalSongActionsHelper.shareSong(context, song)
                        },
                    )
                } else {
                    LocalSongActionsSheet(
                        song = song,
                        onDismissRequest = { songActions = null },
                        onGoToAlbum = {
                            songActions = null
                            val albumName = song.albumName?.trim().orEmpty()
                            if (albumName.isNotBlank()) {
                                openLocalAlbum(albumName, song.thumbnailUrl)
                            } else {
                                Toast.makeText(context, context.getString(R.string.no_album_information), Toast.LENGTH_SHORT).show()
                            }
                        },
                        onGoToArtist = {
                            val artists = com.music.bitchord.feature.artistimage.util.ArtistSplitter.split(song.artist)
                            if (artists.size > 1) {
                                showArtistPicker = true
                            } else {
                                songActions = null
                                val artistName = (artists.firstOrNull() ?: song.artist).trim()
                                if (artistName.isNotBlank()) {
                                    openLocalArtist(artistName, null)
                                } else {
                                    Toast.makeText(context, context.getString(R.string.no_artist_information), Toast.LENGTH_SHORT).show()
                                }
                            }
                        },
                        onGoToFolder = {
                            songActions = null
                            val folderPath = song.localPath?.substringBeforeLast('/')?.trim().orEmpty()
                            if (folderPath.isNotBlank()) {
                                openLocalFolder(folderPath)
                            } else {
                                Toast.makeText(context, context.getString(R.string.streamed_song_no_file), Toast.LENGTH_SHORT).show()
                            }
                        },
                        onAddToPlaylist = {
                            showAddToPlaylist = true
                        },
                        onEqualizer = {
                            songActions = null
                            openEqualizer()
                        },
                        onPlaybackTuning = {
                            songActions = null
                            showPlaybackTuning = true
                        },
                        showPlayerActions = menuFromPlayer,
                        onCastUnavailable = {
                            Toast.makeText(
                                context,
                                context.getString(R.string.chromecast_unavailable),
                                Toast.LENGTH_SHORT,
                            ).show()
                        },
                        onTagEditor = {
                            showTagEditor = true
                        },
                        onEditLyrics = {
                            showLyricsEditor = true
                        },
                        onDetails = {
                            showDetailsSheet = true
                        },
                        onShareSong = {
                            showShareSongSheet = true
                        },
                        onShareFile = {
                            songActions = null
                            LocalSongActionsHelper.shareSong(context, song)
                        },
                    )
                }
            }
        }
        }

        // ---- Download manager ----
        // The batch view of what the top-bar indicator is counting. Dismissing
        // it is what marks the batch seen, and marking it on the way *out*
        // rather than on the way in is deliberate: it is the outcome the user is
        // signing off on, and while the sheet is up there may not be one yet.
        if (showDownloadManager) {
            val closeDownloadManager = {
                showDownloadManager = false
                DownloadSession.markSeen()
            }
            BackHandler(onBack = closeDownloadManager)
            GlassModalBottomSheet(
                onDismissRequest = closeDownloadManager,
                containerColor = MaterialTheme.colorScheme.background,
            ) {
                DownloadManagerSheet(onDismiss = closeDownloadManager)
            }
        }


        if (showPlaybackTuning) {
            PlaybackTuningDialog(
                song = player.song,
                onDismiss = { showPlaybackTuning = false },
            )
        }

        // ---- Add to playlist / new playlist ----
        // One sheet for both, because they are one decision: the list of
        // playlists with a way to make another. `creatingPlaylist` opens it
        // straight onto the form, which is what the Library tile means.
        if (playlistTarget != null || creatingPlaylist) {
            val target = playlistTarget
            val dismiss = {
                playlistTarget = null
                creatingPlaylist = false
            }
            GlassModalBottomSheet(
                onDismissRequest = dismiss,
                containerColor = MaterialTheme.colorScheme.background,
            ) {
                PlaylistPickerSheet(
                    playlists = playlists,
                    loading = playlistsLoading,
                    song = target,
                    startCreating = target == null,
                    onPick = { playlist ->
                        target?.let { viewModel.addToPlaylist(playlist, it) }
                        dismiss()
                    },
                    onCreate = { title, privacy ->
                        viewModel.createPlaylist(title, privacy, target)
                        dismiss()
                    },
                )
            }
        }

        // ---- Album / playlist actions ----
        // Opened by holding a card on any tab, or from the release page's own
        // overflow. What a track's long-press menu is to one song, this is to
        // the whole release — the queue rows above all.
        browseActions?.let { target ->
            // Every row here closes the menu first: the tracks may still have to
            // be fetched, and leaving the sheet up over a request nothing on it
            // reports on reads as a tap that didn't land.
            val act: ((List<Song>) -> Unit) -> () -> Unit = { action ->
                {
                    browseActions = null
                    withBrowseSongs(target, action)
                }
            }
            // Whose playlist this is, asked here rather than carried in by
            // whatever opened the sheet.
            //
            // Only the playlist's own page states it (see
            // InnertubeParser.parsePlaylistOwned), so a card has to send for the
            // answer and the sheet is already up by the time it lands — hence
            // read as state rather than settled once when the target was built.
            // Rename and Delete are absent until the answer says they apply, so
            // the sheet's worst moment is a beat without them on the user's own
            // playlist, rather than offering to delete a stranger's.
            LaunchedEffect(target.browseId) {
                viewModel.resolvePlaylistOwnership(target.browseId)
            }
            // Spelt out here rather than left to MainViewModel.editablePlaylist,
            // which is the same rule over the same two lists: that reads them as
            // plain values, which is right for a click handler and invisible to
            // Compose. Both are read from collected state so this sheet actually
            // recomposes when the answer arrives.
            val ownedPlaylists by viewModel.playlistOwned.collectAsStateWithLifecycle()
            val playlist = target.browseId
                ?.takeIf { signedIn && ownedPlaylists[it] == true }
                ?.let { id -> playlists.firstOrNull { it.browseId == id } }
            val remote = target.browseId?.startsWith("local:") == false
            val pinnedPlaylists by AppSettings.pinnedPlaylists.collectAsStateWithLifecycle()
            val pinnableId = target.browseId?.takeIf { target.type == BrowseType.PLAYLIST }
            GlassModalBottomSheet(
                onDismissRequest = { browseActions = null },
                containerColor = MaterialTheme.colorScheme.background,
            ) {
                BrowseActionsSheet(
                    // The live answer, not the one the target was built with.
                    target = target.copy(playlist = playlist),
                    onPlayNext = act(playSongsNext),
                    onAddToQueue = act(addSongsToQueue),
                    onPlay = act { songs -> play(songs, 0) }.takeIf { target.fromCard },
                    onShuffle = act { songs ->
                        // As on a release page: shuffle goes on before the queue
                        // is built, so it is built shuffled rather than played
                        // out of order.
                        QueueShuffle.enableForNextQueue()
                        play(songs, songs.indices.random())
                    }.takeIf { target.fromCard },
                    onOpen = target.browseId
                        ?.takeIf { target.fromCard }
                        ?.let { id ->
                            {
                                browseActions = null
                                viewModel.openDetail(
                                    browseId = id,
                                    title = target.title,
                                    subtitle = target.subtitle,
                                    thumbnailUrl = target.thumbnailUrl,
                                    type = target.type,
                                )
                            }
                        },
                    // The one place a whole release is asked for, from a card and
                    // from the release's own page alike — its header spends that
                    // spot on the search now. Nothing on this device needs
                    // fetching to be on it, so a local page is the exception.
                    // What the target carries that the tracks don't is the
                    // release's own name and cover, which is exactly what the
                    // record wants.
                    onDownloadAll = act { songs ->
                        startDownload(
                            songs,
                            target.browseId
                                ?.takeIf { target.type != BrowseType.ARTIST }
                                ?.let { id ->
                                    DownloadTarget(
                                        id = id,
                                        title = target.title,
                                        subtitle = target.subtitle,
                                        thumbnailUrl = target.thumbnailUrl,
                                        playlist = target.type == BrowseType.PLAYLIST,
                                    )
                                },
                        )
                    }.takeIf { remote },
                    isPinned = pinnableId != null && pinnableId in pinnedPlaylists,
                    onTogglePin = pinnableId?.let { id ->
                        {
                            val nowPinned = AppSettings.togglePinnedPlaylist(id)
                            if (!nowPinned && id !in pinnedPlaylists) {
                                Toast.makeText(
                                    context,
                                    context.getString(
                                        R.string.pinned_playlist_limit,
                                        AppSettings.MAX_PINNED_PLAYLISTS,
                                    ),
                                    Toast.LENGTH_SHORT,
                                ).show()
                            }
                            browseActions = null
                        }
                    },
                    onRename = playlist?.let { p ->
                        { name: String ->
                            browseActions = null
                            viewModel.renamePlaylist(p, name)
                        }
                    },
                    onDelete = playlist?.let { p ->
                        {
                            browseActions = null
                            viewModel.deletePlaylist(p)
                        }
                    },
                    onDeleteDownload = target.downloadId?.let { id ->
                        {
                            browseActions = null
                            scope.launch { Downloads.deleteCollection(context, id) }
                        }
                    },
                )
            }
        }

        if (songSortMenuOpen) {
            BackHandler { songSortMenuOpen = false }
            FrostedSortMenu(
                hazeState = hazeState,
                selected = songSort,
                onSelect = { option ->
                    detail?.browseId?.let { AppSettings.setDetailSongSort(it, option) }
                    songSortMenuOpen = false
                },
                onFlipDateDirection = {
                    detail?.browseId?.let { browseId ->
                        val next = when (songSort) {
                            SongSort.DATE_ADDED_DESC -> SongSort.DATE_ADDED_ASC
                            SongSort.DATE_ADDED_ASC -> SongSort.DATE_ADDED_DESC
                            else -> SongSort.DATE_ADDED_DESC
                        }
                        AppSettings.setDetailSongSort(browseId, next)
                    }
                },
                onDismiss = { songSortMenuOpen = false },
            )
        }

        if (showAppLanguage) {
            BackHandler { showAppLanguage = false }
            AppLanguageDialog(
                hazeState = hazeState,
                onDismiss = { showAppLanguage = false },
            )
        }

        if (showLyricsSources) {
            BackHandler { showLyricsSources = false }
            LyricsSourcesDialog(
                hazeState = hazeState,
                onDismiss = { showLyricsSources = false },
            )
        }

        if (localArtworkPreload.isRunning || localArtworkPreload.isComplete || localArtworkPreload.errorMessage != null) {
            GlassAlertDialog(
                onDismissRequest = { viewModel.dismissLocalArtworkPreload() },
                title = {
                    Text(
                        stringResource(
                            when {
                                localArtworkPreload.isRunning -> R.string.preload_album_art_progress_title
                                localArtworkPreload.errorMessage != null ||
                                    (localArtworkPreload.isComplete && localArtworkPreload.skipped > 0) ->
                                    R.string.preload_album_art_failed_title
                                else -> R.string.preload_album_art_complete_title
                            },
                        ),
                    )
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        when {
                            localArtworkPreload.isRunning && localArtworkPreload.total > 0 -> {
                                Text(
                                    stringResource(
                                        R.string.preload_album_art_progress,
                                        localArtworkPreload.processed,
                                        localArtworkPreload.total,
                                        localArtworkPreload.loaded,
                                        localArtworkPreload.skipped,
                                    ),
                                )
                                LinearProgressIndicator(
                                    progress = {
                                        (localArtworkPreload.processed.toFloat() /
                                            localArtworkPreload.total.toFloat()).coerceIn(0f, 1f)
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                )
                            }
                            localArtworkPreload.isRunning -> {
                                Text(stringResource(R.string.preload_album_art_progress_scanning))
                                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                            }
                            localArtworkPreload.errorMessage != null -> {
                                Text(localArtworkPreload.errorMessage!!)
                            }
                            localArtworkPreload.isComplete && localArtworkPreload.skipped > 0 -> {
                                Text(stringResource(R.string.preload_album_art_partial_failure))
                                Text(
                                    stringResource(
                                        R.string.preload_album_art_result,
                                        localArtworkPreload.loaded,
                                        localArtworkPreload.skipped,
                                    ),
                                )
                            }
                            else -> {
                                Text(
                                    stringResource(
                                        R.string.preload_album_art_result,
                                        localArtworkPreload.loaded,
                                        localArtworkPreload.skipped,
                                    ),
                                )
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(
                        enabled = !localArtworkPreload.isRunning,
                        onClick = { viewModel.dismissLocalArtworkPreload() },
                    ) {
                        Text(
                            stringResource(
                                if (localArtworkPreload.isRunning) R.string.preload_album_art_working
                                else R.string.close,
                            ),
                        )
                    }
                },
            )
        }

        if (showListenBrainzLogin) {
            var tokenInput by remember { mutableStateOf(listenBrainzToken) }
            ListenBrainzTokenAlert(
                hazeState = hazeState,
                tokenInput = tokenInput,
                onTokenInputChange = { tokenInput = it },
                onSave = {
                    AppSettings.setListenBrainzToken(tokenInput.trim())
                    showListenBrainzLogin = false
                },
                onDismiss = { showListenBrainzLogin = false },
            )
        }

        if (showLastfmLogin) {
            var usernameInput by remember { mutableStateOf("") }
            var passwordInput by remember { mutableStateOf("") }
            var lastfmError by remember { mutableStateOf<String?>(null) }
            var lastfmLoading by remember { mutableStateOf(false) }
            LastfmLoginAlert(
                hazeState = hazeState,
                usernameInput = usernameInput,
                onUsernameInputChange = { usernameInput = it },
                passwordInput = passwordInput,
                onPasswordInputChange = { passwordInput = it },
                error = lastfmError,
                loading = lastfmLoading,
                onSignIn = {
                    lastfmLoading = true
                    lastfmError = null
                    scope.launch {
                        try {
                            LastFM.initialize(
                                apiKey = AppSettings.lastfmApiKey.value,
                                secret = AppSettings.lastfmSecret.value,
                            )
                            LastFM.getMobileSession(usernameInput.trim(), passwordInput)
                                .onSuccess { auth ->
                                    AppSettings.setLastfmSessionKey(auth.session.key)
                                    AppSettings.setLastfmUsername(auth.session.name)
                                    AppSettings.setLastfmEnabled(true)
                                    showLastfmLogin = false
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
                onDismiss = { if (!lastfmLoading) showLastfmLogin = false },
            )
        }

        if (showFirstLaunchPermissionDialog) {
            AllFilesPermissionDialog(
                onGrantAllFiles = {
                    AppSettings.setAllFilesPermissionAsked(true)
                    showFirstLaunchPermissionDialog = false
                    requestAllFilesAccess()
                },
                onDismissRequest = {
                    AppSettings.setAllFilesPermissionAsked(true)
                    showFirstLaunchPermissionDialog = false
                },
                onBasicAudioFallback = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    {
                        AppSettings.setAllFilesPermissionAsked(true)
                        showFirstLaunchPermissionDialog = false
                        requestAudioPermission()
                    }
                } else null,
            )
        }

    }
}

private fun tween(durationMillis: Int) =
    androidx.compose.animation.core.tween<Float>(durationMillis)

/**
 * The track-list sort menu, styled after the account switcher: a full-screen
 * scrim to catch the dismissal tap, and the options on a frosted panel that
 * blurs the page behind it. Composed here in the main hierarchy rather than
 * as a popup window — which is exactly what lets the haze see the content it
 * is blurring.
 */
@OptIn(ExperimentalHazeMaterialsApi::class)
@Composable
private fun FrostedSortMenu(
    hazeState: HazeState,
    selected: SongSort,
    onSelect: (SongSort) -> Unit,
    onFlipDateDirection: () -> Unit,
    onDismiss: () -> Unit,
) {
    val reduceDynamicBlur by AppSettings.reduceDynamicBlur.collectAsStateWithLifecycle()
    val shape = MaterialTheme.shapes.extraLarge
    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.scrim.copy(alpha = .48f))
            .clickable(onClick = onDismiss),
        contentAlignment = Alignment.TopEnd,
    ) {
        Surface(
            color = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onSurface,
            shape = shape,
            modifier = Modifier
                .padding(top = 56.dp, end = 20.dp)
                .width(IntrinsicSize.Max)
                .clip(shape)
                .then(
                    if (reduceDynamicBlur) {
                        Modifier.background(MaterialTheme.colorScheme.surface)
                    } else {
                        Modifier.optimizedHazeEffect(
                            state = hazeState,
                            style = HazeMaterials.thin(MaterialTheme.colorScheme.surface),
                        )
                    },
                )
                .clickable(onClick = {}),
        ) {
            Column(Modifier.padding(vertical = 8.dp)) {
                // Date added is one row, Spotify-style: the arrow on it shows
                // the direction — up for newest first, down for oldest — and
                // tapping flips it, the rotation animating the flip. Up is
                // also where a fresh activation lands, newest first being the
                // point of the feature.
                val dateActive = selected == SongSort.DATE_ADDED_ASC ||
                    selected == SongSort.DATE_ADDED_DESC
                val arrowRotation by animateFloatAsState(
                    targetValue = if (selected == SongSort.DATE_ADDED_ASC) 180f else 0f,
                    animationSpec = tween(durationMillis = 200),
                    label = "dateAddedArrow",
                )
                Row(
                    Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .clickable(role = Role.Button) { onFlipDateDirection() }
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        stringResource(R.string.sort_date_added_toggle),
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.weight(1f),
                    )
                    if (dateActive) {
                        Icon(
                            Icons.Rounded.ArrowUpward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.rotate(arrowRotation),
                        )
                    }
                }
                SongSort.entries
                    .filter { it != SongSort.DATE_ADDED_ASC && it != SongSort.DATE_ADDED_DESC }
                    .forEach { option ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .heightIn(min = 44.dp)
                                .clickable(role = Role.Button) { onSelect(option) }
                                .padding(horizontal = 20.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                option.localizedLabel(),
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.weight(1f),
                            )
                            if (option == selected) {
                                Icon(
                                    Icons.Rounded.Check,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                )
                            }
                        }
                    }
            }
        }
    }
}

@Composable
private fun SongSort.localizedLabel(): String = when (this) {
    SongSort.DEFAULT -> stringResource(R.string.sort_default)
    SongSort.TITLE_ASC -> stringResource(R.string.sort_title_ascending)
    SongSort.TITLE_DESC -> stringResource(R.string.sort_title_descending)
    SongSort.DATE_ADDED_ASC -> stringResource(R.string.sort_date_added_oldest)
    SongSort.DATE_ADDED_DESC -> stringResource(R.string.sort_date_added)
}

/**
 * Whether this page id is one of the two device folders — `local:downloads` and
 * `local:all`, the tabbed Songs / Artists / Albums view.
 *
 * Asked rather than `startsWith("local:")` because that prefix now covers two
 * unlike pages: a folder, and one downloaded playlist, which is a plain track
 * listing under its own cover and wants the same chrome every other release page
 * gets. See [Downloads.PLAYLIST_PREFIX] for why they share a namespace at all.
 */
private fun String?.isDeviceFolder(): Boolean =
    this == "local:all" || this == "local:downloads"

/** `M:SS`/`H:MM:SS`, the same shape [String?.durationMillis] parses back. */
private fun formatDurationText(ms: Long): String {
    val totalSeconds = ms / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return "%d:%02d".format(Locale.ROOT, minutes, seconds)
}

/**
 * The pane a wide window keeps the player in, down the right-hand edge.
 *
 * It is a fixed [width] rather than a share of the row because the player has a
 * width it wants and a page does not: past a point the sleeve and the transport
 * stop being improved by more room and the feed beside them still is, so the
 * pane takes what it needs and the page has the rest — see [dockedPlayerWidth].
 *
 * The pane is there whether or not anything is playing. A player that appears
 * and disappears would take a third of the page's width with it every time
 * something started or stopped, which is the layout jumping under the finger
 * rather than the app reacting to it; so with nothing to show it says so.
 */
@Composable
private fun DockedPlayer(
    song: Song?,
    width: Dp,
    modifier: Modifier = Modifier,
    content: @Composable (Song) -> Unit,
) {
    Box(
        modifier = modifier
            .width(width)
            .fillMaxHeight()
            .background(MaterialTheme.colorScheme.surface),
    ) {
        if (song != null) {
            content(song)
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(
                    imageVector = BitChordIcons.MusicNote,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f),
                    modifier = Modifier.size(44.dp),
                )
                Spacer(Modifier.height(14.dp))
                Text(
                    text = stringResource(R.string.nothing_playing),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = stringResource(R.string.pick_something),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center,
                )
            }
        }
        // The status bar runs across both panes and its glyphs can only be one
        // colour, and that colour follows the page: in a light theme they are
        // dark ink, which over a plain surface is a clock nobody can read. Only
        // painted for the empty state, where the pane really is flat
        // [colorScheme.surface] behind the placeholder copy.
        //
        // A song mounts [NowPlayingScreen] instead, and that already runs its
        // own backdrop — the mesh gradient, and the hero banner's artwork —
        // up behind the inset, with its own scrim once the banner settles (see
        // its [heroT] scrim). Painting flat over that here was covering the
        // player's own backdrop with a solid rectangle every frame, which is
        // the black bar across the top of a playing dock: the artwork stopped
        // at this box instead of running to the edge like it does on a phone.
        if (song == null) {
            Box(
                Modifier
                    .align(Alignment.TopStart)
                    .fillMaxWidth()
                    .windowInsetsTopHeight(WindowInsets.statusBars)
                    .background(MaterialTheme.colorScheme.background),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PlaybackTuningDialog(
    song: Song?,
    onDismiss: () -> Unit,
) {
    var speed by remember { mutableStateOf(AppSettings.playbackSpeed.value) }
    var pitch by remember { mutableStateOf(AppSettings.playbackPitch.value) }
    val palette = rememberArtworkPalette(song?.thumbnailUrl, dark = true, artPx = ROW_ART_PX)
    val useArtworkBackdrop by AppSettings.frostedPlayerDetails.collectAsStateWithLifecycle()
    val foreground = if (useArtworkBackdrop) palette.onBackground else MaterialTheme.colorScheme.onSurface
    val secondary = if (useArtworkBackdrop) palette.onBackgroundVariant else MaterialTheme.colorScheme.onSurfaceVariant
    val accent = if (useArtworkBackdrop) palette.accent else MaterialTheme.colorScheme.primary
    val sheetShape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        shape = sheetShape,
        containerColor = if (useArtworkBackdrop) Color.Transparent else MaterialTheme.colorScheme.surfaceContainerHigh,
        dragHandle = {
            Box(
                Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 4.dp),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    Modifier
                        .size(width = 34.dp, height = 4.dp)
                        .clip(CircleShape)
                        .background((if (useArtworkBackdrop) palette.onBackground else MaterialTheme.colorScheme.onSurface).copy(alpha = 0.38f)),
                )
            }
        },
    ) {
        Box(Modifier.fillMaxWidth().clip(sheetShape)) {
            if (useArtworkBackdrop) {
                ArtworkBackdrop(
                    palette = palette,
                    imageUrl = song?.thumbnailUrl,
                    modifier = Modifier.matchParentSize(),
                    washFraction = 0.75f,
                    artPx = ROW_ART_PX,
                )
            }
            Column(
                Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 24.dp),
            ) {
                Text(
                    text = stringResource(R.string.playback_tuning),
                    style = MaterialTheme.typography.titleLarge,
                    color = foreground,
                    modifier = Modifier.padding(top = 8.dp, bottom = 16.dp),
                )
                Text(
                    text = stringResource(R.string.playback_speed) + " · " + String.format(Locale.ROOT, "%.1fx", speed),
                    style = MaterialTheme.typography.titleMedium,
                    color = foreground,
                )
                Slider(
                    value = speed,
                    onValueChange = { speed = it },
                    valueRange = 0.1f..10.0f,
                    steps = 98,
                    colors = SliderDefaults.colors(
                        thumbColor = accent,
                        activeTrackColor = accent,
                        inactiveTrackColor = secondary.copy(alpha = 0.28f),
                        activeTickColor = foreground.copy(alpha = 0.65f),
                        inactiveTickColor = secondary.copy(alpha = 0.45f),
                    ),
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = stringResource(R.string.playback_pitch) + " · " + String.format(Locale.ROOT, "%.2fx", pitch),
                    style = MaterialTheme.typography.titleMedium,
                    color = foreground,
                )
                Slider(
                    value = pitch,
                    onValueChange = { pitch = it },
                    valueRange = 0.5f..2.0f,
                    steps = 29,
                    colors = SliderDefaults.colors(
                        thumbColor = accent,
                        activeTrackColor = accent,
                        inactiveTrackColor = secondary.copy(alpha = 0.28f),
                        activeTickColor = foreground.copy(alpha = 0.65f),
                        inactiveTickColor = secondary.copy(alpha = 0.45f),
                    ),
                )
                Row(
                    Modifier.fillMaxWidth().padding(top = 8.dp),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TextButton(onClick = onDismiss) {
                        Text(stringResource(R.string.cancel), color = accent)
                    }
                    TextButton(onClick = {
                        AppSettings.setPlaybackSpeed(speed)
                        AppSettings.setPlaybackPitch(pitch)
                        onDismiss()
                    }) {
                        Text(stringResource(R.string.save), color = accent)
                    }
                }
            }
        }
    }
}

/**
 * How far short of the end a seek is allowed to land.
 *
 * Seeking to the final millisecond is indistinguishable from the track running
 * out, so it starts the next song — which is not what anyone dragging to the end
 * of the bar, or tapping the last line of a lyric, is asking for. A second back
 * from the end plays the outro instead.
 */
private const val SEEK_END_GUARD_MS = 1_000L

/**
 * How far a detail page scrolls before its title moves up into the bar.
 *
 * Roughly the height of the sleeve and the credit stacked above the Play pair,
 * so the two titles hand over as the header one leaves rather than sitting on
 * screen together. The bar cross-fades over 220ms, which absorbs the difference
 * between that estimate and a particular page's real header.
 */
private val DETAIL_TITLE_DROP = 320.dp

private const val TAB_SONGS = 0
private const val TAB_ALBUMS = 1
private const val TAB_ARTISTS = 2
private const val TAB_LIBRARY = 3
private const val TAB_SEARCH = 4
private const val TAB_ALBUM_ARTISTS = 5
private const val TAB_FOLDERS = 6
private const val TAB_HOME = 7
private const val LIBRARY_FAVORITES_REQUEST = com.music.bitchord.feature.library.ui.LIBRARY_OPEN_FAVORITES



/**
 * What a tab's key is prefixed with in the content switcher above.
 *
 * The index is read back off it there rather than off `selectedTab`, so the
 * prefix has to be the one thing both the writing and the reading agree on.
 */
private const val TAB_KEY = "tab:"

/**
 * The player sheet's shape: square, as [RectangleShape] was, but reaching a
 * whole sheet's height above the sheet's top edge.
 *
 * The sheet's Surface clips its content to this shape, and on the way down
 * to the mini player the artwork travels ahead of the sheet carrying it —
 * up above the sheet's top edge, where a plain rectangle cut it off mid-air,
 * leaving only its lower part to arrive in the bar. Nothing else is drawn
 * outside the sheet (its background is transparent and it casts no shadow),
 * so at rest this is the rectangle it replaces.
 */
private object PlayerSheetShape : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline =
        Outline.Rectangle(Rect(0f, -size.height, size.width, size.height))
}

/** Lays the page out and shows it, or keeps it composed but unmeasured and unplaced. */
private fun Modifier.shownOrParked(shown: Boolean): Modifier =
    layout { measurable, constraints ->
        if (!shown) {
            layout(0, 0) {}
        } else {
            val placeable = measurable.measure(constraints)
            layout(placeable.width, placeable.height) { placeable.place(0, 0) }
        }
    }


/** The narrowest either side of the divider may be dragged to: the split's own minimums. */
private val DOCKED_PAGE_MIN_WIDTH_FOR_DIVIDER = 360.dp
private val DOCKED_PANE_MIN_WIDTH_FOR_DIVIDER = 340.dp

/**
 * One side of the page / player split: its rounded inner corners and, while the
 * divider is dragged, the stretch to the width it is being pulled to and the
 * blur over it. All read in the draw phase, so a drag never recomposes or lays
 * out either side again.
 */
private fun Modifier.dockedPaneLayer(
    shape: androidx.compose.ui.graphics.Shape,
    scaleX: () -> Float,
    originX: Float,
    blur: () -> Float,
): Modifier = this
    .graphicsLayer {
        this.scaleX = scaleX()
        transformOrigin = androidx.compose.ui.graphics.TransformOrigin(originX, 0.5f)
        this.shape = shape
        clip = true
        val b = blur()
        renderEffect = if (b > 0.01f) {
            androidx.compose.ui.graphics.BlurEffect(
                28.dp.toPx() * b,
                28.dp.toPx() * b,
                androidx.compose.ui.graphics.TileMode.Clamp,
            )
        } else {
            null
        }
    }
    .drawWithContent {
        drawContent()
        val b = blur()
        if (b > 0.01f) drawRect(Color.Black.copy(alpha = 0.25f * b))
    }

/**
 * The handle between the page and a docked player, and the strip around it that
 * takes the drag. Laid over both sides rather than placed in the row, so it can
 * be wider to the finger than the 12dp gap it sits in. A double tap puts the
 * split back where it started.
 */
@Composable
private fun DockDivider(
    centerX: () -> Float,
    dragging: Boolean,
    blur: () -> Float,
    pageCenterX: () -> Float,
    paneCenterX: () -> Float,
    onDragStart: () -> Unit,
    onDrag: (Float) -> Unit,
    onDragEnd: () -> Unit,
    onReset: () -> Unit,
    blurAnim: androidx.compose.animation.core.Animatable<Float, androidx.compose.animation.core.AnimationVector1D>,
) {
    val scope = rememberCoroutineScope()
    val haptics = androidx.compose.ui.platform.LocalHapticFeedback.current
    val touchWidth = 28.dp
    val grow by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (dragging) 1f else 0f,
        animationSpec = androidx.compose.animation.core.tween(160),
        label = "dividerHandle",
    )
    val handleColor = MaterialTheme.colorScheme.onSurface
    // The two sides' names, while they are blurred past reading.
    if (dragging || blurAnim.value > 0.01f) {
        val labels = listOf(
            stringResource(R.string.divider_page) to pageCenterX,
            stringResource(R.string.divider_player) to paneCenterX,
        )
        Box(Modifier.fillMaxSize().graphicsLayer { alpha = blur() }) {
            for ((label, cx) in labels) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    modifier = Modifier.layout { m, c ->
                        val pl = m.measure(c.copy(minWidth = 0, minHeight = 0))
                        layout(c.maxWidth, c.maxHeight) {
                            pl.place((cx() - pl.width / 2f).roundToInt(), (c.maxHeight - pl.height) / 2)
                        }
                    },
                )
            }
        }
    }
    Box(
        Modifier
            .fillMaxHeight()
            .width(touchWidth)
            .offset { IntOffset((centerX() - touchWidth.toPx() / 2f).roundToInt(), 0) }
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onDragStart = {
                        onDragStart()
                        haptics.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress)
                        scope.launch { blurAnim.animateTo(1f, androidx.compose.animation.core.tween(140)) }
                    },
                    onDragEnd = {
                        onDragEnd()
                        scope.launch { blurAnim.animateTo(0f, androidx.compose.animation.core.tween(240)) }
                    },
                    onDragCancel = {
                        onDragEnd()
                        scope.launch { blurAnim.animateTo(0f, androidx.compose.animation.core.tween(240)) }
                    },
                    onHorizontalDrag = { change, dx ->
                        change.consume()
                        onDrag(dx)
                    },
                )
            }
            .pointerInput(Unit) {
                detectTapGestures(onDoubleTap = { onReset() })
            }
            .drawBehind {
                val w = (4.dp + 2.dp * grow).toPx()
                val h = (48.dp + 16.dp * grow).toPx()
                drawRoundRect(
                    color = handleColor.copy(alpha = 0.55f + 0.4f * grow),
                    topLeft = androidx.compose.ui.geometry.Offset((size.width - w) / 2f, (size.height - h) / 2f),
                    size = androidx.compose.ui.geometry.Size(w, h),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(w / 2f),
                )
            },
    )
}

/** The glass's art colour with coloured glass off: none. */
private val NoGlassArtColor: () -> androidx.compose.ui.graphics.Color = { androidx.compose.ui.graphics.Color.Unspecified }
