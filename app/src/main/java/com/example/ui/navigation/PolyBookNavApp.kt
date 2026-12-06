package com.example.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalLibrary
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.outlined.LocalLibrary
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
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
import com.example.domain.model.UserRole
import com.example.ui.screens.AdminDashboardScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.BookDetailScreen
import com.example.ui.screens.CartScreen
import com.example.ui.screens.CheckoutScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ReaderScreen
import com.example.ui.screens.StoreScreen
import com.example.ui.screens.StudentDashboardScreen
import com.example.ui.viewmodel.PolyBookViewModel

object PolyBookRoutes {
    const val STORE = "store"
    const val LIBRARY = "library"
    const val CART = "cart"
    const val PROFILE = "profile"
    const val CHECKOUT = "checkout"
    const val ADMIN_HOME = "admin_home"
    const val BOOK_DETAIL = "book/{bookId}"
    const val READER = "reader/{bookId}/{scrollIndex}"

    fun bookDetail(bookId: String) = "book/$bookId"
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
    StudentNavItem(PolyBookRoutes.CART, "Cart", Icons.Filled.ShoppingCart, Icons.Outlined.ShoppingCart, "nav_cart"),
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
        val startDestination = if (uiState.isAdmin) PolyBookRoutes.ADMIN_HOME else PolyBookRoutes.STORE
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        val showStudentChrome = !uiState.isAdmin && currentRoute in setOf(
            PolyBookRoutes.STORE,
            PolyBookRoutes.LIBRARY,
            PolyBookRoutes.CART,
            PolyBookRoutes.PROFILE
        )

        val navigateStudentTab: (String) -> Unit = { route ->
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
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
                                            StudentNavIcon(
                                                item = item,
                                                selected = selected,
                                                cartCount = uiState.cartBooks.size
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
                                        StudentNavIcon(
                                            item = item,
                                            selected = selected,
                                            cartCount = uiState.cartBooks.size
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
                                onOpenReader = { bookId, scrollIdx ->
                                    navController.navigate(PolyBookRoutes.reader(bookId, scrollIdx))
                                },
                                onDeleteBookmark = viewModel::deleteBookmark,
                                onExploreStore = { navigateStudentTab(PolyBookRoutes.STORE) }
                            )
                        }

                        composable(PolyBookRoutes.CART) {
                            Box(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
                                CartScreen(
                                    cartBooks = uiState.cartBooks,
                                    totalBdt = uiState.cartTotalBdt,
                                    onRemoveFromCart = viewModel::removeFromCart,
                                    onBookClick = { bookId -> navController.navigate(PolyBookRoutes.bookDetail(bookId)) },
                                    onProceedToCheckout = {
                                        viewModel.clearLastCompletedOrder()
                                        navController.navigate(PolyBookRoutes.CHECKOUT)
                                    },
                                    onExploreStore = { navigateStudentTab(PolyBookRoutes.STORE) }
                                )
                            }
                        }

                        composable(PolyBookRoutes.PROFILE) {
                            Box(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
                                ProfileScreen(
                                    user = currentUser,
                                    taxonomy = uiState.taxonomy,
                                    ownedBooksCount = uiState.purchasedBookIds.size,
                                    appThemeMode = uiState.appThemeMode,
                                    onUpdateAppThemeMode = viewModel::updateAppThemeMode,
                                    onUpdateProfile = viewModel::updateProfile,
                                    onSwitchRoleDemo = { role -> viewModel.quickDemoLogin(role) },
                                    onSignOut = viewModel::signOut
                                )
                            }
                        }

                        composable(PolyBookRoutes.CHECKOUT) {
                            CheckoutScreen(
                                cartBooks = uiState.cartBooks,
                                totalBdt = uiState.cartTotalBdt,
                                isBusy = uiState.isBusy,
                                errorMessage = uiState.errorMessage,
                                completedOrder = uiState.lastCompletedOrder,
                                onBack = { navController.popBackStack() },
                                onSubmitPayment = viewModel::submitCheckout,
                                onGoToLibrary = {
                                    viewModel.clearLastCompletedOrder()
                                    navController.popBackStack(PolyBookRoutes.STORE, false)
                                    navigateStudentTab(PolyBookRoutes.LIBRARY)
                                }
                            )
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
                                    isInCart = book.id in uiState.cartBookIds,
                                    readingProgressPercent = prog?.progressPercent ?: 0,
                                    isDarkTheme = isDarkTheme,
                                    onBack = { navController.popBackStack() },
                                    onOpenReader = {
                                        navController.navigate(PolyBookRoutes.reader(book.id, prog?.scrollIndex ?: 0))
                                    },
                                    onAddToCart = { viewModel.addToCart(book.id) },
                                    onGoToCart = {
                                        navController.popBackStack()
                                        navigateStudentTab(PolyBookRoutes.CART)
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
                                    isInCart = book.id in uiState.cartBookIds,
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
                                        if (book.id !in uiState.cartBookIds) {
                                            viewModel.addToCart(book.id)
                                        }
                                        navController.popBackStack()
                                        navigateStudentTab(PolyBookRoutes.CART)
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

@Composable
private fun StudentNavIcon(
    item: StudentNavItem,
    selected: Boolean,
    cartCount: Int
) {
    val iconVector = if (selected) item.selectedIcon else item.unselectedIcon
    if (item.route == PolyBookRoutes.CART && cartCount > 0) {
        BadgedBox(
            badge = {
                Badge(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Text("$cartCount")
                }
            }
        ) {
            Icon(imageVector = iconVector, contentDescription = item.label)
        }
    } else {
        Icon(imageVector = iconVector, contentDescription = item.label)
    }
}
