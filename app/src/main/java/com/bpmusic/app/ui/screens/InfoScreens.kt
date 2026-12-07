package com.bpmusic.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bpmusic.app.R
import com.bpmusic.app.ui.components.BPTopBar
import com.bpmusic.app.ui.components.HorizontalCard
import com.bpmusic.app.ui.components.PageTitle
import com.bpmusic.app.ui.components.RunPostCard
import com.bpmusic.app.ui.components.ScreenColumn
import com.bpmusic.app.ui.components.SectionLabel
import com.bpmusic.app.ui.theme.BPMusicTheme

/** Figma frame "My Stats". The averages have no values in the design, so they're left blank. */
@Composable
fun StatsScreen(onHome: () -> Unit) {
    ScreenColumn {
        BPTopBar(onHome = onHome)
        PageTitle("My Stats", topPadding = 14.dp)
        Image(
            painter = painterResource(R.drawable.stats_chart),
            contentDescription = "Line chart comparing two weeks of runs",
            modifier = Modifier
                .padding(start = 22.dp, end = 22.dp, top = 21.dp)
                .fillMaxWidth()
                .aspectRatio(358f / 208f),
            contentScale = ContentScale.Fit,
        )
        Column(Modifier.padding(start = 22.dp, end = 24.dp, top = 18.dp)) {
            SectionLabel("Distance Averages", bold = true)
            Spacer(Modifier.height(7.dp))
            StatLines()
            SectionLabel("BPM Averages", Modifier.padding(top = 18.dp), bold = true)
            StatLines()
            SectionLabel("Recent Playlists", Modifier.padding(top = 18.dp), bold = true)
        }
    }
}

@Composable
private fun StatLines() {
    listOf("Past week:", "Past 30 days:", "Past year:").forEach {
        Text(
            it,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
        )
    }
}

/** Figma frame "Friends". */
@Composable
fun FriendsScreen(onHome: () -> Unit) {
    ScreenColumn {
        BPTopBar(onHome = onHome)
        PageTitle("Friends", topPadding = 21.dp)
        Column(Modifier.padding(start = 26.dp, end = 24.dp, top = 8.dp)) {
            repeat(2) {
                RunPostCard(
                    name = "Julia",
                    title = "Sunday Morning Pop Run",
                    subhead = "2 miles, 23 minutes. Average bpm of 136.",
                )
            }
        }
    }
}

/** Figma frame "Music". */
@Composable
fun MusicScreen(onHome: () -> Unit) {
    val uriHandler = LocalUriHandler.current
    ScreenColumn {
        BPTopBar(onHome = onHome)
        PageTitle("Music", topPadding = 14.dp)
        Column(Modifier.padding(start = 40.dp, end = 24.dp, top = 18.dp)) {
            Text(
                "BPMusic uses your linked Spotify account to make and provide your running playlists.",
                style = MaterialTheme.typography.headlineSmall,
                color = Color.Black,
            )
            Spacer(Modifier.height(32.dp))
            Text("Your linked account is:", style = MaterialTheme.typography.headlineSmall, color = Color.Black)
        }
        Image(
            painter = painterResource(R.drawable.spotify_account),
            contentDescription = "Linked Spotify profile",
            modifier = Modifier
                .padding(start = 26.dp, end = 20.dp, top = 12.dp)
                .fillMaxWidth()
                .aspectRatio(366f / 212f),
            contentScale = ContentScale.Crop,
        )
        Text(
            "Go to Spotify",
            modifier = Modifier
                .padding(start = 26.dp, top = 15.dp)
                .clickable(role = Role.Button) { uriHandler.openUri("https://open.spotify.com") },
            style = MaterialTheme.typography.headlineSmall,
            color = Color.Black,
            textDecoration = TextDecoration.Underline,
        )
        SectionLabel("Recent Playlists", Modifier.padding(start = 26.dp, top = 41.dp), bold = true)
        Column(
            modifier = Modifier.padding(start = 30.dp, end = 24.dp, top = 11.dp),
            verticalArrangement = Arrangement.spacedBy(11.dp),
        ) {
            // "Millenial" is spelled as in the Figma file.
            HorizontalCard("Millenial Hopecore", "47 songs", onClick = {})
            HorizontalCard("Millenial Hopecore", "47 songs", onClick = {})
        }
    }
}

@Preview(widthDp = 412, heightDp = 917)
@Composable
private fun MusicPreview() {
    BPMusicTheme { MusicScreen {} }
}
