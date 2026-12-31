package com.example.data.repository

import android.content.Context
import com.example.data.local.AssetBookLoader
import com.example.data.local.PasswordHasher
import com.example.data.local.PolyBookDatabase
import com.example.data.local.PolyBookSeedData
import com.example.data.local.UserPreferencesStore
import com.example.data.local.entity.AcademicTaxonomyEntity
import com.example.data.local.entity.BookEntity
import com.example.data.local.entity.BookmarkEntity
import com.example.data.local.entity.OrderEntity
import com.example.data.local.entity.PurchasedBookEntity
import com.example.data.local.entity.ReadingProgressEntity
import com.example.data.local.entity.UserEntity
import com.example.data.remote.PaymentVerificationService
import com.example.domain.model.AppThemeMode
import com.example.domain.model.CheckoutRequest
import com.example.domain.model.OrderStatus
import com.example.domain.model.ReaderSettings
import com.example.domain.model.ReaderTheme
import com.example.domain.model.UserRole
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.withContext
import java.util.UUID

class PolyBookRepository(
    private val db: PolyBookDatabase,
    private val prefs: UserPreferencesStore,
    private val paymentService: PaymentVerificationService,
    private val appContext: Context? = null
) {
    private val userDao = db.userDao()
    private val catalogDao = db.catalogDao()
    private val commerceDao = db.commerceDao()
    private val readerDao = db.readerDao()

    val activeUserIdFlow: Flow<String?> = prefs.activeUserIdFlow
    val readerSettingsFlow: Flow<ReaderSettings> = prefs.readerSettingsFlow
    val appThemeModeFlow: Flow<AppThemeMode> = prefs.appThemeModeFlow

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val currentUserFlow: Flow<UserEntity?> = activeUserIdFlow.flatMapLatest { uid ->
        if (uid.isNullOrBlank()) flowOf(null) else userDao.observeUserById(uid)
    }

    val allBooksFlow: Flow<List<BookEntity>> = catalogDao.observeAllBooks()
    val allTaxonomyFlow: Flow<List<AcademicTaxonomyEntity>> = catalogDao.observeAllTaxonomy()
    val allOrdersFlow: Flow<List<OrderEntity>> = commerceDao.observeAllOrders()
    val allStudentsFlow: Flow<List<UserEntity>> = userDao.observeAllStudents()
    val allPurchasedBooksFlow: Flow<List<PurchasedBookEntity>> = commerceDao.observeAllPurchasedBooks()

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val purchasedBooksFlow: Flow<List<PurchasedBookEntity>> = activeUserIdFlow.flatMapLatest { uid ->
        if (uid.isNullOrBlank()) flowOf(emptyList()) else commerceDao.observePurchasedBooks(uid)
    }

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val userOrdersFlow: Flow<List<OrderEntity>> = activeUserIdFlow.flatMapLatest { uid ->
        if (uid.isNullOrBlank()) flowOf(emptyList()) else commerceDao.observeOrdersForUser(uid)
    }

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val readingProgressFlow: Flow<List<ReadingProgressEntity>> = activeUserIdFlow.flatMapLatest { uid ->
        if (uid.isNullOrBlank()) flowOf(emptyList()) else readerDao.observeProgressForUser(uid)
    }

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val bookmarksFlow: Flow<List<BookmarkEntity>> = activeUserIdFlow.flatMapLatest { uid ->
        if (uid.isNullOrBlank()) flowOf(emptyList()) else readerDao.observeBookmarksForUser(uid)
    }

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        if (catalogDao.countTaxonomy() == 0) {
            catalogDao.insertTaxonomyIgnore(PolyBookSeedData.seedTaxonomy())
        }
        if (catalogDao.countBooks() == 0) {
            catalogDao.insertBooksIgnore(PolyBookSeedData.seedBooks())
        }
        syncBundledAssetBooks()
        if (userDao.countUsers() == 0) {
            userDao.insertUsersIgnore(PolyBookSeedData.seedUsers())
            commerceDao.insertOrdersIgnore(PolyBookSeedData.seedOrders())
            commerceDao.insertPurchasedBooks(PolyBookSeedData.seedPurchasedBooks())
            PolyBookSeedData.seedReadingProgress().forEach { readerDao.upsertProgress(it) }
        }
    }

    private suspend fun syncBundledAssetBooks() {
        val context = appContext ?: return
        val (bundledBooks, bundledTaxonomy) = withContext(Dispatchers.IO) {
            AssetBookLoader.loadBundledBooks(context) to AssetBookLoader.loadBundledTaxonomy(context)
        }
        bundledTaxonomy.forEach { entry ->
            if (catalogDao.countTaxonomyEntry(entry.subjectCode, entry.technology) == 0) {
                catalogDao.insertTaxonomy(entry)
            }
        }
        bundledBooks.forEach { book ->
            val existing = catalogDao.getBookById(book.id)
            if (existing == null || AssetBookLoader.isAssetMarker(existing.fullMarkdown)) {
                catalogDao.upsertBook(
                    if (existing != null) book.copy(priceBdt = existing.priceBdt) else book
                )
            }
        }
    }

    suspend fun signIn(email: String, password: String): Result<UserEntity> {
        val normalizedEmail = email.trim().lowercase()
        if (normalizedEmail.isBlank() || password.isBlank()) {
            return Result.failure(IllegalArgumentException("Email and password are required."))
        }
        val user = userDao.getUserByEmail(normalizedEmail)
            ?: return Result.failure(IllegalArgumentException("No account found for $normalizedEmail."))
        val valid = PasswordHasher.verifyPassword(password, user.passwordSalt, user.passwordHash)
        if (!valid) {
            return Result.failure(IllegalArgumentException("Incorrect password. Please try again."))
        }
        prefs.setActiveUserId(user.id)
        return Result.success(user)
    }

    suspend fun quickDemoLogin(role: UserRole): Result<UserEntity> {
        ensureSeeded()
        val email = if (role == UserRole.ADMIN) "admin@polybook.edu.bd" else "student@polybook.edu.bd"
        val user = userDao.getUserByEmail(email)
            ?: return Result.failure(IllegalStateException("Demo profile unavailable."))
        prefs.setActiveUserId(user.id)
        return Result.success(user)
    }

    suspend fun signUpStudent(
        fullName: String,
        email: String,
        password: String,
        polytechnicName: String,
        department: String,
        technology: String,
        semester: String
    ): Result<UserEntity> {
        val cleanName = fullName.trim()
        val cleanEmail = email.trim().lowercase()
        if (cleanName.length < 2) {
            return Result.failure(IllegalArgumentException("Please enter your full name."))
        }
        if (!cleanEmail.contains("@") || !cleanEmail.contains(".")) {
            return Result.failure(IllegalArgumentException("Please enter a valid email address."))
        }
        if (password.length < 6) {
            return Result.failure(IllegalArgumentException("Password must be at least 6 characters."))
        }
        if (userDao.getUserByEmail(cleanEmail) != null) {
            return Result.failure(IllegalArgumentException("An account with this email already exists."))
        }

        val salt = PasswordHasher.generateSalt()
        val hash = PasswordHasher.hashPassword(password, salt)
        val entity = UserEntity(
            id = "stu_${UUID.randomUUID().toString().take(8)}",
            fullName = cleanName,
            email = cleanEmail,
            passwordHash = hash,
            passwordSalt = salt,
            role = UserRole.STUDENT.name,
            polytechnicName = polytechnicName.ifBlank { "Dhaka Polytechnic Institute" },
            department = department.ifBlank { "Engineering" },
            technology = technology.ifBlank { "Computer Science & Technology" },
            semester = semester.ifBlank { "4th Semester" }
        )
        userDao.insertUser(entity)
        prefs.setActiveUserId(entity.id)
        return Result.success(entity)
    }

    suspend fun updateStudentProfile(
        userId: String,
        fullName: String,
        polytechnicName: String,
        department: String,
        technology: String,
        semester: String
    ): Result<Unit> {
        val existing = userDao.getUserById(userId)
            ?: return Result.failure(IllegalStateException("User profile not found."))
        val updated = existing.copy(
            fullName = fullName.trim().ifBlank { existing.fullName },
            polytechnicName = polytechnicName.trim().ifBlank { existing.polytechnicName },
            department = department.trim().ifBlank { existing.department },
            technology = technology.trim().ifBlank { existing.technology },
            semester = semester.trim().ifBlank { existing.semester }
        )
        userDao.updateUser(updated)
        return Result.success(Unit)
    }

    suspend fun signOut() {
        prefs.setActiveUserId(null)
    }

    suspend fun purchaseBook(
        user: UserEntity,
        book: BookEntity,
        request: CheckoutRequest
    ): Result<OrderEntity> {
        val outcome = paymentService.processPayment(request).getOrElse { error ->
            return Result.failure(error)
        }

        val now = System.currentTimeMillis()
        val orderId = "ORD-${(100000..999999).random()}"
        val order = OrderEntity(
            id = orderId,
            userId = user.id,
            studentName = user.fullName,
            studentEmail = user.email,
            totalAmountBdt = book.priceBdt,
            gateway = request.gateway.name,
            paymentMode = request.paymentMode.name,
            senderPhone = request.senderPhone.replace("-", "").replace(" ", "").trim(),
            transactionId = outcome.normalizedTrxId,
            status = outcome.status.name,
            bookIdsCsv = book.id,
            bookTitlesSummary = book.title,
            createdAt = now,
            verifiedAt = if (outcome.status == OrderStatus.VERIFIED) now else null
        )
        commerceDao.insertOrder(order)

        if (outcome.status == OrderStatus.VERIFIED) {
            commerceDao.insertPurchasedBooks(
                listOf(
                    PurchasedBookEntity(
                        userId = user.id,
                        bookId = book.id,
                        orderId = orderId,
                        unlockedAt = now
                    )
                )
            )
        }

        return Result.success(order)
    }

    // Reader Progress & Bookmarks
    suspend fun saveReadingProgress(userId: String, bookId: String, scrollIndex: Int, progressPercent: Int) {
        readerDao.upsertProgress(
            ReadingProgressEntity(
                userId = userId,
                bookId = bookId,
                scrollIndex = scrollIndex,
                progressPercent = progressPercent.coerceIn(0, 100),
                lastReadAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun addBookmark(
        userId: String,
        bookId: String,
        bookTitle: String,
        sectionTitle: String,
        scrollIndex: Int,
        note: String
    ) {
        readerDao.insertBookmark(
            BookmarkEntity(
                userId = userId,
                bookId = bookId,
                bookTitle = bookTitle,
                sectionTitle = sectionTitle.trim().ifBlank { "Saved Section" },
                scrollIndex = scrollIndex,
                note = note.trim()
            )
        )
    }

    suspend fun deleteBookmark(userId: String, bookmarkId: Long) {
        readerDao.deleteBookmark(bookmarkId, userId)
    }

    suspend fun updateReaderFontSize(sizeSp: Int) = prefs.updateReaderFontSize(sizeSp)

    suspend fun updateReaderTheme(theme: ReaderTheme) = prefs.updateReaderTheme(theme)

    suspend fun updateAppThemeMode(mode: AppThemeMode) = prefs.updateAppThemeMode(mode)

    // Admin Operations (role-checked)
    suspend fun adminUpsertBook(caller: UserEntity, book: BookEntity): Result<Unit> {
        if (caller.role != UserRole.ADMIN.name) {
            return Result.failure(SecurityException("Admin privileges required."))
        }
        if (book.title.isBlank() || book.subjectCode.isBlank()) {
            return Result.failure(IllegalArgumentException("Book title and subject code are required."))
        }
        if (book.priceBdt < 0) {
            return Result.failure(IllegalArgumentException("Price must be a valid non-negative BDT amount."))
        }
        catalogDao.upsertBook(book)
        return Result.success(Unit)
    }

    suspend fun adminUpdateBookPrice(caller: UserEntity, bookId: String, newPriceBdt: Int): Result<Unit> {
        if (caller.role != UserRole.ADMIN.name) {
            return Result.failure(SecurityException("Admin privileges required."))
        }
        if (newPriceBdt < 0) {
            return Result.failure(IllegalArgumentException("Price cannot be negative."))
        }
        catalogDao.updateBookPrice(bookId, newPriceBdt)
        return Result.success(Unit)
    }

    suspend fun adminDeleteBook(caller: UserEntity, bookId: String): Result<Unit> {
        if (caller.role != UserRole.ADMIN.name) {
            return Result.failure(SecurityException("Admin privileges required."))
        }
        catalogDao.deleteBookById(bookId)
        return Result.success(Unit)
    }

    suspend fun adminAddTaxonomy(caller: UserEntity, entry: AcademicTaxonomyEntity): Result<Unit> {
        if (caller.role != UserRole.ADMIN.name) {
            return Result.failure(SecurityException("Admin privileges required."))
        }
        if (entry.department.isBlank() || entry.technology.isBlank() || entry.subjectName.isBlank()) {
            return Result.failure(IllegalArgumentException("Department, technology, and subject name are required."))
        }
        catalogDao.insertTaxonomy(entry)
        return Result.success(Unit)
    }

    suspend fun adminDeleteTaxonomy(caller: UserEntity, id: Long): Result<Unit> {
        if (caller.role != UserRole.ADMIN.name) {
            return Result.failure(SecurityException("Admin privileges required."))
        }
        catalogDao.deleteTaxonomyById(id)
        return Result.success(Unit)
    }

    suspend fun adminVerifyOrderAndUnlock(caller: UserEntity, orderId: String): Result<Unit> {
        if (caller.role != UserRole.ADMIN.name) {
            return Result.failure(SecurityException("Admin privileges required."))
        }
        val order = commerceDao.getOrderById(orderId)
            ?: return Result.failure(IllegalArgumentException("Order not found."))
        val now = System.currentTimeMillis()
        commerceDao.updateOrderStatus(
            orderId = orderId,
            status = OrderStatus.VERIFIED.name,
            verifiedAt = now,
            note = ""
        )
        val bookIds = order.bookIdsCsv.split(",").map { it.trim() }.filter { it.isNotBlank() }
        val entitlements = bookIds.map { bookId ->
            PurchasedBookEntity(
                userId = order.userId,
                bookId = bookId,
                orderId = order.id,
                unlockedAt = now
            )
        }
        commerceDao.insertPurchasedBooks(entitlements)
        return Result.success(Unit)
    }

    suspend fun adminRejectOrder(caller: UserEntity, orderId: String, reason: String): Result<Unit> {
        if (caller.role != UserRole.ADMIN.name) {
            return Result.failure(SecurityException("Admin privileges required."))
        }
        commerceDao.updateOrderStatus(
            orderId = orderId,
            status = OrderStatus.REJECTED.name,
            verifiedAt = null,
            note = reason.trim().ifBlank { "Transaction ID could not be matched." }
        )
        return Result.success(Unit)
    }
}
