package com.example.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocalLibrary
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.outlined.LocalLibrary
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.data.local.entity.UserEntity
import com.example.domain.model.UserRole
import com.example.ui.components.BlueprintHeroBox
import com.example.ui.screens.AdminDashboardScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.BookDetailScreen
import com.example.ui.screens.CheckoutScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ReaderScreen
import com.example.ui.screens.StoreScreen
import com.example.ui.screens.StudentDashboardScreen
import com.example.ui.theme.polyColors
import com.example.ui.viewmodel.PolyBookViewModel
import kotlinx.coroutines.launch

object PolyBookRoutes {
    const val STORE = "store"
    const val LIBRARY = "library"
    const val PROFILE = "profile"
    const val CHECKOUT = "checkout/{bookId}"
    const val ADMIN_HOME = "admin_home"
    const val BOOK_DETAIL = "book/{bookId}"
    const val READER = "reader/{bookId}/{scrollIndex}"

    fun bookDetail(bookId: String) = "book/$bookId"
    fun checkout(bookId: String) = "checkout/$bookId"
    fun reader(bookId: String, scrollIndex: Int = 0) = "reader/$bookId/$scrollIndex"
}

private data class StudentNavItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val studentNavItems = listOf(
    StudentNavItem(PolyBookRoutes.STORE, "Store", Icons.Filled.Storefront, Icons.Outlined.Storefront, "nav_store"),
    StudentNavItem(PolyBookRoutes.LIBRARY, "Library", Icons.Filled.LocalLibrary, Icons.Outlined.LocalLibrary, "nav_library"),
    StudentNavItem(PolyBookRoutes.PROFILE, "Profile", Icons.Filled.Person, Icons.Outlined.Person, "nav_profile")
)

@Composable
fun PolyBookNavApp(
    viewModel: PolyBookViewModel,
    isDarkTheme: Boolean = isSystemInDarkTheme()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.bannerMessage) {
        uiState.bannerMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearMessages()
        }
    }

    if (!uiState.isInitialized) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_polybook_mark_1796293466585),
                    contentDescription = "PolyBook Logo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(20.dp))
                )
                Text(
                    text = "PolyBook",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                CircularProgressIndicator(
                    strokeWidth = 3.dp,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
        return
    }

    val currentUser = uiState.currentUser
    if (currentUser == null) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { _ ->
            AuthScreen(
                taxonomy = uiState.taxonomy,
                isBusy = uiState.isBusy,
                errorMessage = uiState.errorMessage,
                isDarkTheme = isDarkTheme,
                onToggleTheme = { viewModel.toggleQuickTheme(isDarkTheme) },
                onSignIn = viewModel::signIn,
                onSignUpStudent = viewModel::signUpStudent,
                onQuickDemoLogin = viewModel::quickDemoLogin
            )
        }
        return
    }

    key(currentUser.id, currentUser.role) {
        val navController = rememberNavController()
        val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
        val scope = rememberCoroutineScope()
        val startDestination = if (uiState.isAdmin) PolyBookRoutes.ADMIN_HOME else PolyBookRoutes.STORE
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        val showStudentChrome = !uiState.isAdmin && currentRoute in setOf(
            PolyBookRoutes.STORE,
            PolyBookRoutes.LIBRARY,
            PolyBookRoutes.PROFILE
        )

        val navigateStudentTab: (String) -> Unit = { route ->
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }

        val openDrawer: () -> Unit = {
            scope.launch { drawerState.open() }
        }

        BackHandler(enabled = drawerState.isOpen) {
            scope.launch { drawerState.close() }
        }

        val navItemColors = NavigationBarItemDefaults.colors(
            selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
            selectedTextColor = MaterialTheme.colorScheme.primary,
            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
        )

        val railItemColors = NavigationRailItemDefaults.colors(
            selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
            selectedTextColor = MaterialTheme.colorScheme.primary,
            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
        )

        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = showStudentChrome,
            drawerContent = {
                if (!uiState.isAdmin) {
                    PolyBookDrawerSheet(
                        user = currentUser,
                        currentRoute = currentRoute,
                        ownedBooksCount = uiState.purchasedBookIds.size,
                        isDarkTheme = isDarkTheme,
                        onSelectRoute = { route ->
                            scope.launch {
                                drawerState.close()
                                navigateStudentTab(route)
                            }
                        },
                        onToggleTheme = {
                            viewModel.toggleQuickTheme(isDarkTheme)
                        },
                        onSwitchToAdminDemo = {
                            scope.launch {
                                drawerState.close()
                                viewModel.quickDemoLogin(UserRole.ADMIN)
                            }
                        },
                        onSignOut = {
                            scope.launch {
                                drawerState.close()
                                viewModel.signOut()
                            }
                        }
                    )
                }
            }
        ) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useRail = maxWidth >= 600.dp

                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background,
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    bottomBar = {
                        if (showStudentChrome && !useRail) {
                            Column {
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                NavigationBar(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    tonalElevation = 0.dp
                                ) {
                                    studentNavItems.forEach { item ->
                                        val selected = currentRoute == item.route
                                        NavigationBarItem(
                                            selected = selected,
                                            onClick = { navigateStudentTab(item.route) },
                                            icon = {
                                                Icon(
                                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                    contentDescription = item.label
                                                )
                                            },
                                            label = {
                                                Text(
                                                    text = item.label,
                                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                                )
                                            },
                                            colors = navItemColors,
                                            modifier = Modifier.testTag(item.testTag)
                                        )
                                    }
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = innerPadding.calculateBottomPadding())
                    ) {
                        if (showStudentChrome && useRail) {
                            NavigationRail(
                                containerColor = MaterialTheme.colorScheme.surface,
                                modifier = Modifier.statusBarsPadding()
                            ) {
                                studentNavItems.forEach { item ->
                                    val selected = currentRoute == item.route
                                    NavigationRailItem(
                                        selected = selected,
                                        onClick = { navigateStudentTab(item.route) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                contentDescription = item.label
                                            )
                                        },
                                        label = { Text(item.label) },
                                        colors = railItemColors,
                                        modifier = Modifier.testTag(item.testTag)
                                    )
                                }
                            }
                            VerticalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }

                        NavHost(
                            navController = navController,
                            startDestination = startDestination,
                            enterTransition = { fadeIn(animationSpec = tween(220)) },
                            exitTransition = { fadeOut(animationSpec = tween(180)) },
                            modifier = Modifier.weight(1f)
                        ) {
                            composable(PolyBookRoutes.STORE) {
                                Box(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
                                    StoreScreen(
                                        uiState = uiState,
                                        isDarkTheme = isDarkTheme,
                                        onToggleTheme = { viewModel.toggleQuickTheme(isDarkTheme) },
                                        onOpenDrawer = openDrawer,
                                        onSearchChange = viewModel::updateSearchQuery,
                                        onSelectDepartment = viewModel::selectDepartment,
                                        onSelectTechnology = viewModel::selectTechnology,
                                        onSelectSemester = viewModel::selectSemester,
                                        onSelectSubject = viewModel::selectSubject,
                                        onClearFilters = viewModel::clearAllFilters,
                                        onBookClick = { bookId -> navController.navigate(PolyBookRoutes.bookDetail(bookId)) }
                                    )
                                }
                            }

                            composable(PolyBookRoutes.LIBRARY) {
                                StudentDashboardScreen(
                                    uiState = uiState,
                                    isDarkTheme = isDarkTheme,
                                    onToggleTheme = { viewModel.toggleQuickTheme(isDarkTheme) },
                                    onOpenDrawer = openDrawer,
                                    onOpenReader = { bookId, scrollIdx ->
                                        navController.navigate(PolyBookRoutes.reader(bookId, scrollIdx))
                                    },
                                    onDeleteBookmark = viewModel::deleteBookmark,
                                    onExploreStore = { navigateStudentTab(PolyBookRoutes.STORE) }
                                )
                            }

                            composable(PolyBookRoutes.PROFILE) {
                                Box(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
                                    ProfileScreen(
                                        user = currentUser,
                                        taxonomy = uiState.taxonomy,
                                        ownedBooksCount = uiState.purchasedBookIds.size,
                                        appThemeMode = uiState.appThemeMode,
                                        onUpdateAppThemeMode = viewModel::updateAppThemeMode,
                                        onOpenDrawer = openDrawer,
                                        onUpdateProfile = viewModel::updateProfile,
                                        onSwitchRoleDemo = { role -> viewModel.quickDemoLogin(role) },
                                        onSignOut = viewModel::signOut
                                    )
                                }
                            }

                            composable(
                                route = PolyBookRoutes.CHECKOUT,
                                arguments = listOf(navArgument("bookId") { type = NavType.StringType })
                            ) { entry ->
                                val bookId = entry.arguments?.getString("bookId").orEmpty()
                                val book = uiState.books.firstOrNull { it.id == bookId }
                                if (book != null) {
                                    CheckoutScreen(
                                        book = book,
                                        isBusy = uiState.isBusy,
                                        errorMessage = uiState.errorMessage,
                                        completedOrder = uiState.lastCompletedOrder,
                                        onBack = { navController.popBackStack() },
                                        onSubmitPayment = { request ->
                                            viewModel.submitDirectCheckout(book.id, request)
                                        },
                                        onGoToLibrary = {
                                            viewModel.clearLastCompletedOrder()
                                            navController.popBackStack(PolyBookRoutes.STORE, false)
                                            navigateStudentTab(PolyBookRoutes.LIBRARY)
                                        }
                                    )
                                }
                            }

                            composable(
                                route = PolyBookRoutes.BOOK_DETAIL,
                                arguments = listOf(navArgument("bookId") { type = NavType.StringType })
                            ) { entry ->
                                val bookId = entry.arguments?.getString("bookId").orEmpty()
                                val book = uiState.books.firstOrNull { it.id == bookId }
                                if (book != null) {
                                    val prog = uiState.readingProgressMap[book.id]
                                    BookDetailScreen(
                                        book = book,
                                        isPurchased = book.id in uiState.purchasedBookIds,
                                        isAdmin = uiState.isAdmin,
                                        readingProgressPercent = prog?.progressPercent ?: 0,
                                        isDarkTheme = isDarkTheme,
                                        onBack = { navController.popBackStack() },
                                        onOpenReader = {
                                            navController.navigate(PolyBookRoutes.reader(book.id, prog?.scrollIndex ?: 0))
                                        },
                                        onBuyNow = {
                                            viewModel.clearLastCompletedOrder()
                                            viewModel.clearMessages()
                                            navController.navigate(PolyBookRoutes.checkout(book.id))
                                        }
                                    )
                                }
                            }

                            composable(
                                route = PolyBookRoutes.READER,
                                arguments = listOf(
                                    navArgument("bookId") { type = NavType.StringType },
                                    navArgument("scrollIndex") { type = NavType.IntType; defaultValue = 0 }
                                )
                            ) { entry ->
                                val bookId = entry.arguments?.getString("bookId").orEmpty()
                                val scrollIndex = entry.arguments?.getInt("scrollIndex") ?: 0
                                val book = uiState.books.firstOrNull { it.id == bookId }
                                if (book != null) {
                                    val bookBookmarks = uiState.bookmarks.filter { it.bookId == book.id }
                                    ReaderScreen(
                                        book = book,
                                        isPurchased = book.id in uiState.purchasedBookIds,
                                        isAdmin = uiState.isAdmin,
                                        initialScrollIndex = scrollIndex,
                                        bookmarks = bookBookmarks,
                                        readerSettings = uiState.readerSettings,
                                        onBack = { navController.popBackStack() },
                                        onSaveProgress = { idx, pct -> viewModel.updateReadingProgress(book.id, idx, pct) },
                                        onAddBookmark = { sec, idx, note ->
                                            viewModel.addBookmark(book.id, book.title, sec, idx, note)
                                        },
                                        onDeleteBookmark = viewModel::deleteBookmark,
                                        onUpdateFontSize = viewModel::updateReaderFontSize,
                                        onUpdateReaderTheme = viewModel::updateReaderTheme,
                                        onUnlockBook = {
                                            viewModel.clearLastCompletedOrder()
                                            viewModel.clearMessages()
                                            navController.navigate(PolyBookRoutes.checkout(book.id))
                                        }
                                    )
                                }
                            }

                            composable(PolyBookRoutes.ADMIN_HOME) {
                                AdminDashboardScreen(
                                    uiState = uiState,
                                    isDarkTheme = isDarkTheme,
                                    onToggleTheme = { viewModel.toggleQuickTheme(isDarkTheme) },
                                    onSaveBook = viewModel::adminSaveBook,
                                    onUpdateBookPrice = viewModel::adminUpdatePrice,
                                    onDeleteBook = viewModel::adminDeleteBook,
                                    onPreviewBookReader = { bookId ->
                                        navController.navigate(PolyBookRoutes.reader(bookId, 0))
                                    },
                                    onAddTaxonomy = viewModel::adminAddTaxonomy,
                                    onDeleteTaxonomy = viewModel::adminDeleteTaxonomy,
                                    onApproveOrder = viewModel::adminApproveOrder,
                                    onRejectOrder = viewModel::adminRejectOrder,
                                    onSwitchToStudentDemo = { viewModel.quickDemoLogin(UserRole.STUDENT) },
                                    onSignOut = viewModel::signOut
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PolyBookDrawerSheet(
    user: UserEntity,
    currentRoute: String?,
    ownedBooksCount: Int,
    isDarkTheme: Boolean,
    onSelectRoute: (String) -> Unit,
    onToggleTheme: () -> Unit,
    onSwitchToAdminDemo: () -> Unit,
    onSignOut: () -> Unit
) {
    val poly = MaterialTheme.polyColors
    val initials = remember(user.fullName) {
        user.fullName.trim().split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercase() }
            .ifBlank { "PB" }
    }
    val drawerItemColors = NavigationDrawerItemDefaults.colors(
        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
        selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
        selectedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
        unselectedContainerColor = Color.Transparent,
        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
        unselectedTextColor = MaterialTheme.colorScheme.onSurface
    )

    ModalDrawerSheet(
        drawerContainerColor = MaterialTheme.colorScheme.surface,
        drawerContentColor = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier
            .width(304.dp)
            .testTag("navigation_drawer_sheet")
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                // Branded Blueprint Hero Header
            BlueprintHeroBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 22.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(
                                            Color.White.copy(alpha = 0.28f),
                                            Color.White.copy(alpha = 0.14f)
                                        )
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = initials,
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = user.fullName,
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = user.email,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFDCEBFF),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Text(
                        text = "${user.polytechnicName} • ${user.semester}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFDCEBFF),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = Color.White.copy(alpha = 0.16f),
                        border = BorderStroke(0.75.dp, Color.White.copy(alpha = 0.25f))
                    ) {
                        Text(
                            text = "$ownedBooksCount Owned Book${if (ownedBooksCount == 1) "" else "s"}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "NAVIGATE",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp)
            )

            studentNavItems.forEach { item ->
                val selected = currentRoute == item.route
                NavigationDrawerItem(
                    label = {
                        Text(
                            text = if (item.route == PolyBookRoutes.LIBRARY) "My Library" else item.label,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                        )
                    },
                    selected = selected,
                    onClick = { onSelectRoute(item.route) },
                    icon = {
                        Icon(
                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                            contentDescription = item.label
                        )
                    },
                    badge = if (item.route == PolyBookRoutes.LIBRARY && ownedBooksCount > 0) {
                        {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = if (selected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.surfaceContainerHigh
                                }
                            ) {
                                Text(
                                    text = "$ownedBooksCount",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (selected) {
                                        MaterialTheme.colorScheme.onPrimary
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                    } else {
                        null
                    },
                    colors = drawerItemColors,
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 2.dp)
                        .testTag("drawer_${item.route}")
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.outlineVariant
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "QUICK ACTIONS",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp)
            )

            NavigationDrawerItem(
                label = {
                    Text(
                        text = if (isDarkTheme) "Switch to Light Mode" else "Switch to Dark Mode",
                        fontWeight = FontWeight.Medium
                    )
                },
                selected = false,
                onClick = onToggleTheme,
                icon = {
                    Icon(
                        imageVector = if (isDarkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                        contentDescription = "Toggle appearance"
                    )
                },
                colors = drawerItemColors,
                modifier = Modifier
                    .padding(horizontal = 12.dp, vertical = 2.dp)
                    .testTag("drawer_toggle_theme")
            )

            NavigationDrawerItem(
                label = {
                    Text(
                        text = "Switch to Admin Demo",
                        fontWeight = FontWeight.Medium
                    )
                },
                selected = false,
                onClick = onSwitchToAdminDemo,
                icon = {
                    Icon(
                        imageVector = Icons.Filled.AdminPanelSettings,
                        contentDescription = "Switch to Admin Demo"
                    )
                },
                colors = drawerItemColors,
                modifier = Modifier
                    .padding(horizontal = 12.dp, vertical = 2.dp)
                    .testTag("drawer_switch_admin")
            )

                Spacer(modifier = Modifier.height(12.dp))
            }

            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp),
                color = poly.cardBorderHighlight
            )
            Spacer(modifier = Modifier.height(6.dp))

            NavigationDrawerItem(
                label = {
                    Text(
                        text = "Sign Out",
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.error
                    )
                },
                selected = false,
                onClick = onSignOut,
                icon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Logout,
                        contentDescription = "Sign Out",
                        tint = MaterialTheme.colorScheme.error
                    )
                },
                colors = NavigationDrawerItemDefaults.colors(
                    unselectedContainerColor = Color.Transparent
                ),
                modifier = Modifier
                    .padding(horizontal = 12.dp, vertical = 6.dp)
                    .testTag("drawer_sign_out")
            )
        }
    }
}
