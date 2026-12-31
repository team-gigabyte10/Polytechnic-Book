package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import coil.size.Size
import com.example.R
import com.example.domain.model.ReaderTheme
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.PolyBluePrimary
import com.example.ui.theme.PolyCyanTertiary
import kotlinx.coroutines.delay

@Composable
fun MarkdownBlockItem(
    block: MarkdownBlock,
    fontSizeSp: Int,
    textColor: Color,
    readerTheme: ReaderTheme
) {
    val isNight = readerTheme == ReaderTheme.NIGHT
    val accentBlue = if (isNight) Color(0xFF7DB4FF) else PolyBluePrimary
    val subtleSurface = when (readerTheme) {
        ReaderTheme.PAPER -> Color(0xFFEEF4FC)
        ReaderTheme.SEPIA -> Color(0xFFECE2CC)
        ReaderTheme.NIGHT -> Color(0xFF152238)
    }

    when (block) {
        is MarkdownBlock.Heading -> {
            val size = when (block.level) {
                1 -> (fontSizeSp + 7).sp
                2 -> (fontSizeSp + 4).sp
                3 -> (fontSizeSp + 2).sp
                else -> (fontSizeSp + 1).sp
            }
            Column(modifier = Modifier.padding(top = 14.dp, bottom = 6.dp)) {
                Text(
                    text = block.text,
                    fontFamily = DisplayFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = size,
                    lineHeight = (size.value + 7).sp,
                    color = if (block.level == 1) accentBlue else textColor
                )
                if (block.level == 1) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .width(48.dp)
                            .height(3.dp)
                            .clip(RoundedCornerShape(99.dp))
                            .background(accentBlue)
                    )
                }
            }
        }

        is MarkdownBlock.Paragraph -> {
            val formatted = remember(block.text, accentBlue, subtleSurface) {
                parseInlineMarkdown(block.text, accentBlue, subtleSurface)
            }
            Text(
                text = formatted,
                fontSize = fontSizeSp.sp,
                lineHeight = (fontSizeSp * 1.62f).sp,
                color = textColor,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }

        is MarkdownBlock.BulletItem -> {
            val formatted = remember(block.text, accentBlue, subtleSurface) {
                parseInlineMarkdown(block.text, accentBlue, subtleSurface)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp, horizontal = 4.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = "•",
                    fontSize = (fontSizeSp + 2).sp,
                    fontWeight = FontWeight.Bold,
                    color = accentBlue,
                    modifier = Modifier.padding(end = 10.dp)
                )
                Text(
                    text = formatted,
                    fontSize = fontSizeSp.sp,
                    lineHeight = (fontSizeSp * 1.56f).sp,
                    color = textColor,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        is MarkdownBlock.OrderedItem -> {
            val formatted = remember(block.text, accentBlue, subtleSurface) {
                parseInlineMarkdown(block.text, accentBlue, subtleSurface)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp, horizontal = 4.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = block.number,
                    fontSize = fontSizeSp.sp,
                    fontWeight = FontWeight.Bold,
                    color = accentBlue,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text(
                    text = formatted,
                    fontSize = fontSizeSp.sp,
                    lineHeight = (fontSizeSp * 1.56f).sp,
                    color = textColor,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        is MarkdownBlock.Quote -> {
            val formatted = remember(block.text, accentBlue, subtleSurface) {
                parseInlineMarkdown(block.text, accentBlue, subtleSurface)
            }
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = accentBlue.copy(alpha = if (isNight) 0.14f else 0.08f),
                border = BorderStroke(1.dp, accentBlue.copy(alpha = 0.28f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Filled.Lightbulb,
                        contentDescription = "Academic Note",
                        tint = accentBlue,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = formatted,
                        fontSize = (fontSizeSp - 1).sp,
                        lineHeight = ((fontSizeSp - 1) * 1.55f).sp,
                        color = textColor
                    )
                }
            }
        }

        is MarkdownBlock.CodeBlock -> {
            val clipboard = LocalClipboardManager.current
            var copied by remember { mutableStateOf(false) }
            LaunchedEffect(copied) {
                if (copied) {
                    delay(1800)
                    copied = false
                }
            }
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFF0C1829),
                border = BorderStroke(1.dp, Color(0xFF203A60)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF13243C))
                            .padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Code,
                                contentDescription = "Code Block",
                                tint = Color(0xFF7CC6FE),
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = block.language.uppercase(),
                                fontFamily = MonoFontFamily,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF9ED4FF)
                            )
                        }
                        Surface(
                            onClick = {
                                clipboard.setText(AnnotatedString(block.code))
                                copied = true
                            },
                            shape = RoundedCornerShape(8.dp),
                            color = Color.White.copy(alpha = if (copied) 0.16f else 0.08f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (copied) Icons.Filled.Check else Icons.Filled.ContentCopy,
                                    contentDescription = "Copy code",
                                    tint = if (copied) Color(0xFF6EE7A8) else Color(0xFFBBD9FF),
                                    modifier = Modifier.size(13.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (copied) "Copied" else "Copy",
                                    fontFamily = MonoFontFamily,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (copied) Color(0xFF6EE7A8) else Color(0xFFBBD9FF)
                                )
                            }
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(14.dp)
                    ) {
                        Text(
                            text = block.code,
                            fontFamily = MonoFontFamily,
                            fontSize = (fontSizeSp - 3).coerceAtLeast(11).sp,
                            lineHeight = ((fontSizeSp - 3).coerceAtLeast(11) * 1.5f).sp,
                            color = Color(0xFFE6F1FF)
                        )
                    }
                }
            }
        }

        is MarkdownBlock.DiagramBlock -> {
            var showZoomDialog by remember { mutableStateOf(false) }
            val gridColor = Color(0xFF3882F6).copy(alpha = 0.14f)
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFF0A2240),
                border = BorderStroke(1.dp, Color(0xFF2B6CB0)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clickable { showZoomDialog = true }
            ) {
                Column(
                    modifier = Modifier.drawBehind {
                        val step = 22.dp.toPx()
                        var x = 0f
                        while (x < size.width) {
                            drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1f)
                            x += step
                        }
                        var y = 0f
                        while (y < size.height) {
                            drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
                            y += step
                        }
                    }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF071A33).copy(alpha = 0.88f))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.AccountTree,
                                contentDescription = "Engineering Diagram",
                                tint = Color(0xFF67E8F9),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "BLUEPRINT DIAGRAM",
                                fontFamily = MonoFontFamily,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF93E5F7)
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.ZoomIn,
                                contentDescription = "Expand diagram",
                                tint = Color(0xFF93E5F7),
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = "Zoom",
                                fontFamily = MonoFontFamily,
                                fontSize = 10.sp,
                                color = Color(0xFF93E5F7)
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(14.dp)
                    ) {
                        Text(
                            text = block.diagram,
                            fontFamily = MonoFontFamily,
                            fontSize = (fontSizeSp - 3).coerceAtLeast(11).sp,
                            lineHeight = ((fontSizeSp - 3).coerceAtLeast(11) * 1.45f).sp,
                            color = Color(0xFFE0F7FA)
                        )
                    }
                }
            }

            if (showZoomDialog) {
                ZoomableLightboxDialog(
                    title = "Blueprint Diagram",
                    onDismiss = { showZoomDialog = false }
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color(0xFF0A2240),
                        border = BorderStroke(1.dp, Color(0xFF2B6CB0))
                    ) {
                        Text(
                            text = block.diagram,
                            fontFamily = MonoFontFamily,
                            fontSize = 13.sp,
                            lineHeight = 19.sp,
                            color = Color(0xFFE0F7FA),
                            modifier = Modifier.padding(18.dp)
                        )
                    }
                }
            }
        }

        is MarkdownBlock.MathBlock -> {
            val mathAccent = if (isNight) Color(0xFF67E8F9) else PolyCyanTertiary
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = subtleSurface,
                border = BorderStroke(1.dp, mathAccent.copy(alpha = 0.35f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Functions,
                            contentDescription = "Mathematical Formula",
                            tint = mathAccent,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "FORMULA",
                            fontFamily = MonoFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = mathAccent
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = block.formula,
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = (fontSizeSp + 1).sp,
                            color = textColor,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }
                }
            }
        }

        is MarkdownBlock.TableBlock -> {
            val tableBg = when (readerTheme) {
                ReaderTheme.PAPER -> Color.White
                ReaderTheme.SEPIA -> Color(0xFFFAF5E8)
                ReaderTheme.NIGHT -> Color(0xFF111D32)
            }
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = tableBg,
                border = BorderStroke(1.dp, accentBlue.copy(alpha = 0.3f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                    // Header row
                    Row(
                        modifier = Modifier.background(if (isNight) Color(0xFF1A365D) else PolyBluePrimary)
                    ) {
                        block.headers.forEach { header ->
                            val headerFormatted = remember(header) {
                                parseInlineMarkdown(header, Color(0xFFBAE6FD), Color.White.copy(alpha = 0.14f))
                            }
                            Text(
                                text = headerFormatted,
                                fontFamily = DisplayFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = (fontSizeSp - 2).coerceAtLeast(12).sp,
                                color = Color.White,
                                modifier = Modifier
                                    .widthIn(min = 120.dp)
                                    .padding(horizontal = 12.dp, vertical = 10.dp)
                            )
                        }
                    }
                    // Data rows
                    block.rows.forEachIndexed { idx, row ->
                        val rowBg = if (idx % 2 == 1) subtleSurface.copy(alpha = 0.65f) else Color.Transparent
                        Row(modifier = Modifier.background(rowBg)) {
                            row.forEach { cell ->
                                val cellFormatted = remember(cell, accentBlue, subtleSurface) {
                                    parseInlineMarkdown(cell, accentBlue, subtleSurface)
                                }
                                Text(
                                    text = cellFormatted,
                                    fontSize = (fontSizeSp - 2).coerceAtLeast(12).sp,
                                    color = textColor,
                                    modifier = Modifier
                                        .widthIn(min = 120.dp)
                                        .padding(horizontal = 12.dp, vertical = 9.dp)
                                )
                            }
                        }
                        if (idx < block.rows.lastIndex) {
                            HorizontalDivider(color = accentBlue.copy(alpha = 0.14f))
                        }
                    }
                }
            }
        }

        is MarkdownBlock.ImageBlock -> {
            val context = LocalContext.current
            var showZoomDialog by remember { mutableStateOf(false) }
            val drawableId = when (block.source) {
                "drawable:img_cover_computer" -> R.drawable.img_cover_computer_1796293467761
                "drawable:img_cover_electrical" -> R.drawable.img_cover_electrical_1796293471105
                "drawable:img_cover_civil" -> R.drawable.img_cover_civil_1796293471953
                "drawable:img_hero_bookstore" -> R.drawable.img_hero_bookstore_1796293469718
                else -> null
            }
            val isUriSource = block.source.startsWith("http://") ||
                block.source.startsWith("https://") ||
                block.source.startsWith("content://") ||
                block.source.startsWith("file://")
            val isSvg = block.source.substringBefore("?").endsWith(".svg", ignoreCase = true)

            val imageRequest = remember(block.source, context) {
                if (isUriSource) {
                    ImageRequest.Builder(context)
                        .data(block.source)
                        .apply {
                            if (isSvg) {
                                decoderFactory(SvgDecoder.Factory())
                                size(Size.ORIGINAL)
                            }
                        }
                        .crossfade(true)
                        .build()
                } else {
                    null
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (drawableId != null || imageRequest != null) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSvg) Color.White else Color.Transparent,
                        border = if (isSvg) BorderStroke(1.dp, accentBlue.copy(alpha = 0.28f)) else null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showZoomDialog = true }
                    ) {
                        Box(
                            modifier = if (isSvg) {
                                Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 190.dp, max = 300.dp)
                                    .padding(8.dp)
                            } else {
                                Modifier
                                    .fillMaxWidth()
                                    .height(194.dp)
                                    .clip(RoundedCornerShape(14.dp))
                            }
                        ) {
                            if (drawableId != null) {
                                Image(
                                    painter = painterResource(id = drawableId),
                                    contentDescription = block.alt.ifBlank { "Book figure" },
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            } else if (imageRequest != null) {
                                AsyncImage(
                                    model = imageRequest,
                                    contentDescription = block.alt.ifBlank { "Book figure" },
                                    contentScale = if (isSvg) ContentScale.Fit else ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Surface(
                                color = Color.Black.copy(alpha = 0.56f),
                                shape = RoundedCornerShape(999.dp),
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.ZoomIn,
                                        contentDescription = "Zoom figure",
                                        tint = Color.White,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = if (isSvg) "SVG • Tap to zoom" else "Tap to zoom",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
                if (block.alt.isNotBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = block.alt,
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                        textAlign = TextAlign.Center,
                        color = textColor.copy(alpha = 0.78f)
                    )
                }
            }

            if (showZoomDialog && (drawableId != null || imageRequest != null)) {
                ZoomableLightboxDialog(
                    title = block.alt.ifBlank { "Figure Preview" },
                    onDismiss = { showZoomDialog = false }
                ) {
                    if (drawableId != null) {
                        Image(
                            painter = painterResource(id = drawableId),
                            contentDescription = block.alt.ifBlank { "Book figure" },
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                        )
                    } else if (imageRequest != null) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (isSvg) Color.White else Color.Transparent,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            AsyncImage(
                                model = imageRequest,
                                contentDescription = block.alt.ifBlank { "Book figure" },
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(if (isSvg) 8.dp else 0.dp)
                                    .clip(RoundedCornerShape(12.dp))
                            )
                        }
                    }
                }
            }
        }

        MarkdownBlock.Divider -> {
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 16.dp),
                color = accentBlue.copy(alpha = 0.25f)
            )
        }
    }
}

@Composable
private fun ZoomableLightboxDialog(
    title: String,
    onDismiss: () -> Unit,
    content: @Composable () -> Unit
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    val transformState = rememberTransformableState { zoomChange, panChange, _ ->
        val nextScale = (scale * zoomChange).coerceIn(1f, 3.5f)
        scale = nextScale
        offset = if (nextScale > 1f) offset + panChange else Offset.Zero
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF060C16).copy(alpha = 0.94f))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                    Text(
                        text = "Pinch to zoom • Drag to pan",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.14f))
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Close zoom view",
                        tint = Color.White
                    )
                }
            }

            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth()
                    .transformable(state = transformState)
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        translationX = offset.x,
                        translationY = offset.y
                    ),
                contentAlignment = Alignment.Center
            ) {
                content()
            }
        }
    }
}

@Composable
fun LockedContentPaywallCard(
    priceBdt: Int,
    onUnlockAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, Color(0xFF3B82F6).copy(alpha = 0.6f))
    ) {
        BlueprintHeroBox(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White.copy(alpha = 0.16f),
                    border = BorderStroke(0.75.dp, Color.White.copy(alpha = 0.25f)),
                    modifier = Modifier.size(54.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.Lock,
                            contentDescription = "Locked Content",
                            tint = Color.White,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "Preview Limit Reached",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Purchase this book using bKash, Nagad, or Rocket to unlock all chapters, blueprint diagrams, solved formulas, and offline bookmarks.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFDCEBFF),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = onUnlockAction,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = PolyBluePrimary
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("reader_unlock_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Payment,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Buy & Unlock Now — ৳$priceBdt",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

private fun parseInlineMarkdown(
    input: String,
    accentColor: Color,
    codeBg: Color
): AnnotatedString = buildAnnotatedString {
    val cleanInput = input.replace("\\|", "|")
    var i = 0
    while (i < cleanInput.length) {
        when {
            cleanInput.startsWith("[", i) -> {
                val closeBracket = cleanInput.indexOf("](", i + 1)
                val closeParen = if (closeBracket != -1) cleanInput.indexOf(")", closeBracket + 2) else -1
                if (closeBracket != -1 && closeParen != -1) {
                    val label = cleanInput.substring(i + 1, closeBracket)
                    withStyle(
                        SpanStyle(
                            color = accentColor,
                            fontWeight = FontWeight.Medium,
                            textDecoration = TextDecoration.Underline
                        )
                    ) {
                        append(label)
                    }
                    i = closeParen + 1
                } else {
                    append(cleanInput[i])
                    i++
                }
            }
            cleanInput.startsWith("**", i) -> {
                val end = cleanInput.indexOf("**", i + 2)
                if (end != -1) {
                    val inner = cleanInput.substring(i + 2, end)
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                        appendInlineMathAware(inner, accentColor)
                    }
                    i = end + 2
                } else {
                    append(cleanInput[i])
                    i++
                }
            }
            cleanInput.startsWith("*", i) -> {
                val end = cleanInput.indexOf("*", i + 1)
                if (end != -1) {
                    val inner = cleanInput.substring(i + 1, end)
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                        appendInlineMathAware(inner, accentColor)
                    }
                    i = end + 1
                } else {
                    append(cleanInput[i])
                    i++
                }
            }
            cleanInput.startsWith("`", i) -> {
                val end = cleanInput.indexOf("`", i + 1)
                if (end != -1) {
                    withStyle(
                        SpanStyle(
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Medium,
                            color = accentColor,
                            background = codeBg
                        )
                    ) {
                        append(" ${cleanInput.substring(i + 1, end)} ")
                    }
                    i = end + 1
                } else {
                    append(cleanInput[i])
                    i++
                }
            }
            cleanInput.startsWith("$", i) -> {
                val end = cleanInput.indexOf("$", i + 1)
                if (end != -1 && end > i + 1) {
                    val mathText = MarkdownParser.formatLatexToReadable(cleanInput.substring(i + 1, end))
                    withStyle(
                        SpanStyle(
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.SemiBold,
                            color = accentColor
                        )
                    ) {
                        append(mathText)
                    }
                    i = end + 1
                } else {
                    append(cleanInput[i])
                    i++
                }
            }
            else -> {
                append(cleanInput[i])
                i++
            }
        }
    }
}

private fun AnnotatedString.Builder.appendInlineMathAware(
    segment: String,
    accentColor: Color
) {
    var idx = 0
    while (idx < segment.length) {
        if (segment[idx] == '$') {
            val end = segment.indexOf('$', idx + 1)
            if (end != -1 && end > idx + 1) {
                val mathText = MarkdownParser.formatLatexToReadable(segment.substring(idx + 1, end))
                withStyle(
                    SpanStyle(
                        fontFamily = MonoFontFamily,
                        color = accentColor
                    )
                ) {
                    append(mathText)
                }
                idx = end + 1
                continue
            }
        }
        append(segment[idx])
        idx++
    }
}
