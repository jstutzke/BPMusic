package com.bpmusic.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bpmusic.app.ui.components.BPTopBar
import com.bpmusic.app.ui.components.BigButton
import com.bpmusic.app.ui.components.Heart
import com.bpmusic.app.ui.components.HeroHeart
import com.bpmusic.app.ui.components.ScreenColumn
import com.bpmusic.app.ui.theme.BPMusicTheme

/** Figma frame "Home Screen". */
@Composable
fun HomeScreen(
    onStartRun: () -> Unit,
    onStats: () -> Unit,
    onFriends: () -> Unit,
    onMusic: () -> Unit,
) {
    ScreenColumn {
        BPTopBar(onHome = null)
        HeroHeart(bpm = "128 bpm", modifier = Modifier.padding(top = 40.dp))
        Column(
            modifier = Modifier.padding(start = 11.dp, end = 11.dp, top = 15.dp),
            verticalArrangement = Arrangement.spacedBy(15.dp),
        ) {
            BigButton("Start a Run", onStartRun, Modifier.fillMaxWidth())
            BigButton("My Stats", onStats, Modifier.fillMaxWidth())
            BigButton("Friends", onFriends, Modifier.fillMaxWidth())
            BigButton("Music", onMusic, Modifier.fillMaxWidth())
        }
    }
}

/** Figma frame "Run Menu". */
@Composable
fun RunMenuScreen(
    onHome: () -> Unit,
    onIntervals: () -> Unit,
    onByTime: () -> Unit,
    onByDistance: () -> Unit,
    onRecents: () -> Unit,
) {
    ScreenColumn {
        BPTopBar(onHome = onHome)
        Column(
            modifier = Modifier.padding(start = 15.dp, end = 24.dp, top = 76.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp),
        ) {
            RunMenuRow("Intervals", onIntervals)
            RunMenuRow("By Time", onByTime)
            RunMenuRow("By Distance", onByDistance)
            RunMenuRow("Recents", onRecents)
        }
    }
}

@Composable
private fun RunMenuRow(label: String, onClick: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Heart(Modifier.weight(0.39f))
        Spacer(Modifier.width(9.dp))
        BigButton(label, onClick, Modifier.weight(0.61f), showIcon = false)
    }
}

@Preview(widthDp = 412, heightDp = 917)
@Composable
private fun HomePreview() {
    BPMusicTheme { HomeScreen({}, {}, {}, {}) }
}

@Preview(widthDp = 412, heightDp = 917)
@Composable
private fun RunMenuPreview() {
    BPMusicTheme { RunMenuScreen({}, {}, {}, {}, {}) }
}
