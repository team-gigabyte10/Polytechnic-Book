package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.domain.model.ReaderTheme
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.PolyBlueDark
import com.example.ui.theme.PolyBluePrimary
import com.example.ui.theme.PolyCyanTertiary

@Composable
fun MarkdownBlockItem(
    block: MarkdownBlock,
    fontSizeSp: Int,
    textColor: Color,
    readerTheme: ReaderTheme
) {
    val isNight = readerTheme == ReaderTheme.NIGHT
    val accentBlue = if (isNight) Color(0xFF8AB8FF) else PolyBluePrimary
    val subtleSurface = when (readerTheme) {
        ReaderTheme.PAPER -> Color(0xFFF2F6FC)
        ReaderTheme.SEPIA -> Color(0xFFEFE6D2)
        ReaderTheme.NIGHT -> Color(0xFF162238)
    }

    when (block) {
        is MarkdownBlock.Heading -> {
            val size = when (block.level) {
                1 -> (fontSizeSp + 7).sp
                2 -> (fontSizeSp + 4).sp
                else -> (fontSizeSp + 2).sp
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
                lineHeight = (fontSizeSp * 1.6f).sp,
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
                    lineHeight = (fontSizeSp * 1.55f).sp,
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
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFF0D1B2A),
                border = BorderStroke(1.dp, Color(0xFF1F3A5F)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF152840))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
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
            val gridColor = Color(0xFF3882F6).copy(alpha = 0.14f)
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFF0B2545),
                border = BorderStroke(1.dp, Color(0xFF2B6CB0)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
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
                            .background(Color(0xFF071A33).copy(alpha = 0.85f))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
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
        }

        is MarkdownBlock.MathBlock -> {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = subtleSurface,
                border = BorderStroke(1.dp, PolyCyanTertiary.copy(alpha = 0.35f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Functions,
                            contentDescription = "Mathematical Formula",
                            tint = if (isNight) Color(0xFF67E8F9) else PolyCyanTertiary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "FORMULA",
                            fontFamily = MonoFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isNight) Color(0xFF67E8F9) else PolyCyanTertiary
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
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isNight) Color(0xFF132036) else Color.White,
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
                            Text(
                                text = header,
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
                                Text(
                                    text = cell,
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
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val drawableId = when (block.source) {
                    "drawable:img_cover_computer" -> R.drawable.img_cover_computer_1796293467761
                    "drawable:img_cover_electrical" -> R.drawable.img_cover_electrical_1796293471105
                    "drawable:img_cover_civil" -> R.drawable.img_cover_civil_1796293471953
                    "drawable:img_hero_bookstore" -> R.drawable.img_hero_bookstore_1796293469718
                    else -> null
                }
                if (drawableId != null) {
                    Image(
                        painter = painterResource(id = drawableId),
                        contentDescription = block.alt.ifBlank { "Book figure" },
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(190.dp)
                            .clip(RoundedCornerShape(14.dp))
                    )
                } else if (block.source.startsWith("http://") || block.source.startsWith("https://") || block.source.startsWith("content://")) {
                    AsyncImage(
                        model = block.source,
                        contentDescription = block.alt.ifBlank { "Book figure" },
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(190.dp)
                            .clip(RoundedCornerShape(14.dp))
                    )
                }
                if (block.alt.isNotBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Figure: ${block.alt}",
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                        color = textColor.copy(alpha = 0.72f)
                    )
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
fun LockedContentPaywallCard(
    priceBdt: Int,
    isInCart: Boolean,
    onUnlockAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        shape = RoundedCornerShape(20.dp),
        color = PolyBlueDark,
        border = BorderStroke(1.dp, Color(0xFF3B82F6))
    ) {
        Column(
            modifier = Modifier.padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color.White.copy(alpha = 0.14f),
                modifier = Modifier.size(52.dp)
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
                color = Color.White
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Purchase this book using bKash, Nagad, or Rocket to unlock all chapters, blueprint diagrams, solved formulas, and offline bookmarks.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFDCEBFF)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onUnlockAction,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = PolyBluePrimary
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("reader_unlock_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.ShoppingCart,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isInCart) "Go to Cart & Checkout (৳$priceBdt)" else "Add to Cart & Unlock — ৳$priceBdt",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

private fun parseInlineMarkdown(
    input: String,
    accentColor: Color,
    codeBg: Color
): AnnotatedString = buildAnnotatedString {
    var i = 0
    while (i < input.length) {
        when {
            input.startsWith("**", i) -> {
                val end = input.indexOf("**", i + 2)
                if (end != -1) {
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                        append(input.substring(i + 2, end))
                    }
                    i = end + 2
                } else {
                    append(input[i])
                    i++
                }
            }
            input.startsWith("*", i) -> {
                val end = input.indexOf("*", i + 1)
                if (end != -1) {
                    withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                        append(input.substring(i + 1, end))
                    }
                    i = end + 1
                } else {
                    append(input[i])
                    i++
                }
            }
            input.startsWith("`", i) -> {
                val end = input.indexOf("`", i + 1)
                if (end != -1) {
                    withStyle(
                        SpanStyle(
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Medium,
                            color = accentColor,
                            background = codeBg
                        )
                    ) {
                        append(" ${input.substring(i + 1, end)} ")
                    }
                    i = end + 1
                } else {
                    append(input[i])
                    i++
                }
            }
            input.startsWith("$", i) -> {
                val end = input.indexOf("$", i + 1)
                if (end != -1 && end > i + 1) {
                    val mathText = MarkdownParser.formatLatexToReadable(input.substring(i + 1, end))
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
                    append(input[i])
                    i++
                }
            }
            else -> {
                append(input[i])
                i++
            }
        }
    }
}
