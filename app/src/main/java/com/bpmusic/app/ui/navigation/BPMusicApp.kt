package com.bpmusic.app.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bpmusic.app.ui.screens.ActiveRunScreen
import com.bpmusic.app.ui.screens.EndOfRunScreen
import com.bpmusic.app.ui.screens.FriendsScreen
import com.bpmusic.app.ui.screens.HomeScreen
import com.bpmusic.app.ui.screens.IntervalsScreen
import com.bpmusic.app.ui.screens.MusicScreen
import com.bpmusic.app.ui.screens.RecentRunsScreen
import com.bpmusic.app.ui.screens.RunMenuScreen
import com.bpmusic.app.ui.screens.RunSetupScreen
import com.bpmusic.app.ui.screens.StatsScreen

/** One route per Figma frame ("Run - Recent 2" is the selected state inside RUN_RECENT). */
object Routes {
    const val HOME = "home"
    const val RUN_MENU = "run_menu"
    const val RUN_TIME = "run_time"
    const val RUN_DISTANCE = "run_distance"
    const val RUN_INTERVALS = "run_intervals"
    const val RUN_RECENT = "run_recent"
    const val RUN_ACTIVE = "run_active"
    const val END_OF_RUN = "end_of_run"
    const val STATS = "stats"
    const val FRIENDS = "friends"
    const val MUSIC = "music"
}

@Composable
fun BPMusicApp() {
    val nav = rememberNavController()
    val goHome: () -> Unit = { nav.popBackStack(Routes.HOME, inclusive = false) }
    val startRun: () -> Unit = { nav.navigate(Routes.RUN_ACTIVE) }

    // On tablets / landscape the phone layout is centred and capped at 480dp wide.
    Box(
        modifier = Modifier.fillMaxSize().background(Color.White).safeDrawingPadding(),
        contentAlignment = Alignment.TopCenter,
    ) {
        NavHost(
            navController = nav,
            startDestination = Routes.HOME,
            modifier = Modifier.widthIn(max = 480.dp).fillMaxHeight(),
        ) {
            composable(Routes.HOME) {
                HomeScreen(
                    onStartRun = { nav.navigate(Routes.RUN_MENU) },
                    onStats = { nav.navigate(Routes.STATS) },
                    onFriends = { nav.navigate(Routes.FRIENDS) },
                    onMusic = { nav.navigate(Routes.MUSIC) },
                )
            }
            composable(Routes.RUN_MENU) {
                RunMenuScreen(
                    onHome = goHome,
                    onIntervals = { nav.navigate(Routes.RUN_INTERVALS) },
                    onByTime = { nav.navigate(Routes.RUN_TIME) },
                    onByDistance = { nav.navigate(Routes.RUN_DISTANCE) },
                    onRecents = { nav.navigate(Routes.RUN_RECENT) },
                )
            }
            composable(Routes.RUN_TIME) {
                RunSetupScreen("Run By Time", "time goal", "Enter time goal.", goHome, startRun)
            }
            composable(Routes.RUN_DISTANCE) {
                // The Figma frame still says "Enter time goal." here; kept to match the design.
                RunSetupScreen("Run By Distance", "distance goal", "Enter time goal.", goHome, startRun)
            }
            composable(Routes.RUN_INTERVALS) { IntervalsScreen(goHome, startRun) }
            composable(Routes.RUN_RECENT) { RecentRunsScreen(goHome, startRun) }
            composable(Routes.RUN_ACTIVE) {
                ActiveRunScreen(onEndRun = {
                    // Ending a run replaces it, so Back from "Great job!" doesn't resume the run.
                    nav.navigate(Routes.END_OF_RUN) { popUpTo(Routes.RUN_ACTIVE) { inclusive = true } }
                })
            }
            composable(Routes.END_OF_RUN) {
                EndOfRunScreen(onHome = goHome, onShare = { nav.navigate(Routes.FRIENDS) })
            }
            composable(Routes.STATS) { StatsScreen(goHome) }
            composable(Routes.FRIENDS) { FriendsScreen(goHome) }
            composable(Routes.MUSIC) { MusicScreen(goHome) }
        }
    }
}
