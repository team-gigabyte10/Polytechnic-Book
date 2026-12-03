package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "users",
    indices = [Index(value = ["email"], unique = true)]
)
data class UserEntity(
    @PrimaryKey val id: String,
    val fullName: String,
    val email: String,
    val passwordHash: String,
    val passwordSalt: String,
    val role: String, // "STUDENT" or "ADMIN"
    val polytechnicName: String,
    val department: String,
    val technology: String,
    val semester: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "academic_taxonomy")
data class AcademicTaxonomyEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val department: String,
    val technology: String,
    val semester: String,
    val subjectCode: String,
    val subjectName: String
)

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val id: String,
    val title: String,
    val subjectCode: String,
    val subjectName: String,
    val department: String,
    val technology: String,
    val semester: String,
    val author: String,
    val priceBdt: Int,
    val description: String,
    val coverResKey: String, // "computer", "electrical", "civil"
    val coverImageUri: String = "",
    val previewMarkdown: String,
    val fullMarkdown: String,
    val pageCount: Int,
    val rating: Float = 4.8f,
    val isFeatured: Boolean = false,
    val publishedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "cart_items",
    primaryKeys = ["userId", "bookId"]
)
data class CartItemEntity(
    val userId: String,
    val bookId: String,
    val addedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val studentName: String,
    val studentEmail: String,
    val totalAmountBdt: Int,
    val gateway: String, // "BKASH", "NAGAD", "ROCKET"
    val paymentMode: String, // "GATEWAY_CHECKOUT", "SEND_MONEY"
    val senderPhone: String,
    val transactionId: String,
    val status: String, // "PENDING_VERIFICATION", "VERIFIED", "REJECTED"
    val bookIdsCsv: String,
    val bookTitlesSummary: String,
    val rejectionNote: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val verifiedAt: Long? = null
)

@Entity(
    tableName = "purchased_books",
    primaryKeys = ["userId", "bookId"]
)
data class PurchasedBookEntity(
    val userId: String,
    val bookId: String,
    val orderId: String,
    val unlockedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "reading_progress",
    primaryKeys = ["userId", "bookId"]
)
data class ReadingProgressEntity(
    val userId: String,
    val bookId: String,
    val scrollIndex: Int = 0,
    val progressPercent: Int = 0,
    val lastReadAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: String,
    val bookId: String,
    val bookTitle: String,
    val sectionTitle: String,
    val scrollIndex: Int,
    val note: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
