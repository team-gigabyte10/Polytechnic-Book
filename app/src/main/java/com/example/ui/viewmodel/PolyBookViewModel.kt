package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.entity.AcademicTaxonomyEntity
import com.example.data.local.entity.BookEntity
import com.example.data.local.entity.BookmarkEntity
import com.example.data.local.entity.OrderEntity
import com.example.data.local.entity.ReadingProgressEntity
import com.example.data.local.entity.UserEntity
import com.example.data.repository.PolyBookRepository
import com.example.domain.model.AdminAnalyticsSummary
import com.example.domain.model.AppThemeMode
import com.example.domain.model.CheckoutRequest
import com.example.domain.model.GatewaySalesStat
import com.example.domain.model.OrderStatus
import com.example.domain.model.ReaderSettings
import com.example.domain.model.ReaderTheme
import com.example.domain.model.TechnologySalesStat
import com.example.domain.model.UserRole
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class StoreFilterState(
    val searchQuery: String = "",
    val selectedDepartment: String? = null,
    val selectedTechnology: String? = null,
    val selectedSemester: String? = null,
    val selectedSubject: String? = null
)

data class PolyBookUiState(
    val isInitialized: Boolean = false,
    val isBusy: Boolean = false,
    val currentUser: UserEntity? = null,
    val books: List<BookEntity> = emptyList(),
    val taxonomy: List<AcademicTaxonomyEntity> = emptyList(),
    val filter: StoreFilterState = StoreFilterState(),
    val cartBookIds: Set<String> = emptySet(),
    val purchasedBookIds: Set<String> = emptySet(),
    val userOrders: List<OrderEntity> = emptyList(),
    val readingProgressMap: Map<String, ReadingProgressEntity> = emptyMap(),
    val bookmarks: List<BookmarkEntity> = emptyList(),
    val readerSettings: ReaderSettings = ReaderSettings(),
    val appThemeMode: AppThemeMode = AppThemeMode.SYSTEM,
    val allOrders: List<OrderEntity> = emptyList(),
    val allStudents: List<UserEntity> = emptyList(),
    val purchasedCountsByStudent: Map<String, Int> = emptyMap(),
    val analytics: AdminAnalyticsSummary = AdminAnalyticsSummary(),
    val bannerMessage: String? = null,
    val errorMessage: String? = null,
    val lastCompletedOrder: OrderEntity? = null
) {
    val isAdmin: Boolean get() = currentUser?.role == UserRole.ADMIN.name

    val cartBooks: List<BookEntity>
        get() = books.filter { it.id in cartBookIds && it.id !in purchasedBookIds }

    val cartTotalBdt: Int
        get() = cartBooks.sumOf { it.priceBdt }

    val purchasedBooks: List<BookEntity>
        get() = books.filter { it.id in purchasedBookIds }

    val filteredBooks: List<BookEntity>
        get() = books.filter { book ->
            val q = filter.searchQuery.trim()
            val matchesQuery = q.isEmpty() ||
                book.title.contains(q, ignoreCase = true) ||
                book.subjectCode.contains(q, ignoreCase = true) ||
                book.subjectName.contains(q, ignoreCase = true) ||
                book.author.contains(q, ignoreCase = true) ||
                book.technology.contains(q, ignoreCase = true)
            val matchesDept = filter.selectedDepartment == null || book.department == filter.selectedDepartment
            val matchesTech = filter.selectedTechnology == null || book.technology == filter.selectedTechnology
            val matchesSem = filter.selectedSemester == null || book.semester == filter.selectedSemester
            val matchesSubj = filter.selectedSubject == null || book.subjectName == filter.selectedSubject
            matchesQuery && matchesDept && matchesTech && matchesSem && matchesSubj
        }
}

class PolyBookViewModel(
    private val repository: PolyBookRepository
) : ViewModel() {

    private val localState = MutableStateFlow(LocalUiControls())

    private data class LocalUiControls(
        val isInitialized: Boolean = false,
        val isBusy: Boolean = false,
        val filter: StoreFilterState = StoreFilterState(),
        val bannerMessage: String? = null,
        val errorMessage: String? = null,
        val lastCompletedOrder: OrderEntity? = null
    )

    private val coreDataFlow = combine(
        repository.currentUserFlow,
        repository.allBooksFlow,
        repository.allTaxonomyFlow,
        repository.cartItemsFlow,
        repository.purchasedBooksFlow
    ) { user, books, taxonomy, cartItems, purchased ->
        CoreDataBundle(
            user = user,
            books = books,
            taxonomy = taxonomy,
            cartBookIds = cartItems.map { it.bookId }.toSet(),
            purchasedBookIds = purchased.map { it.bookId }.toSet()
        )
    }

    private val readerAndOrdersFlow = combine(
        repository.userOrdersFlow,
        repository.readingProgressFlow,
        repository.bookmarksFlow,
        repository.readerSettingsFlow,
        repository.appThemeModeFlow
    ) { userOrders, progress, bookmarks, settings, themeMode ->
        ReaderOrdersBundle(
            userOrders = userOrders,
            progressMap = progress.associateBy { it.bookId },
            bookmarks = bookmarks,
            readerSettings = settings,
            appThemeMode = themeMode
        )
    }

    private val adminDataFlow = combine(
        repository.allOrdersFlow,
        repository.allStudentsFlow,
        repository.allPurchasedBooksFlow
    ) { allOrders, allStudents, allPurchased ->
        AdminBundle(
            allOrders = allOrders,
            allStudents = allStudents,
            purchasedCountsByStudent = allPurchased.groupingBy { it.userId }.eachCount()
        )
    }

    val uiState: StateFlow<PolyBookUiState> = combine(
        coreDataFlow,
        readerAndOrdersFlow,
        adminDataFlow,
        localState
    ) { core, reader, admin, ctrl ->
        val verifiedOrders = admin.allOrders.filter { it.status == OrderStatus.VERIFIED.name }
        val pendingCount = admin.allOrders.count { it.status == OrderStatus.PENDING_VERIFICATION.name }
        val gatewayStats = verifiedOrders.groupBy { it.gateway }.map { (gw, orders) ->
            GatewaySalesStat(
                gateway = gw,
                totalBdt = orders.sumOf { it.totalAmountBdt },
                orderCount = orders.size
            )
        }.sortedByDescending { it.totalBdt }

        val bookById = core.books.associateBy { it.id }
        val techRevenueMap = mutableMapOf<String, Int>()
        val techCountMap = mutableMapOf<String, Int>()
        core.books.forEach { book ->
            techCountMap[book.technology] = (techCountMap[book.technology] ?: 0) + 1
        }
        verifiedOrders.forEach { order ->
            order.bookIdsCsv.split(",").map { it.trim() }.forEach { bookId ->
                val book = bookById[bookId]
                if (book != null) {
                    techRevenueMap[book.technology] =
                        (techRevenueMap[book.technology] ?: 0) + book.priceBdt
                }
            }
        }
        val techStats = techCountMap.map { (tech, count) ->
            TechnologySalesStat(
                technology = tech,
                bookCount = count,
                revenueBdt = techRevenueMap[tech] ?: 0
            )
        }.sortedByDescending { it.revenueBdt }

        PolyBookUiState(
            isInitialized = ctrl.isInitialized,
            isBusy = ctrl.isBusy,
            currentUser = core.user,
            books = core.books,
            taxonomy = core.taxonomy,
            filter = ctrl.filter,
            cartBookIds = core.cartBookIds,
            purchasedBookIds = core.purchasedBookIds,
            userOrders = reader.userOrders,
            readingProgressMap = reader.progressMap,
            bookmarks = reader.bookmarks,
            readerSettings = reader.readerSettings,
            appThemeMode = reader.appThemeMode,
            allOrders = admin.allOrders,
            allStudents = admin.allStudents,
            purchasedCountsByStudent = admin.purchasedCountsByStudent,
            analytics = AdminAnalyticsSummary(
                totalRevenueBdt = verifiedOrders.sumOf { it.totalAmountBdt },
                verifiedOrdersCount = verifiedOrders.size,
                pendingOrdersCount = pendingCount,
                totalStudentsCount = admin.allStudents.size,
                totalBooksCount = core.books.size,
                gatewayStats = gatewayStats,
                technologyStats = techStats
            ),
            bannerMessage = ctrl.bannerMessage,
            errorMessage = ctrl.errorMessage,
            lastCompletedOrder = ctrl.lastCompletedOrder
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = PolyBookUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            localState.update { it.copy(isInitialized = true) }
        }
    }

    fun clearMessages() {
        localState.update { it.copy(bannerMessage = null, errorMessage = null) }
    }

    fun clearLastCompletedOrder() {
        localState.update { it.copy(lastCompletedOrder = null) }
    }

    // Auth Actions
    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            localState.update { it.copy(isBusy = true, errorMessage = null) }
            val result = repository.signIn(email, password)
            localState.update { ctrl ->
                result.fold(
                    onSuccess = { ctrl.copy(isBusy = false, bannerMessage = "Welcome back, ${it.fullName}!") },
                    onFailure = { ctrl.copy(isBusy = false, errorMessage = it.message ?: "Sign in failed.") }
                )
            }
        }
    }

    fun quickDemoLogin(role: UserRole) {
        viewModelScope.launch {
            localState.update { it.copy(isBusy = true, errorMessage = null) }
            val result = repository.quickDemoLogin(role)
            localState.update { ctrl ->
                result.fold(
                    onSuccess = { ctrl.copy(isBusy = false, bannerMessage = "Signed in as ${it.fullName} (${role.label})") },
                    onFailure = { ctrl.copy(isBusy = false, errorMessage = it.message) }
                )
            }
        }
    }

    fun signUpStudent(
        fullName: String,
        email: String,
        password: String,
        polytechnicName: String,
        department: String,
        technology: String,
        semester: String
    ) {
        viewModelScope.launch {
            localState.update { it.copy(isBusy = true, errorMessage = null) }
            val result = repository.signUpStudent(
                fullName = fullName,
                email = email,
                password = password,
                polytechnicName = polytechnicName,
                department = department,
                technology = technology,
                semester = semester
            )
            localState.update { ctrl ->
                result.fold(
                    onSuccess = { ctrl.copy(isBusy = false, bannerMessage = "Account created! Welcome, ${it.fullName}.") },
                    onFailure = { ctrl.copy(isBusy = false, errorMessage = it.message ?: "Registration failed.") }
                )
            }
        }
    }

    fun updateProfile(
        fullName: String,
        polytechnicName: String,
        department: String,
        technology: String,
        semester: String
    ) {
        val uid = uiState.value.currentUser?.id ?: return
        viewModelScope.launch {
            val result = repository.updateStudentProfile(
                userId = uid,
                fullName = fullName,
                polytechnicName = polytechnicName,
                department = department,
                technology = technology,
                semester = semester
            )
            localState.update { ctrl ->
                result.fold(
                    onSuccess = { ctrl.copy(bannerMessage = "Student profile updated.") },
                    onFailure = { ctrl.copy(errorMessage = it.message) }
                )
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            repository.signOut()
            localState.update { it.copy(filter = StoreFilterState(), lastCompletedOrder = null) }
        }
    }

    // Store Filtering
    fun updateSearchQuery(query: String) {
        localState.update { it.copy(filter = it.filter.copy(searchQuery = query)) }
    }

    fun selectDepartment(department: String?) {
        localState.update {
            it.copy(
                filter = it.filter.copy(
                    selectedDepartment = department,
                    selectedTechnology = null,
                    selectedSemester = null,
                    selectedSubject = null
                )
            )
        }
    }

    fun selectTechnology(technology: String?) {
        localState.update {
            it.copy(
                filter = it.filter.copy(
                    selectedTechnology = technology,
                    selectedSemester = null,
                    selectedSubject = null
                )
            )
        }
    }

    fun selectSemester(semester: String?) {
        localState.update {
            it.copy(
                filter = it.filter.copy(
                    selectedSemester = semester,
                    selectedSubject = null
                )
            )
        }
    }

    fun selectSubject(subject: String?) {
        localState.update { it.copy(filter = it.filter.copy(selectedSubject = subject)) }
    }

    fun clearAllFilters() {
        localState.update { it.copy(filter = StoreFilterState()) }
    }

    // Cart & Payment
    fun addToCart(bookId: String) {
        val uid = uiState.value.currentUser?.id ?: return
        if (bookId in uiState.value.purchasedBookIds) {
            localState.update { it.copy(bannerMessage = "You already own this book in your Library.") }
            return
        }
        viewModelScope.launch {
            repository.addToCart(uid, bookId)
            localState.update { it.copy(bannerMessage = "Added to cart.") }
        }
    }

    fun removeFromCart(bookId: String) {
        val uid = uiState.value.currentUser?.id ?: return
        viewModelScope.launch {
            repository.removeFromCart(uid, bookId)
        }
    }

    fun submitCheckout(request: CheckoutRequest) {
        val state = uiState.value
        val user = state.currentUser ?: return
        val cartBooks = state.cartBooks
        viewModelScope.launch {
            localState.update { it.copy(isBusy = true, errorMessage = null) }
            val result = repository.checkoutCart(user, cartBooks, request)
            localState.update { ctrl ->
                result.fold(
                    onSuccess = { order ->
                        val msg = if (order.status == OrderStatus.VERIFIED.name) {
                            "Payment verified! Your books are unlocked in Library."
                        } else {
                            "Send Money submitted (TrxID: ${order.transactionId}). Pending Admin verification."
                        }
                        ctrl.copy(
                            isBusy = false,
                            bannerMessage = msg,
                            lastCompletedOrder = order
                        )
                    },
                    onFailure = { err ->
                        ctrl.copy(isBusy = false, errorMessage = err.message ?: "Payment failed.")
                    }
                )
            }
        }
    }

    // Reader Actions
    fun updateReadingProgress(bookId: String, scrollIndex: Int, progressPercent: Int) {
        val uid = uiState.value.currentUser?.id ?: return
        viewModelScope.launch {
            repository.saveReadingProgress(uid, bookId, scrollIndex, progressPercent)
        }
    }

    fun addBookmark(bookId: String, bookTitle: String, sectionTitle: String, scrollIndex: Int, note: String) {
        val uid = uiState.value.currentUser?.id ?: return
        viewModelScope.launch {
            repository.addBookmark(uid, bookId, bookTitle, sectionTitle, scrollIndex, note)
            localState.update { it.copy(bannerMessage = "Bookmark saved: $sectionTitle") }
        }
    }

    fun deleteBookmark(bookmarkId: Long) {
        val uid = uiState.value.currentUser?.id ?: return
        viewModelScope.launch {
            repository.deleteBookmark(uid, bookmarkId)
        }
    }

    fun updateReaderFontSize(sizeSp: Int) {
        viewModelScope.launch { repository.updateReaderFontSize(sizeSp) }
    }

    fun updateReaderTheme(theme: ReaderTheme) {
        viewModelScope.launch { repository.updateReaderTheme(theme) }
    }

    fun updateAppThemeMode(mode: AppThemeMode) {
        viewModelScope.launch { repository.updateAppThemeMode(mode) }
    }

    fun toggleQuickTheme(isCurrentlyDark: Boolean) {
        val next = if (isCurrentlyDark) AppThemeMode.LIGHT else AppThemeMode.DARK
        updateAppThemeMode(next)
    }

    // Admin Actions
    fun adminSaveBook(book: BookEntity) {
        val caller = uiState.value.currentUser ?: return
        viewModelScope.launch {
            val result = repository.adminUpsertBook(caller, book)
            localState.update { ctrl ->
                result.fold(
                    onSuccess = { ctrl.copy(bannerMessage = "Saved book: ${book.title}") },
                    onFailure = { ctrl.copy(errorMessage = it.message) }
                )
            }
        }
    }

    fun adminUpdatePrice(bookId: String, newPriceBdt: Int) {
        val caller = uiState.value.currentUser ?: return
        viewModelScope.launch {
            val result = repository.adminUpdateBookPrice(caller, bookId, newPriceBdt)
            localState.update { ctrl ->
                result.fold(
                    onSuccess = { ctrl.copy(bannerMessage = "Book price updated to ৳$newPriceBdt") },
                    onFailure = { ctrl.copy(errorMessage = it.message) }
                )
            }
        }
    }

    fun adminDeleteBook(bookId: String) {
        val caller = uiState.value.currentUser ?: return
        viewModelScope.launch {
            val result = repository.adminDeleteBook(caller, bookId)
            localState.update { ctrl ->
                result.fold(
                    onSuccess = { ctrl.copy(bannerMessage = "Book removed from catalog.") },
                    onFailure = { ctrl.copy(errorMessage = it.message) }
                )
            }
        }
    }

    fun adminAddTaxonomy(
        department: String,
        technology: String,
        semester: String,
        subjectCode: String,
        subjectName: String
    ) {
        val caller = uiState.value.currentUser ?: return
        viewModelScope.launch {
            val result = repository.adminAddTaxonomy(
                caller,
                AcademicTaxonomyEntity(
                    department = department.trim(),
                    technology = technology.trim(),
                    semester = semester.trim(),
                    subjectCode = subjectCode.trim(),
                    subjectName = subjectName.trim()
                )
            )
            localState.update { ctrl ->
                result.fold(
                    onSuccess = { ctrl.copy(bannerMessage = "Added $subjectCode • $subjectName") },
                    onFailure = { ctrl.copy(errorMessage = it.message) }
                )
            }
        }
    }

    fun adminDeleteTaxonomy(id: Long) {
        val caller = uiState.value.currentUser ?: return
        viewModelScope.launch {
            repository.adminDeleteTaxonomy(caller, id)
        }
    }

    fun adminApproveOrder(orderId: String) {
        val caller = uiState.value.currentUser ?: return
        viewModelScope.launch {
            val result = repository.adminVerifyOrderAndUnlock(caller, orderId)
            localState.update { ctrl ->
                result.fold(
                    onSuccess = { ctrl.copy(bannerMessage = "Order $orderId verified & books unlocked for student!") },
                    onFailure = { ctrl.copy(errorMessage = it.message) }
                )
            }
        }
    }

    fun adminRejectOrder(orderId: String, reason: String) {
        val caller = uiState.value.currentUser ?: return
        viewModelScope.launch {
            val result = repository.adminRejectOrder(caller, orderId, reason)
            localState.update { ctrl ->
                result.fold(
                    onSuccess = { ctrl.copy(bannerMessage = "Order $orderId marked as rejected.") },
                    onFailure = { ctrl.copy(errorMessage = it.message) }
                )
            }
        }
    }

    private data class CoreDataBundle(
        val user: UserEntity?,
        val books: List<BookEntity>,
        val taxonomy: List<AcademicTaxonomyEntity>,
        val cartBookIds: Set<String>,
        val purchasedBookIds: Set<String>
    )

    private data class ReaderOrdersBundle(
        val userOrders: List<OrderEntity>,
        val progressMap: Map<String, ReadingProgressEntity>,
        val bookmarks: List<BookmarkEntity>,
        val readerSettings: ReaderSettings,
        val appThemeMode: AppThemeMode
    )

    private data class AdminBundle(
        val allOrders: List<OrderEntity>,
        val allStudents: List<UserEntity>,
        val purchasedCountsByStudent: Map<String, Int>
    )

    companion object {
        fun factory(repository: PolyBookRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return PolyBookViewModel(repository) as T
                }
            }
    }
}
