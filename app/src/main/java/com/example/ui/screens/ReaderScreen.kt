package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.FormatListBulleted
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.entity.BookEntity
import com.example.data.local.entity.BookmarkEntity
import com.example.domain.model.ReaderSettings
import com.example.domain.model.ReaderTheme
import com.example.ui.components.LockedContentPaywallCard
import com.example.ui.components.MarkdownBlock
import com.example.ui.components.MarkdownBlockItem
import com.example.ui.components.MarkdownParser
import com.example.ui.theme.ReaderNightBg
import com.example.ui.theme.ReaderNightText
import com.example.ui.theme.ReaderPaperBg
import com.example.ui.theme.ReaderPaperText
import com.example.ui.theme.ReaderSepiaBg
import com.example.ui.theme.ReaderSepiaText
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderScreen(
    book: BookEntity,
    isPurchased: Boolean,
    isAdmin: Boolean,
    isInCart: Boolean,
    initialScrollIndex: Int,
    bookmarks: List<BookmarkEntity>,
    readerSettings: ReaderSettings,
    onBack: () -> Unit,
    onSaveProgress: (scrollIndex: Int, progressPercent: Int) -> Unit,
    onAddBookmark: (sectionTitle: String, scrollIndex: Int, note: String) -> Unit,
    onDeleteBookmark: (Long) -> Unit,
    onUpdateFontSize: (Int) -> Unit,
    onUpdateReaderTheme: (ReaderTheme) -> Unit,
    onUnlockBook: () -> Unit
) {
    val hasFullAccess = isPurchased || isAdmin
    val activeMarkdown = if (hasFullAccess) book.fullMarkdown else book.previewMarkdown
    val blocks = remember(activeMarkdown) { MarkdownParser.parse(activeMarkdown) }
    val headings = remember(blocks) {
        blocks.mapIndexedNotNull { idx, block ->
            if (block is MarkdownBlock.Heading) idx to block.text else null
        }
    }

    val listState = rememberLazyListState(
        initialFirstVisibleItemIndex = initialScrollIndex.coerceIn(0, (blocks.size - 1).coerceAtLeast(0))
    )
    val scope = rememberCoroutineScope()

    var showSettingsSheet by remember { mutableStateOf(false) }
    var showTocBookmarksSheet by remember { mutableStateOf(false) }
    var showBookmarkDialog by remember { mutableStateOf(false) }
    var bookmarkNote by remember { mutableStateOf("") }

    val progressPercent by remember(blocks.size) {
        derivedStateOf {
            if (blocks.isEmpty()) 0
            else {
                val lastVisible = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
                    ?: listState.firstVisibleItemIndex
                (((lastVisible + 1).toFloat() / blocks.size.toFloat()) * 100f).toInt().coerceIn(0, 100)
            }
        }
    }

    val currentSectionTitle by remember(blocks, listState.firstVisibleItemIndex) {
        derivedStateOf {
            val currentIdx = listState.firstVisibleItemIndex
            headings.lastOrNull { it.first <= currentIdx }?.second ?: book.title
        }
    }

    LaunchedEffect(listState.firstVisibleItemIndex, progressPercent) {
        if (hasFullAccess && blocks.isNotEmpty()) {
            onSaveProgress(listState.firstVisibleItemIndex, progressPercent)
        }
    }

    val (bgColor, textColor) = when (readerSettings.readerTheme) {
        ReaderTheme.PAPER -> ReaderPaperBg to ReaderPaperText
        ReaderTheme.SEPIA -> ReaderSepiaBg to ReaderSepiaText
        ReaderTheme.NIGHT -> ReaderNightBg to ReaderNightText
    }

    Scaffold(
        containerColor = bgColor,
        topBar = {
            Column(modifier = Modifier.background(bgColor)) {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = book.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = textColor,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                if (!hasFullAccess) {
                                    Icon(
                                        imageVector = Icons.Filled.Lock,
                                        contentDescription = "Preview Only",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                }
                                Text(
                                    text = if (hasFullAccess) {
                                        "${book.subjectCode} • $progressPercent% read"
                                    } else {
                                        "Preview Mode • Purchase to Unlock Full Book"
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = textColor.copy(alpha = 0.72f)
                                )
                            }
                        }
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("reader_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Close reader",
                                tint = textColor
                            )
                        }
                    },
                    actions = {
                        IconButton(
                            onClick = { showTocBookmarksSheet = true },
                            modifier = Modifier.testTag("reader_toc_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.FormatListBulleted,
                                contentDescription = "Contents and Bookmarks",
                                tint = textColor
                            )
                        }
                        if (hasFullAccess) {
                            IconButton(
                                onClick = {
                                    bookmarkNote = ""
                                    showBookmarkDialog = true
                                },
                                modifier = Modifier.testTag("reader_add_bookmark_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.BookmarkAdd,
                                    contentDescription = "Add Bookmark",
                                    tint = textColor
                                )
                            }
                        }
                        IconButton(
                            onClick = { showSettingsSheet = true },
                            modifier = Modifier.testTag("reader_settings_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.TextFields,
                                contentDescription = "Typography and Reading Theme",
                                tint = textColor
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = bgColor
                    )
                )
                LinearProgressIndicator(
                    progress = { progressPercent / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = textColor.copy(alpha = 0.12f)
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(bgColor)
        ) {
            itemsIndexed(blocks) { _, block ->
                Column(modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth()) {
                    MarkdownBlockItem(
                        block = block,
                        fontSizeSp = readerSettings.fontSizeSp,
                        textColor = textColor,
                        readerTheme = readerSettings.readerTheme
                    )
                }
            }

            if (!hasFullAccess) {
                item {
                    Column(modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth()) {
                        LockedContentPaywallCard(
                            priceBdt = book.priceBdt,
                            isInCart = isInCart,
                            onUnlockAction = onUnlockBook
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(48.dp))
            }
        }
    }

    if (showSettingsSheet) {
        ModalBottomSheet(onDismissRequest = { showSettingsSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "Reading Experience",
                    style = MaterialTheme.typography.titleLarge
                )
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Font Size", style = MaterialTheme.typography.titleSmall)
                        Text("${readerSettings.fontSizeSp} sp", style = MaterialTheme.typography.labelLarge)
                    }
                    Slider(
                        value = readerSettings.fontSizeSp.toFloat(),
                        onValueChange = { onUpdateFontSize(it.toInt()) },
                        valueRange = 13f..24f,
                        steps = 10
                    )
                }
                Column {
                    Text("Page Theme", style = MaterialTheme.typography.titleSmall)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ReaderTheme.entries.forEach { theme ->
                            FilterChip(
                                selected = readerSettings.readerTheme == theme,
                                onClick = { onUpdateReaderTheme(theme) },
                                label = { Text(theme.label) }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }

    if (showTocBookmarksSheet) {
        ModalBottomSheet(onDismissRequest = { showTocBookmarksSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Table of Contents", style = MaterialTheme.typography.titleMedium)
                headings.forEach { (idx, title) ->
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                showTocBookmarksSheet = false
                                scope.launch { listState.animateScrollToItem(idx) }
                            }
                    ) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                Text("Saved Bookmarks (${bookmarks.size})", style = MaterialTheme.typography.titleMedium)
                if (bookmarks.isEmpty()) {
                    Text(
                        text = "No bookmarks yet for this book. Tap the bookmark icon in the top bar while reading.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    bookmarks.forEach { bm ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    showTocBookmarksSheet = false
                                    scope.launch {
                                        listState.animateScrollToItem(
                                            bm.scrollIndex.coerceIn(0, (blocks.size - 1).coerceAtLeast(0))
                                        )
                                    }
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Bookmark,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(bm.sectionTitle, style = MaterialTheme.typography.titleSmall)
                                    if (bm.note.isNotBlank()) {
                                        Text(
                                            text = bm.note,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                IconButton(onClick = { onDeleteBookmark(bm.id) }) {
                                    Icon(
                                        imageVector = Icons.Filled.Delete,
                                        contentDescription = "Delete bookmark"
                                    )
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    if (showBookmarkDialog) {
        AlertDialog(
            onDismissRequest = { showBookmarkDialog = false },
            title = { Text("Save Bookmark") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Section: $currentSectionTitle",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    OutlinedTextField(
                        value = bookmarkNote,
                        onValueChange = { bookmarkNote = it },
                        label = { Text("Optional Study Note") },
                        placeholder = { Text("e.g., Important for Mid-Term") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onAddBookmark(currentSectionTitle, listState.firstVisibleItemIndex, bookmarkNote)
                        showBookmarkDialog = false
                    }
                ) {
                    Text("Save", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showBookmarkDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
