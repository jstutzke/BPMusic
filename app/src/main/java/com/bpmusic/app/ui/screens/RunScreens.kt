package com.bpmusic.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bpmusic.app.R
import com.bpmusic.app.ui.components.BPTopBar
import com.bpmusic.app.ui.components.BigButton
import com.bpmusic.app.ui.components.HeroHeart
import com.bpmusic.app.ui.components.PageTitle
import com.bpmusic.app.ui.components.PushToBottom
import com.bpmusic.app.ui.components.RunPostCard
import com.bpmusic.app.ui.components.ScreenColumn
import com.bpmusic.app.ui.theme.BPMusicTheme
import kotlinx.coroutines.delay

/** Figma frame "Run - Active". The elapsed-time clock ticks, starting at the design's 07:52. */
@Composable
fun ActiveRunScreen(onEndRun: () -> Unit) {
    var seconds by rememberSaveable { mutableIntStateOf(7 * 60 + 52) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            seconds++
        }
    }
    val elapsed = "%02d:%02d".format(seconds / 60, seconds % 60)

    ScreenColumn {
        HeroHeart(bpm = "128 bpm", modifier = Modifier.padding(top = 120.dp))
        Row(
            modifier = Modifier
                .padding(top = 31.dp)
                .fillMaxWidth()
                .height(106.dp)
                .background(MaterialTheme.colorScheme.surfaceContainer),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StatCell("0.65", "Distance", Modifier.weight(1f))
            StatCell("9 min/mile", "Pace", Modifier.weight(1f))
            StatCell(elapsed, "Time Elapsed", Modifier.weight(1f))
        }
        Spacer(Modifier.height(39.dp))
        BigButton("End Run", onEndRun, Modifier.align(Alignment.CenterHorizontally).widthIn(min = 228.dp))
        Image(
            painter = painterResource(R.drawable.now_playing),
            contentDescription = "Now playing: Episode 7: Pressure, Stay Free: The Story of The Clash",
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(horizontal = 17.dp)
                .padding(top = 18.dp)
                .widthIn(max = 377.dp)
                .fillMaxWidth()
                .aspectRatio(377f / 120f),
            contentScale = ContentScale.Crop,
        )
    }
}

@Composable
private fun StatCell(value: String, label: String, modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.labelLarge, color = Color.Black, textAlign = TextAlign.Center)
        Spacer(Modifier.height(4.dp))
        Text(
            label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

/** Figma frame "End of Run". */
@Composable
fun EndOfRunScreen(onHome: () -> Unit, onShare: () -> Unit) {
    ScreenColumn {
        BPTopBar(onHome = onHome)
        PageTitle("Great job!")
        RunPostCard(
            name = "Julia",
            title = "Sunday Morning Pop Run",
            subhead = "2 miles, 23 minutes. Average bpm of 128.",
            modifier = Modifier.padding(start = 26.dp, end = 24.dp, top = 74.dp),
        )
        PushToBottom(minGap = 48.dp)
        BigButton("Share Run", onShare, Modifier.align(Alignment.CenterHorizontally).widthIn(min = 249.dp))
        Spacer(Modifier.height(120.dp))
    }
}

@Preview(widthDp = 412, heightDp = 917)
@Composable
private fun ActiveRunPreview() {
    BPMusicTheme { ActiveRunScreen {} }
}
