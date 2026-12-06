package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.entity.AcademicTaxonomyEntity
import com.example.data.local.entity.BookEntity
import com.example.data.local.entity.OrderEntity
import com.example.data.local.entity.UserEntity
import com.example.domain.model.AdminAnalyticsSummary
import com.example.domain.model.OrderStatus
import com.example.domain.model.PaymentGateway
import com.example.ui.components.BookCoverArtwork
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.GatewayPill
import com.example.ui.components.OrderStatusBadge
import com.example.ui.components.ThemeQuickToggleButton
import com.example.ui.components.formatTimestamp
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.VerifiedGreen
import com.example.ui.theme.polyColors
import com.example.ui.viewmodel.PolyBookUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(
    uiState: PolyBookUiState,
    isDarkTheme: Boolean = false,
    onToggleTheme: () -> Unit = {},
    onSaveBook: (BookEntity) -> Unit,
    onUpdateBookPrice: (bookId: String, newPrice: Int) -> Unit,
    onDeleteBook: (String) -> Unit,
    onPreviewBookReader: (String) -> Unit,
    onAddTaxonomy: (department: String, technology: String, semester: String, subjectCode: String, subjectName: String) -> Unit,
    onDeleteTaxonomy: (Long) -> Unit,
    onApproveOrder: (String) -> Unit,
    onRejectOrder: (orderId: String, reason: String) -> Unit,
    onSwitchToStudentDemo: () -> Unit,
    onSignOut: () -> Unit
) {
    val poly = MaterialTheme.polyColors
    var selectedTab by remember { mutableIntStateOf(0) }
    var editingBook by remember { mutableStateOf<BookEntity?>(null) }
    var showBookDialog by remember { mutableStateOf(false) }
    var showTaxonomyDialog by remember { mutableStateOf(false) }

    val navItemColors = NavigationBarItemDefaults.colors(
        selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
        selectedTextColor = MaterialTheme.colorScheme.primary,
        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = "PolyBook Admin Console",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                            Text(
                                text = uiState.currentUser?.fullName ?: "Administrator",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFDCEBFF)
                            )
                        }
                    },
                    actions = {
                        ThemeQuickToggleButton(
                            isDarkTheme = isDarkTheme,
                            onToggle = onToggleTheme,
                            onHeroSurface = true,
                            modifier = Modifier.padding(end = 4.dp)
                        )
                        IconButton(
                            onClick = onSwitchToStudentDemo,
                            modifier = Modifier.testTag("admin_switch_student_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.School,
                                contentDescription = "Preview Student Store",
                                tint = Color.White
                            )
                        }
                        IconButton(
                            onClick = onSignOut,
                            modifier = Modifier.testTag("admin_sign_out_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Logout,
                                contentDescription = "Sign Out",
                                tint = Color.White
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = poly.heroGradientStart)
                )
            }
        },
        floatingActionButton = {
            when (selectedTab) {
                1 -> FloatingActionButton(
                    onClick = {
                        editingBook = null
                        showBookDialog = true
                    },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.testTag("admin_add_book_fab")
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Publish New Markdown Book")
                }
                2 -> FloatingActionButton(
                    onClick = { showTaxonomyDialog = true },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.testTag("admin_add_taxonomy_fab")
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Add Department Subject")
                }
            }
        },
        bottomBar = {
            Column {
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 0.dp
                ) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = { Icon(Icons.Filled.Analytics, contentDescription = null) },
                        label = { Text("Analytics") },
                        colors = navItemColors,
                        modifier = Modifier.testTag("admin_nav_analytics")
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = { Icon(Icons.Filled.Book, contentDescription = null) },
                        label = { Text("Books") },
                        colors = navItemColors,
                        modifier = Modifier.testTag("admin_nav_books")
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = { Icon(Icons.Filled.School, contentDescription = null) },
                        label = { Text("Academic") },
                        colors = navItemColors,
                        modifier = Modifier.testTag("admin_nav_academic")
                    )
                    NavigationBarItem(
                        selected = selectedTab == 3,
                        onClick = { selectedTab = 3 },
                        icon = { Icon(Icons.Filled.ReceiptLong, contentDescription = null) },
                        label = { Text("Orders") },
                        colors = navItemColors,
                        modifier = Modifier.testTag("admin_nav_orders")
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                0 -> AdminAnalyticsTab(analytics = uiState.analytics)
                1 -> AdminBooksTab(
                    books = uiState.books,
                    onEditBook = {
                        editingBook = it
                        showBookDialog = true
                    },
                    onQuickPriceUpdate = onUpdateBookPrice,
                    onDeleteBook = onDeleteBook,
                    onPreviewReader = onPreviewBookReader
                )
                2 -> AdminTaxonomyTab(
                    taxonomy = uiState.taxonomy,
                    onDeleteTaxonomy = onDeleteTaxonomy
                )
                3 -> AdminOrdersStudentsTab(
                    orders = uiState.allOrders,
                    students = uiState.allStudents,
                    ownedCounts = uiState.purchasedCountsByStudent,
                    onApproveOrder = onApproveOrder,
                    onRejectOrder = onRejectOrder
                )
            }
        }
    }

    if (showBookDialog) {
        AdminBookEditorDialog(
            initialBook = editingBook,
            taxonomy = uiState.taxonomy,
            onDismiss = { showBookDialog = false },
            onSave = { book ->
                onSaveBook(book)
                showBookDialog = false
            }
        )
    }

    if (showTaxonomyDialog) {
        AdminTaxonomyEditorDialog(
            onDismiss = { showTaxonomyDialog = false },
            onSave = { dept, tech, sem, code, subj ->
                onAddTaxonomy(dept, tech, sem, code, subj)
                showTaxonomyDialog = false
            }
        )
    }
}

@Composable
private fun AdminAnalyticsTab(analytics: AdminAnalyticsSummary) {
    val poly = MaterialTheme.polyColors
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = "Sales & Platform Analytics",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Real-time overview across bKash, Nagad, Rocket, and Send Money transactions",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                KpiCard(
                    title = "Verified Revenue",
                    value = "৳${analytics.totalRevenueBdt}",
                    accent = MaterialTheme.colorScheme.primary,
                    badgeBg = MaterialTheme.colorScheme.primaryContainer,
                    icon = Icons.Filled.TrendingUp,
                    modifier = Modifier.weight(1f)
                )
                KpiCard(
                    title = "Pending Verify",
                    value = "${analytics.pendingOrdersCount}",
                    accent = poly.warning,
                    badgeBg = poly.warningContainer,
                    icon = Icons.Filled.Schedule,
                    modifier = Modifier.weight(1f)
                )
            }
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                KpiCard(
                    title = "Verified Orders",
                    value = "${analytics.verifiedOrdersCount}",
                    accent = poly.success,
                    badgeBg = poly.successContainer,
                    icon = Icons.Filled.CheckCircle,
                    modifier = Modifier.weight(1f)
                )
                KpiCard(
                    title = "Students / Books",
                    value = "${analytics.totalStudentsCount} / ${analytics.totalBooksCount}",
                    accent = MaterialTheme.colorScheme.secondary,
                    badgeBg = MaterialTheme.colorScheme.secondaryContainer,
                    icon = Icons.Filled.People,
                    modifier = Modifier.weight(1f)
                )
            }
        }
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, poly.cardBorderHighlight)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Revenue by Payment Gateway",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    if (analytics.gatewayStats.isEmpty()) {
                        Text(
                            text = "No verified gateway transactions yet.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        val maxVal = analytics.gatewayStats.maxOf { it.totalBdt }.coerceAtLeast(1)
                        analytics.gatewayStats.forEach { stat ->
                            val gw = PaymentGateway.entries.firstOrNull { it.name == stat.gateway }
                            val barColor = poly.gatewayAccent(gw)
                            val targetFraction = (stat.totalBdt.toFloat() / maxVal.toFloat()).coerceIn(0.06f, 1f)
                            val animatedFraction by animateFloatAsState(
                                targetValue = targetFraction,
                                animationSpec = tween(durationMillis = 480),
                                label = "gateway_bar_${stat.gateway}"
                            )
                            Column(modifier = Modifier.padding(vertical = 6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${gw?.displayName ?: stat.gateway} (${stat.orderCount} orders)",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "৳${stat.totalBdt}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = barColor,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Canvas(modifier = Modifier.fillMaxWidth().height(12.dp)) {
                                    drawRoundRect(
                                        color = barColor.copy(alpha = if (poly.isDark) 0.22f else 0.14f),
                                        size = size,
                                        cornerRadius = CornerRadius(12f, 12f)
                                    )
                                    drawRoundRect(
                                        color = barColor,
                                        topLeft = Offset.Zero,
                                        size = Size(size.width * animatedFraction, size.height),
                                        cornerRadius = CornerRadius(12f, 12f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, poly.cardBorderHighlight)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Catalog & Sales by Technology",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    analytics.technologyStats.forEach { stat ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stat.technology,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${stat.bookCount} published title${if (stat.bookCount == 1) "" else "s"}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = "৳${stat.revenueBdt}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                    }
                }
            }
        }
    }
}

@Composable
private fun KpiCard(
    title: String,
    value: String,
    accent: Color,
    badgeBg: Color,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    val poly = MaterialTheme.polyColors
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, poly.cardBorderHighlight),
        shadowElevation = if (poly.isDark) 0.dp else 1.dp
    ) {
        Column(modifier = Modifier.padding(15.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    shape = CircleShape,
                    color = badgeBg,
                    modifier = Modifier.size(30.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = accent,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = accent,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun AdminBooksTab(
    books: List<BookEntity>,
    onEditBook: (BookEntity) -> Unit,
    onQuickPriceUpdate: (String, Int) -> Unit,
    onDeleteBook: (String) -> Unit,
    onPreviewReader: (String) -> Unit
) {
    val poly = MaterialTheme.polyColors
    var priceEditBook by remember { mutableStateOf<BookEntity?>(null) }
    var newPriceInput by remember { mutableStateOf("") }

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 84.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = "Markdown Book Catalog (${books.size})",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Tap + to upload a new .md book, pick a cover image, or edit pricing.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        items(books, key = { it.id }) { book ->
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, poly.cardBorderHighlight)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        BookCoverArtwork(
                            book = book,
                            showCodeOverlay = false,
                            modifier = Modifier
                                .width(54.dp)
                                .height(74.dp)
                                .clickable { onPreviewReader(book.id) }
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${book.subjectCode} • ${book.semester} • ${book.technology}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = book.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "৳${book.priceBdt} BDT • ${book.author}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        TextButton(onClick = { onPreviewReader(book.id) }) { Text("Preview MD") }
                        TextButton(onClick = { priceEditBook = book; newPriceInput = book.priceBdt.toString() }) {
                            Icon(Icons.Filled.AttachMoney, contentDescription = null, modifier = Modifier.size(16.dp))
                            Text("Price")
                        }
                        TextButton(onClick = { onEditBook(book) }) {
                            Icon(Icons.Filled.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Edit")
                        }
                        IconButton(onClick = { onDeleteBook(book.id) }) {
                            Icon(Icons.Filled.DeleteOutline, contentDescription = "Delete book", tint = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }
    }

    priceEditBook?.let { book ->
        AlertDialog(
            onDismissRequest = { priceEditBook = null },
            title = { Text("Update Book Price") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(book.title, style = MaterialTheme.typography.bodyMedium)
                    OutlinedTextField(
                        value = newPriceInput,
                        onValueChange = { newPriceInput = it.filter { ch -> ch.isDigit() } },
                        label = { Text("New Price (BDT ৳)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    newPriceInput.toIntOrNull()?.let { onQuickPriceUpdate(book.id, it) }
                    priceEditBook = null
                }) { Text("Update", fontWeight = FontWeight.Bold) }
            },
            dismissButton = { TextButton(onClick = { priceEditBook = null }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun AdminTaxonomyTab(
    taxonomy: List<AcademicTaxonomyEntity>,
    onDeleteTaxonomy: (Long) -> Unit
) {
    val poly = MaterialTheme.polyColors
    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 84.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = "Academic Structure",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Department → Technology → Semester → Subject hierarchy (${taxonomy.size} entries)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        items(taxonomy, key = { it.id }) { entry ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, poly.cardBorderHighlight)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${entry.subjectCode} • ${entry.subjectName}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${entry.department} › ${entry.technology} › ${entry.semester}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { onDeleteTaxonomy(entry.id) }) {
                        Icon(Icons.Filled.DeleteOutline, contentDescription = "Delete subject", tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminOrdersStudentsTab(
    orders: List<OrderEntity>,
    students: List<UserEntity>,
    ownedCounts: Map<String, Int>,
    onApproveOrder: (String) -> Unit,
    onRejectOrder: (String, String) -> Unit
) {
    val poly = MaterialTheme.polyColors
    var subTab by remember { mutableIntStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {
        SingleChoiceSegmentedButtonRow(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            SegmentedButton(
                selected = subTab == 0,
                onClick = { subTab = 0 },
                shape = SegmentedButtonDefaults.itemShape(0, 2),
                colors = SegmentedButtonDefaults.colors(
                    activeContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    activeContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            ) {
                Text("Orders (${orders.size})")
            }
            SegmentedButton(
                selected = subTab == 1,
                onClick = { subTab = 1 },
                shape = SegmentedButtonDefaults.itemShape(1, 2),
                colors = SegmentedButtonDefaults.colors(
                    activeContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    activeContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            ) {
                Text("Students (${students.size})")
            }
        }

        if (subTab == 0) {
            if (orders.isEmpty()) {
                Box(modifier = Modifier.padding(16.dp)) {
                    EmptyStateCard("No orders yet", "Student checkout and Send Money transactions will appear here.")
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(orders, key = { it.id }) { order ->
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, poly.cardBorderHighlight)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = order.id,
                                        style = MaterialTheme.typography.titleSmall.copy(fontFamily = MonoFontFamily),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    OrderStatusBadge(order.status)
                                }
                                Text(
                                    text = "${order.studentName} (${order.studentEmail})",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = order.bookTitlesSummary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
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
                                    text = "Mode: ${order.paymentMode} • Phone: ${order.senderPhone} • TrxID: ${order.transactionId}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = formatTimestamp(order.createdAt),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                if (order.status == OrderStatus.PENDING_VERIFICATION.name) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Button(
                                            onClick = { onApproveOrder(order.id) },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = VerifiedGreen,
                                                contentColor = Color.White
                                            ),
                                            shape = RoundedCornerShape(12.dp),
                                            modifier = Modifier.weight(1f).testTag("approve_order_${order.id}")
                                        ) {
                                            Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text("Verify & Unlock")
                                        }
                                        OutlinedButton(
                                            onClick = { onRejectOrder(order.id, "TrxID not found in statement") },
                                            shape = RoundedCornerShape(12.dp),
                                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.5f)),
                                            colors = ButtonDefaults.outlinedButtonColors(
                                                contentColor = MaterialTheme.colorScheme.error
                                            ),
                                            modifier = Modifier.weight(0.75f)
                                        ) {
                                            Icon(Icons.Filled.Cancel, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Reject")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(students, key = { it.id }) { stu ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, poly.cardBorderHighlight)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(40.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.People,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stu.fullName,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = stu.email,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "${stu.polytechnicName} • ${stu.technology} (${stu.semester})",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "${ownedCounts[stu.id] ?: 0} books",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
