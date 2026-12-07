package com.bpmusic.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Stars
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.bpmusic.app.R
import com.bpmusic.app.ui.theme.BrandTextStyle
import com.bpmusic.app.ui.theme.HomeLinkTextStyle
import com.bpmusic.app.ui.theme.PageTitleTextStyle
import com.bpmusic.app.ui.theme.PlaceholderImage
import kotlin.math.roundToInt

/* ======================= Layout helpers ======================= */

/**
 * A full-height, scrollable screen. Children can use Modifier.weight() to push
 * content (e.g. the bottom call-to-action button) to the bottom when there's room.
 */
@Composable
fun ScreenColumn(content: @Composable ColumnScope.() -> Unit) {
    BoxWithConstraints(Modifier.fillMaxSize().background(Color.White)) {
        val viewport = maxHeight
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
            Column(
                modifier = Modifier.fillMaxWidth().heightIn(min = viewport).padding(bottom = 32.dp),
                content = content,
            )
        }
    }
}

/** Fixed gap followed by flexible space, so a CTA sits at the bottom on tall screens. */
@Composable
fun ColumnScope.PushToBottom(minGap: Dp) {
    Spacer(Modifier.height(minGap))
    Spacer(Modifier.weight(1f))
}

/* ======================= Top bar ======================= */

/**
 * App header: music-note logo (home) or back arrow labelled "home" (all other screens),
 * the BPMusic wordmark, and the profile avatar.
 */
@Composable
fun BPTopBar(onHome: (() -> Unit)?) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 22.dp, end = 22.dp, top = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.width(56.dp)) {
            if (onHome == null) {
                Icon(
                    Icons.Filled.MusicNote,
                    contentDescription = null,
                    modifier = Modifier.size(44.dp),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            } else {
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(onClick = onHome)
                        .padding(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back to home",
                        tint = Color.Black,
                    )
                    Text("home", style = HomeLinkTextStyle)
                }
            }
        }
        Text(
            text = "BPMusic",
            modifier = Modifier.weight(1f),
            style = BrandTextStyle,
            textAlign = TextAlign.Center,
            maxLines = 1,
            softWrap = false,
        )
        Box(Modifier.width(56.dp), contentAlignment = Alignment.CenterEnd) {
            ProfileAvatar()
        }
    }
}

@Composable
fun ProfileAvatar(onClick: () -> Unit = {}) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            Icons.Outlined.Person,
            contentDescription = "Profile",
            modifier = Modifier.size(28.dp),
            tint = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    }
}

@Composable
fun PageTitle(text: String, topPadding: Dp = 28.dp) {
    Text(
        text = text,
        modifier = Modifier.fillMaxWidth().padding(top = topPadding),
        style = PageTitleTextStyle,
        textAlign = TextAlign.Center,
    )
}

@Composable
fun SectionLabel(text: String, modifier: Modifier = Modifier, bold: Boolean = false) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
        color = MaterialTheme.colorScheme.onSecondaryContainer,
    )
}

/* ======================= Heart (M3 Shape Set / Heart) ======================= */

val HeartShape = GenericShape { size, _ ->
    val x = size.width / 100f
    val y = size.height / 100f
    moveTo(50f * x, 99f * y)
    lineTo(7.5f * x, 51f * y)
    cubicTo(-1.5f * x, 41f * y, -1.5f * x, 23.5f * y, 8.5f * x, 14.5f * y)
    cubicTo(18.5f * x, 5f * y, 33f * x, 5.5f * y, 41.5f * x, 14.5f * y)
    lineTo(50f * x, 24.5f * y)
    lineTo(58.5f * x, 14.5f * y)
    cubicTo(67f * x, 5.5f * y, 81.5f * x, 5f * y, 91.5f * x, 14.5f * y)
    cubicTo(101.5f * x, 23.5f * y, 101.5f * x, 41f * y, 92.5f * x, 51f * y)
    close()
}

@Composable
fun Heart(modifier: Modifier = Modifier, bpm: String? = null) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(HeartShape)
            .background(MaterialTheme.colorScheme.onErrorContainer)
            .then(if (bpm != null) Modifier.semantics { contentDescription = "Heart rate $bpm" } else Modifier),
        contentAlignment = Alignment.Center,
    ) {
        if (bpm != null) {
            Text(
                text = bpm,
                modifier = Modifier.offset(y = (-14).dp),
                style = BrandTextStyle,
                color = Color.White,
                maxLines = 1,
                softWrap = false,
            )
        }
    }
}

/** The large centred heart on Home and Active Run: 339dp, or 82% of the width on small phones. */
@Composable
fun HeroHeart(bpm: String, modifier: Modifier = Modifier) {
    BoxWithConstraints(modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
        val w = minOf(339.dp, maxWidth * 0.82f)
        Heart(Modifier.width(w), bpm)
    }
}

/* ======================= Large connected-segment button ======================= */

@Composable
fun BigButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showIcon: Boolean = true,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(96.dp),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = if (showIcon) 32.dp else 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (showIcon) {
                Icon(Icons.Outlined.Stars, contentDescription = null, modifier = Modifier.size(32.dp))
                Spacer(Modifier.width(12.dp))
            }
            Text(text, style = MaterialTheme.typography.headlineSmall, maxLines = 1)
        }
    }
}

/* ======================= Avatars & media placeholder ======================= */

@Composable
fun MonogramAvatar(letter: String = "A") {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            letter,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    }
}

/** The kit's grey "shapes" image placeholder used in card media slots. */
@Composable
fun MediaPlaceholder(modifier: Modifier = Modifier) {
    val shapeColor = MaterialTheme.colorScheme.outlineVariant
    Box(modifier.background(PlaceholderImage), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(48.dp)) {
            val u = size.width / 48f
            val triangle = Path().apply {
                moveTo(24f * u, 6f * u)
                lineTo(34f * u, 22.5f * u)
                lineTo(14f * u, 22.5f * u)
                close()
            }
            drawPath(triangle, shapeColor)
            drawCircle(shapeColor, radius = 7f * u, center = Offset(13f * u, 34f * u))
            drawRoundRect(
                shapeColor,
                topLeft = Offset(26f * u, 27f * u),
                size = Size(16f * u, 15f * u),
                cornerRadius = CornerRadius(3.5f * u),
            )
        }
    }
}

/* ======================= Outlined horizontal card ======================= */

@Composable
fun HorizontalCard(
    header: String,
    subhead: String,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    onClick: (() -> Unit)? = null,
) {
    val shape = RoundedCornerShape(12.dp)
    val focusColor = MaterialTheme.colorScheme.secondary
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
            // Selected state = M3 focus indicator: 3dp outline, 2dp outside the card.
            .drawWithContent {
                drawContent()
                if (selected) {
                    val inset = 3.5.dp.toPx()
                    drawRoundRect(
                        color = focusColor,
                        topLeft = Offset(-inset, -inset),
                        size = Size(size.width + inset * 2, size.height + inset * 2),
                        cornerRadius = CornerRadius(12.dp.toPx() + inset),
                        style = Stroke(width = 3.dp.toPx()),
                    )
                }
            }
            .clip(shape)
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, shape)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
    ) {
        Row(
            modifier = Modifier.weight(1f).fillMaxHeight().padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            MonogramAvatar()
            Spacer(Modifier.width(16.dp))
            Column {
                Text(
                    header,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    subhead,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        MediaPlaceholder(Modifier.fillMaxHeight().width(80.dp))
    }
}

/* ======================= Genre tab (Secondary tabs / icon + label) ======================= */

@Composable
fun GenreTab(label: String, selected: Boolean, onClick: () -> Unit) {
    val indicator = MaterialTheme.colorScheme.primary
    val contentColor =
        if (selected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
    Row(
        modifier = Modifier
            .height(48.dp)
            .background(MaterialTheme.colorScheme.surface)
            .clickable(onClick = onClick)
            .drawBehind {
                if (selected) {
                    val h = 2.dp.toPx()
                    drawRect(indicator, topLeft = Offset(0f, size.height - h), size = Size(size.width, h))
                }
            }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(Icons.Outlined.Stars, contentDescription = null, tint = contentColor)
        Spacer(Modifier.width(8.dp))
        Text(label, style = MaterialTheme.typography.titleSmall, color = contentColor)
    }
}

/* ======================= BPM slider ======================= */

/** M3 standard slider (XSmall) with a value bubble shown while it's being dragged. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BpmSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    range: ClosedFloatingPointRange<Float> = 60f..200f,
) {
    val interaction = remember { MutableInteractionSource() }
    val dragged by interaction.collectIsDraggedAsState()
    val pressed by interaction.collectIsPressedAsState()
    Slider(
        value = value,
        onValueChange = { onValueChange(it.roundToInt().toFloat()) },
        modifier = modifier.semantics { contentDescription = "Target BPM" },
        valueRange = range,
        interactionSource = interaction,
        thumb = {
            Box {
                SliderDefaults.Thumb(interactionSource = interaction)
                if (dragged || pressed) {
                    Box(
                        Modifier
                            .align(Alignment.TopCenter)
                            // Report zero size so the bubble never shifts the thumb.
                            .layout { measurable, _ ->
                                val p = measurable.measure(Constraints())
                                layout(0, 0) { p.place(-p.width / 2, -p.height - 8.dp.roundToPx()) }
                            }
                            .background(MaterialTheme.colorScheme.onSurface, RoundedCornerShape(50))
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                    ) {
                        Text(
                            value.roundToInt().toString(),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.inverseOnSurface,
                        )
                    }
                }
            }
        },
    )
}

/* ======================= Run post (Stacked card) ======================= */

@Composable
fun RunPostCard(name: String, title: String, subhead: String, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().height(72.dp).padding(start = 16.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            MonogramAvatar()
            Spacer(Modifier.width(16.dp))
            Text(name, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
            IconButton(onClick = { /* not specified in the design */ }) {
                Icon(
                    Icons.Filled.MoreVert,
                    contentDescription = "More options",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Box(
            Modifier
                .fillMaxWidth()
                .aspectRatio(360f / 188f)
                .background(PlaceholderImage)
                .padding(horizontal = 11.dp),
        ) {
            Image(
                painter = painterResource(R.drawable.run_map),
                contentDescription = "Map of the run route",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        }
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(
                subhead,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
