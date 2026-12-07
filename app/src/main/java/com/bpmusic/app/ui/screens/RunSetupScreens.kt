package com.bpmusic.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bpmusic.app.ui.components.BPTopBar
import com.bpmusic.app.ui.components.BigButton
import com.bpmusic.app.ui.components.BpmSlider
import com.bpmusic.app.ui.components.GenreTab
import com.bpmusic.app.ui.components.HorizontalCard
import com.bpmusic.app.ui.components.PageTitle
import com.bpmusic.app.ui.components.PushToBottom
import com.bpmusic.app.ui.components.ScreenColumn
import com.bpmusic.app.ui.components.SectionLabel
import com.bpmusic.app.ui.theme.BPMusicTheme

// "Tab" is unedited placeholder text in the Figma file; kept so the screen matches.
private val Genres = listOf("Pop", "Folk", "70s Rock", "Tab", "See More...")

/** Figma frames "Run - Time" and "Run - Distance" (same layout, different title). */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RunSetupScreen(
    title: String,
    goalDescription: String,
    supportingText: String,
    onHome: () -> Unit,
    onBegin: () -> Unit,
) {
    var bpm by rememberSaveable { mutableFloatStateOf(130f) }
    var goal by rememberSaveable { mutableStateOf("") }
    val selectedGenres = remember { mutableStateListOf<String>() }

    ScreenColumn {
        BPTopBar(onHome = onHome)
        PageTitle(title)

        Column(Modifier.padding(start = 34.dp, end = 24.dp, top = 44.dp)) {
            SectionLabel("Select BPM:")
            Spacer(Modifier.height(17.dp))
            BpmSlider(bpm, { bpm = it }, Modifier.offset(x = (-5).dp).fillMaxWidth())
        }

        TextField(
            value = goal,
            onValueChange = { goal = it },
            modifier = Modifier.padding(start = 27.dp, top = 53.dp).width(210.dp),
            placeholder = { Text("Input") },
            trailingIcon = {
                IconButton(onClick = { goal = "" }) {
                    Icon(Icons.Outlined.Cancel, contentDescription = "Clear $goalDescription")
                }
            },
            supportingText = { Text(supportingText) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        )

        SectionLabel("Select a genre:", Modifier.padding(start = 34.dp, top = 70.dp))
        FlowRow(
            modifier = Modifier.padding(start = 35.dp, end = 18.dp, top = 22.dp),
            horizontalArrangement = Arrangement.spacedBy(23.dp),
            verticalArrangement = Arrangement.spacedBy(29.dp),
        ) {
            Genres.forEach { genre ->
                GenreTab(genre, selected = genre in selectedGenres) {
                    if (genre in selectedGenres) selectedGenres.remove(genre) else selectedGenres.add(genre)
                }
            }
        }

        PushToBottom(minGap = 48.dp)
        BigButton("Begin!", onBegin, Modifier.align(Alignment.CenterHorizontally).widthIn(min = 207.dp))
    }
}

private data class Interval(val distance: String, val pace: String)

/** Figma frame "Run - Intervals". */
@Composable
fun IntervalsScreen(onHome: () -> Unit, onBegin: () -> Unit) {
    val custom = remember {
        mutableStateListOf(Interval("400 meters", "4 min/mile"), Interval("400 meters", "20 min/mile"))
    }
    ScreenColumn {
        BPTopBar(onHome = onHome)
        PageTitle("Interval Run")
        Column(
            modifier = Modifier.padding(horizontal = 24.dp).padding(top = 36.dp),
            verticalArrangement = Arrangement.spacedBy(13.dp),
        ) {
            HorizontalCard("Ladder Intervals", "800m to 400m and back up.", onClick = {})
            HorizontalCard("800m Repeats", "6 by 800m.", onClick = {})
            HorizontalCard("4 Mile Fartlek", "4 miles at varying paces.", onClick = {})
        }
        IconButton(onClick = {}, modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 4.dp)) {
            Icon(Icons.Filled.MoreHoriz, contentDescription = "More intervals")
        }
        SectionLabel("Custom Intervals", Modifier.padding(start = 31.dp, top = 12.dp))
        Column(Modifier.padding(start = 31.dp, top = 8.dp)) {
            custom.forEach { item ->
                Row(
                    modifier = Modifier.width(280.dp).height(52.dp).padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(item.distance, style = MaterialTheme.typography.bodyLarge)
                    Text(
                        item.pace,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        IconButton(
            onClick = { custom.add(Interval("400 meters", "8 min/mile")) },
            modifier = Modifier.padding(start = 155.dp).size(40.dp),
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Add interval")
        }
        PushToBottom(minGap = 48.dp)
        BigButton("Begin!", onBegin, Modifier.align(Alignment.CenterHorizontally).widthIn(min = 207.dp))
    }
}

/** Figma frames "Run - Recent" (nothing picked) and "Run - Recent 2" (a run picked, Begin! shown). */
@Composable
fun RecentRunsScreen(onHome: () -> Unit, onBegin: () -> Unit) {
    var selected by rememberSaveable { mutableIntStateOf(-1) }
    val runs = listOf(
        "Wednesday 11/11" to "3 miles, 35 minutes.",
        "Sunday 11/8" to "1.75 miles, 20 minutes.",
        "Friday 11/6" to "3 miles, 38 minutes.",
    )
    ScreenColumn {
        BPTopBar(onHome = onHome)
        PageTitle("Recent Runs")
        Column(
            modifier = Modifier.padding(horizontal = 24.dp).padding(top = 36.dp),
            verticalArrangement = Arrangement.spacedBy(13.dp),
        ) {
            runs.forEachIndexed { i, (day, summary) ->
                HorizontalCard(day, summary, selected = i == selected, onClick = { selected = i })
            }
        }
        IconButton(onClick = {}, modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 4.dp)) {
            Icon(Icons.Filled.MoreHoriz, contentDescription = "More runs")
        }
        if (selected >= 0) {
            PushToBottom(minGap = 48.dp)
            BigButton("Begin!", onBegin, Modifier.align(Alignment.CenterHorizontally).widthIn(min = 207.dp))
        }
    }
}

@Preview(widthDp = 412, heightDp = 917)
@Composable
private fun RunTimePreview() {
    BPMusicTheme { RunSetupScreen("Run By Time", "time goal", "Enter time goal.", {}, {}) }
}

@Preview(widthDp = 412, heightDp = 917)
@Composable
private fun IntervalsPreview() {
    BPMusicTheme { IntervalsScreen({}, {}) }
}
