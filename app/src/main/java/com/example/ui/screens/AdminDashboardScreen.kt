package com.example.ui.screens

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
import androidx.compose.material.icons.filled.School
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
import com.example.ui.components.formatTimestamp
import com.example.ui.theme.BkashPink
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.NagadRed
import com.example.ui.theme.PendingAmber
import com.example.ui.theme.PolyBlueDark
import com.example.ui.theme.PolyBluePrimary
import com.example.ui.theme.RocketPurple
import com.example.ui.theme.VerifiedGreen
import com.example.ui.viewmodel.PolyBookUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(
    uiState: PolyBookUiState,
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
    var selectedTab by remember { mutableIntStateOf(0) }
    var editingBook by remember { mutableStateOf<BookEntity?>(null) }
    var showBookDialog by remember { mutableStateOf(false) }
    var showTaxonomyDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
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
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PolyBlueDark)
            )
        },
        floatingActionButton = {
            when (selectedTab) {
                1 -> FloatingActionButton(
                    onClick = {
                        editingBook = null
                        showBookDialog = true
                    },
                    containerColor = PolyBluePrimary,
                    contentColor = Color.White,
                    modifier = Modifier.testTag("admin_add_book_fab")
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Publish New Markdown Book")
                }
                2 -> FloatingActionButton(
                    onClick = { showTaxonomyDialog = true },
                    containerColor = PolyBluePrimary,
                    contentColor = Color.White,
                    modifier = Modifier.testTag("admin_add_taxonomy_fab")
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Add Department Subject")
                }
            }
        },
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Filled.Analytics, contentDescription = null) },
                    label = { Text("Analytics") },
                    modifier = Modifier.testTag("admin_nav_analytics")
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Filled.Book, contentDescription = null) },
                    label = { Text("Books") },
                    modifier = Modifier.testTag("admin_nav_books")
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Filled.School, contentDescription = null) },
                    label = { Text("Academic") },
                    modifier = Modifier.testTag("admin_nav_academic")
                )
                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    icon = { Icon(Icons.Filled.ReceiptLong, contentDescription = null) },
                    label = { Text("Orders") },
                    modifier = Modifier.testTag("admin_nav_orders")
                )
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
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text("Sales & Platform Analytics", style = MaterialTheme.typography.headlineSmall)
            Text(
                text = "Real-time overview across bKash, Nagad, Rocket, and Send Money transactions",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                KpiCard("Verified Revenue", "৳${analytics.totalRevenueBdt}", PolyBluePrimary, Modifier.weight(1f))
                KpiCard("Pending Verify", "${analytics.pendingOrdersCount}", PendingAmber, Modifier.weight(1f))
            }
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                KpiCard("Verified Orders", "${analytics.verifiedOrdersCount}", VerifiedGreen, Modifier.weight(1f))
                KpiCard("Students / Books", "${analytics.totalStudentsCount} / ${analytics.totalBooksCount}", MaterialTheme.colorScheme.secondary, Modifier.weight(1f))
            }
        }
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Revenue by Payment Gateway", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(12.dp))
                    if (analytics.gatewayStats.isEmpty()) {
                        Text("No verified gateway transactions yet.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    } else {
                        val maxVal = analytics.gatewayStats.maxOf { it.totalBdt }.coerceAtLeast(1)
                        analytics.gatewayStats.forEach { stat ->
                            val barColor = when (stat.gateway) {
                                PaymentGateway.BKASH.name -> BkashPink
                                PaymentGateway.NAGAD.name -> NagadRed
                                PaymentGateway.ROCKET.name -> RocketPurple
                                else -> PolyBluePrimary
                            }
                            Column(modifier = Modifier.padding(vertical = 6.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("${stat.gateway} (${stat.orderCount} orders)", style = MaterialTheme.typography.labelLarge)
                                    Text("৳${stat.totalBdt}", style = MaterialTheme.typography.labelLarge, color = barColor, fontWeight = FontWeight.Bold)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Canvas(modifier = Modifier.fillMaxWidth().height(12.dp)) {
                                    drawRoundRect(
                                        color = barColor.copy(alpha = 0.14f),
                                        size = size,
                                        cornerRadius = CornerRadius(12f, 12f)
                                    )
                                    val fraction = (stat.totalBdt.toFloat() / maxVal.toFloat()).coerceIn(0.05f, 1f)
                                    drawRoundRect(
                                        color = barColor,
                                        topLeft = Offset.Zero,
                                        size = Size(size.width * fraction, size.height),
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
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Catalog & Sales by Technology", style = MaterialTheme.typography.titleMedium)
                    analytics.technologyStats.forEach { stat ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(stat.technology, style = MaterialTheme.typography.titleSmall)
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
private fun KpiCard(title: String, value: String, accent: Color, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(6.dp))
            Text(value, style = MaterialTheme.typography.headlineSmall, color = accent, fontWeight = FontWeight.Bold)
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
    var priceEditBook by remember { mutableStateOf<BookEntity?>(null) }
    var newPriceInput by remember { mutableStateOf("") }

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 84.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text("Markdown Book Catalog (${books.size})", style = MaterialTheme.typography.headlineSmall)
            Text(
                text = "Tap + to upload a new .md book, pick a cover image, or edit pricing.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        items(books, key = { it.id }) { book ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        BookCoverArtwork(
                            book = book,
                            showCodeOverlay = false,
                            modifier = Modifier
                                .width(54.dp)
                                .height(72.dp)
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
                            Text(book.title, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            Text("৳${book.priceBdt} BDT • ${book.author}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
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
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    newPriceInput.toIntOrNull()?.let { onQuickPriceUpdate(book.id, it) }
                    priceEditBook = null
                }) { Text("Update") }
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
    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 84.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text("Academic Structure", style = MaterialTheme.typography.headlineSmall)
            Text(
                text = "Department → Technology → Semester → Subject hierarchy (${taxonomy.size} entries)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        items(taxonomy, key = { it.id }) { entry ->
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${entry.subjectCode} • ${entry.subjectName}", style = MaterialTheme.typography.titleSmall)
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
    var subTab by remember { mutableIntStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {
        SingleChoiceSegmentedButtonRow(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            SegmentedButton(selected = subTab == 0, onClick = { subTab = 0 }, shape = SegmentedButtonDefaults.itemShape(0, 2)) {
                Text("Orders (${orders.size})")
            }
            SegmentedButton(selected = subTab == 1, onClick = { subTab = 1 }, shape = SegmentedButtonDefaults.itemShape(1, 2)) {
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
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(order.id, style = MaterialTheme.typography.titleSmall.copy(fontFamily = MonoFontFamily))
                                    OrderStatusBadge(order.status)
                                }
                                Text("${order.studentName} (${order.studentEmail})", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                                Text(order.bookTitlesSummary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    GatewayPill(order.gateway)
                                    Text("৳${order.totalAmountBdt} BDT", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                }
                                Text(
                                    text = "Mode: ${order.paymentMode} • Phone: ${order.senderPhone} • TrxID: ${order.transactionId}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(formatTimestamp(order.createdAt), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                if (order.status == OrderStatus.PENDING_VERIFICATION.name) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Button(
                                            onClick = { onApproveOrder(order.id) },
                                            colors = ButtonDefaults.buttonColors(containerColor = VerifiedGreen),
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier.weight(1f).testTag("approve_order_${order.id}")
                                        ) {
                                            Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text("Verify & Unlock")
                                        }
                                        OutlinedButton(
                                            onClick = { onRejectOrder(order.id, "TrxID not found in statement") },
                                            shape = RoundedCornerShape(10.dp),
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
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.People, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(stu.fullName, style = MaterialTheme.typography.titleSmall)
                                Text(stu.email, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(
                                    text = "${stu.polytechnicName} • ${stu.technology} (${stu.semester})",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Text("${ownedCounts[stu.id] ?: 0} books", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
