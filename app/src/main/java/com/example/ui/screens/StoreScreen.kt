package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.entity.BookEntity
import com.example.ui.components.BookCatalogCard
import com.example.ui.components.BookCoverArtwork
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.ThemeQuickToggleButton
import com.example.ui.theme.polyColors
import com.example.ui.viewmodel.PolyBookUiState
import java.util.Locale

@Composable
fun StoreScreen(
    uiState: PolyBookUiState,
    isDarkTheme: Boolean = false,
    onToggleTheme: () -> Unit = {},
    onOpenDrawer: () -> Unit = {},
    onSearchChange: (String) -> Unit,
    onSelectDepartment: (String?) -> Unit,
    onSelectTechnology: (String?) -> Unit,
    onSelectSemester: (String?) -> Unit,
    onSelectSubject: (String?) -> Unit,
    onClearFilters: () -> Unit,
    onBookClick: (String) -> Unit
) {
    val poly = MaterialTheme.polyColors
    val filter = uiState.filter
    var filtersExpanded by remember { mutableStateOf(false) }

    val departments = remember(uiState.taxonomy, uiState.books) {
        (uiState.taxonomy.map { it.department } + uiState.books.map { it.department }).distinct().sorted()
    }
    val technologies = remember(uiState.taxonomy, uiState.books, filter.selectedDepartment) {
        val source = uiState.taxonomy.filter {
            filter.selectedDepartment == null || it.department == filter.selectedDepartment
        }.map { it.technology } + uiState.books.filter {
            filter.selectedDepartment == null || it.department == filter.selectedDepartment
        }.map { it.technology }
        source.distinct().sorted()
    }
    val semesters = remember(uiState.taxonomy, uiState.books, filter.selectedDepartment, filter.selectedTechnology) {
        val source = uiState.books.filter {
            (filter.selectedDepartment == null || it.department == filter.selectedDepartment) &&
                (filter.selectedTechnology == null || it.technology == filter.selectedTechnology)
        }.map { it.semester }
        source.distinct().sorted()
    }
    val subjects = remember(uiState.books, filter.selectedDepartment, filter.selectedTechnology, filter.selectedSemester) {
        uiState.books.filter {
            (filter.selectedDepartment == null || it.department == filter.selectedDepartment) &&
                (filter.selectedTechnology == null || it.technology == filter.selectedTechnology) &&
                (filter.selectedSemester == null || it.semester == filter.selectedSemester)
        }.map { it.subjectName }.distinct().sorted()
    }

    val featuredBooks = remember(uiState.books) { uiState.books.filter { it.isFeatured } }
    val filteredBooks = uiState.filteredBooks
    val activeFilterCount = listOfNotNull(
        filter.selectedDepartment,
        filter.selectedTechnology,
        filter.selectedSemester,
        filter.selectedSubject
    ).size
    val hasActiveFilters = activeFilterCount > 0 || filter.searchQuery.isNotBlank()

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 164.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Branded Top Greeting Bar + Theme Switcher
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    IconButton(
                        onClick = onOpenDrawer,
                        modifier = Modifier.testTag("open_drawer_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Open navigation menu",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Image(
                        painter = painterResource(id = R.drawable.ic_polybook_mark_1796293466585),
                        contentDescription = "PolyBook",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "PolyBook Store",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = buildString {
                                val firstName = uiState.currentUser?.fullName?.substringBefore(" ") ?: "Student"
                                append(firstName)
                                uiState.currentUser?.semester?.takeIf { it.isNotBlank() }?.let {
                                    append(" • ")
                                    append(it)
                                }
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                ThemeQuickToggleButton(
                    isDarkTheme = isDarkTheme,
                    onToggle = onToggleTheme,
                    onHeroSurface = false
                )
            }
        }

        // Editorial Hero Banner + Search
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.dp, poly.cardBorderHighlight),
                    shadowElevation = if (poly.isDark) 0.dp else 3.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(168.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_bookstore_1796293469718),
                            contentDescription = "PolyBook Academic Digital Bookstore Banner",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            poly.heroGradientStart.copy(alpha = if (poly.isDark) 0.96f else 0.93f),
                                            poly.heroGradientMid.copy(alpha = if (poly.isDark) 0.84f else 0.76f),
                                            poly.heroGradientEnd.copy(alpha = if (poly.isDark) 0.36f else 0.14f)
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Surface(
                                color = Color.White.copy(alpha = 0.18f),
                                shape = RoundedCornerShape(999.dp),
                                border = BorderStroke(0.75.dp, Color.White.copy(alpha = 0.28f))
                            ) {
                                Text(
                                    text = uiState.currentUser?.polytechnicName ?: "BTEB Digital Catalog",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = "Academic Textbooks,\nBuilt for Polytechnics",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Interactive Markdown • Formulas • Diagrams • Code",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFDCEBFF)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = filter.searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = { Text("Search title, subject code (e.g. 28541), author...") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Search Books",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    trailingIcon = {
                        if (filter.searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchChange("") }) {
                                Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                        focusedBorderColor = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("store_search_input")
                )
            }
        }

        // Collapsible Hierarchical Filter Bar (Quick Semester Strip + Full Hierarchy)
        item(span = { GridItemSpan(maxLineSpan) }) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, poly.cardBorderHighlight)
            ) {
                Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { filtersExpanded = !filtersExpanded },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Tune,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Browse Hierarchy",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (activeFilterCount > 0) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(999.dp)
                                ) {
                                    Text(
                                        text = "$activeFilterCount active",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (hasActiveFilters) {
                                TextButton(
                                    onClick = onClearFilters,
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                                    modifier = Modifier.testTag("clear_filters_button")
                                ) {
                                    Text("Reset", style = MaterialTheme.typography.labelMedium)
                                }
                            }
                            Icon(
                                imageVector = if (filtersExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                contentDescription = if (filtersExpanded) "Collapse filters" else "Expand filters",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Always-accessible Semester quick filter pills
                    if (semesters.isNotEmpty()) {
                        FilterRow(
                            label = "Semester",
                            items = semesters,
                            selected = filter.selectedSemester,
                            onSelect = { onSelectSemester(if (it == filter.selectedSemester) null else it) }
                        )
                    }

                    AnimatedVisibility(
                        visible = filtersExpanded || filter.selectedDepartment != null || filter.selectedTechnology != null,
                        enter = expandVertically() + fadeIn(),
                        exit = shrinkVertically() + fadeOut()
                    ) {
                        Column {
                            FilterRow(
                                label = "Department",
                                items = departments,
                                selected = filter.selectedDepartment,
                                onSelect = { onSelectDepartment(if (it == filter.selectedDepartment) null else it) }
                            )
                            FilterRow(
                                label = "Technology",
                                items = technologies,
                                selected = filter.selectedTechnology,
                                onSelect = { onSelectTechnology(if (it == filter.selectedTechnology) null else it) }
                            )
                            if (subjects.isNotEmpty() && (filter.selectedTechnology != null || filter.selectedSemester != null)) {
                                FilterRow(
                                    label = "Subject",
                                    items = subjects,
                                    selected = filter.selectedSubject,
                                    onSelect = { onSelectSubject(if (it == filter.selectedSubject) null else it) }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Featured Books Strip (when no search/filter active)
        if (!hasActiveFilters && featuredBooks.isNotEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Featured BTEB Editions",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(999.dp)
                        ) {
                            Text(
                                text = "${featuredBooks.size} picks",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(featuredBooks, key = { "feat_${it.id}" }) { book ->
                            FeaturedBookBannerCard(
                                book = book,
                                isPurchased = book.id in uiState.purchasedBookIds,
                                onClick = { onBookClick(book.id) }
                            )
                        }
                    }
                }
            }
        }

        // Section Header
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.FilterList,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (hasActiveFilters) "Filtered Books (${filteredBooks.size})" else "All Polytechnic Books",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }

        if (filteredBooks.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                EmptyStateCard(
                    title = "No matching books found",
                    subtitle = "Try clearing one of the Department, Technology, Semester, or Subject filters."
                )
            }
        } else {
            items(filteredBooks, key = { it.id }) { book ->
                BookCatalogCard(
                    book = book,
                    isPurchased = book.id in uiState.purchasedBookIds,
                    onClick = { onBookClick(book.id) }
                )
            }
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun FilterRow(
    label: String,
    items: List<String>,
    selected: String?,
    onSelect: (String) -> Unit
) {
    Column(modifier = Modifier.padding(top = 8.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(4.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(items) { item ->
                val isSelected = item == selected
                FilterChip(
                    selected = isSelected,
                    onClick = { onSelect(item) },
                    label = { Text(item, maxLines = 1) },
                    shape = RoundedCornerShape(10.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = isSelected,
                        borderColor = MaterialTheme.colorScheme.outlineVariant,
                        selectedBorderColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        }
    }
}

@Composable
private fun FeaturedBookBannerCard(
    book: BookEntity,
    isPurchased: Boolean,
    onClick: () -> Unit
) {
    val poly = MaterialTheme.polyColors
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, poly.cardBorderHighlight),
        shadowElevation = if (poly.isDark) 0.dp else 2.dp,
        modifier = Modifier
            .width(284.dp)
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
                    .width(74.dp)
                    .height(102.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${book.subjectCode} • ${book.semester}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = book.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = book.technology,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isPurchased) "Unlocked" else "৳${book.priceBdt} BDT",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isPurchased) poly.success else MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = null,
                            tint = poly.starGold,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = String.format(Locale.US, "%.1f", book.rating),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
