package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.entity.BookEntity
import com.example.data.local.entity.BookmarkEntity
import com.example.data.local.entity.OrderEntity
import com.example.data.local.entity.ReadingProgressEntity
import com.example.ui.components.BookCoverArtwork
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.GatewayPill
import com.example.ui.components.OrderStatusBadge
import com.example.ui.components.formatTimestamp
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.PolyBlueDark
import com.example.ui.theme.PolyBluePrimary
import com.example.ui.viewmodel.PolyBookUiState

@Composable
fun StudentDashboardScreen(
    uiState: PolyBookUiState,
    onOpenReader: (bookId: String, scrollIndex: Int) -> Unit,
    onDeleteBookmark: (Long) -> Unit,
    onExploreStore: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("My Books", "By Semester", "History & Bookmarks", "Transactions")
    val user = uiState.currentUser
    val ownedBooks = uiState.purchasedBooks
    val booksBySemester = remember(ownedBooks) {
        ownedBooks.groupBy { it.semester }.toSortedMap()
    }
    val readingHistoryBooks = remember(ownedBooks, uiState.readingProgressMap) {
        uiState.readingProgressMap.values
            .sortedByDescending { it.lastReadAt }
            .mapNotNull { prog ->
                val book = ownedBooks.firstOrNull { it.id == prog.bookId }
                if (book != null) book to prog else null
            }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(PolyBlueDark, PolyBluePrimary)))
                .padding(horizontal = 18.dp, vertical = 18.dp)
        ) {
            Column {
                Text(
                    text = "Student Library",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "${user?.polytechnicName ?: "Polytechnic"} • ${user?.technology ?: ""} • ${user?.semester ?: ""}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFDCEBFF),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    DashboardStatPill("Owned", "${ownedBooks.size}", Modifier.weight(1f))
                    DashboardStatPill("Bookmarks", "${uiState.bookmarks.size}", Modifier.weight(1f))
                    DashboardStatPill("Orders", "${uiState.userOrders.size}", Modifier.weight(1f))
                }
            }
        }

        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            edgePadding = 12.dp,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(label) },
                    modifier = Modifier.testTag("library_tab_$idx")
                )
            }
        }

        when (selectedTab) {
            0 -> PurchasedBooksTab(ownedBooks, uiState.readingProgressMap, onOpenReader, onExploreStore)
            1 -> SemesterCollectionTab(booksBySemester, uiState.readingProgressMap, onOpenReader, onExploreStore)
            2 -> HistoryAndBookmarksTab(readingHistoryBooks, uiState.bookmarks, onOpenReader, onDeleteBookmark)
            3 -> StudentTransactionsTab(uiState.userOrders)
        }
    }
}

@Composable
private fun DashboardStatPill(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = Color.White.copy(alpha = 0.14f)
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFDCEBFF)
            )
        }
    }
}

@Composable
private fun PurchasedBooksTab(
    ownedBooks: List<BookEntity>,
    progressMap: Map<String, ReadingProgressEntity>,
    onOpenReader: (String, Int) -> Unit,
    onExploreStore: () -> Unit
) {
    if (ownedBooks.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            EmptyStateCard(
                title = "No purchased books yet",
                subtitle = "Books unlocked after bKash, Nagad, or Rocket checkout appear here for full Markdown reading."
            )
            Button(
                onClick = onExploreStore,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text("Explore Bookstore")
            }
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(ownedBooks, key = { it.id }) { book ->
                val prog = progressMap[book.id]
                OwnedBookLibraryCard(
                    book = book,
                    progressPercent = prog?.progressPercent ?: 0,
                    onClick = { onOpenReader(book.id, prog?.scrollIndex ?: 0) }
                )
            }
        }
    }
}

@Composable
private fun SemesterCollectionTab(
    booksBySemester: Map<String, List<BookEntity>>,
    progressMap: Map<String, ReadingProgressEntity>,
    onOpenReader: (String, Int) -> Unit,
    onExploreStore: () -> Unit
) {
    if (booksBySemester.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            EmptyStateCard(
                title = "Semester shelf is empty",
                subtitle = "Your purchased textbooks will automatically organize by semester here."
            )
            Button(
                onClick = onExploreStore,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text("Browse Books by Semester")
            }
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            booksBySemester.forEach { (semester, books) ->
                item(key = "header_$semester") {
                    Text(
                        text = "$semester (${books.size} book${if (books.size == 1) "" else "s"})",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }
                items(books, key = { "sem_${it.id}" }) { book ->
                    val prog = progressMap[book.id]
                    OwnedBookLibraryCard(
                        book = book,
                        progressPercent = prog?.progressPercent ?: 0,
                        onClick = { onOpenReader(book.id, prog?.scrollIndex ?: 0) }
                    )
                }
            }
        }
    }
}

@Composable
private fun OwnedBookLibraryCard(
    book: BookEntity,
    progressPercent: Int,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("owned_book_${book.id}")
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BookCoverArtwork(
                book = book,
                showCodeOverlay = false,
                modifier = Modifier
                    .width(64.dp)
                    .height(86.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${book.subjectCode} • ${book.technology}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = book.title,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (progressPercent > 0) "$progressPercent% completed" else "Start reading",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.MenuBook,
                        contentDescription = "Open Reader",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(modifier = Modifier.height(5.dp))
                LinearProgressIndicator(
                    progress = { progressPercent / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        }
    }
}

@Composable
private fun HistoryAndBookmarksTab(
    history: List<Pair<BookEntity, ReadingProgressEntity>>,
    bookmarks: List<BookmarkEntity>,
    onOpenReader: (String, Int) -> Unit,
    onDeleteBookmark: (Long) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.History, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Reading History", style = MaterialTheme.typography.titleMedium)
            }
        }
        if (history.isEmpty()) {
            item {
                Text(
                    text = "Open any owned book to track your reading progress automatically.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            items(history, key = { "hist_${it.first.id}" }) { (book, prog) ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenReader(book.id, prog.scrollIndex) }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(book.title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(
                                text = "Last read ${formatTimestamp(prog.lastReadAt)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "${prog.progressPercent}%",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Bookmark, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Saved Bookmarks (${bookmarks.size})", style = MaterialTheme.typography.titleMedium)
            }
        }
        if (bookmarks.isEmpty()) {
            item {
                EmptyStateCard(
                    title = "No bookmarks saved",
                    subtitle = "Tap the Bookmark icon inside the Markdown Reader to save important formulas, tables, or exam chapters."
                )
            }
        } else {
            items(bookmarks, key = { it.id }) { bm ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenReader(bm.bookId, bm.scrollIndex) }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = bm.bookTitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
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
                            Icon(Icons.Filled.Delete, contentDescription = "Remove bookmark")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StudentTransactionsTab(orders: List<OrderEntity>) {
    if (orders.isEmpty()) {
        Column(modifier = Modifier.padding(16.dp)) {
            EmptyStateCard(
                title = "No transactions yet",
                subtitle = "Your bKash, Nagad, Rocket, and Send Money payment receipts will appear here."
            )
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(orders, key = { it.id }) { order ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.ReceiptLong,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = order.id,
                                    style = MaterialTheme.typography.titleSmall.copy(fontFamily = MonoFontFamily)
                                )
                            }
                            OrderStatusBadge(order.status)
                        }
                        Text(
                            text = order.bookTitlesSummary,
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            GatewayPill(order.gateway)
                            Text(
                                text = "৳${order.totalAmountBdt} BDT",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "TrxID: ${order.transactionId} • ${formatTimestamp(order.createdAt)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (order.rejectionNote.isNotBlank()) {
                            Text(
                                text = "Note: ${order.rejectionNote}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }
}
