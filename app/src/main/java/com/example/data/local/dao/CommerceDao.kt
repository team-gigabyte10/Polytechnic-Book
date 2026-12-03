package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entity.CartItemEntity
import com.example.data.local.entity.OrderEntity
import com.example.data.local.entity.PurchasedBookEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CommerceDao {
    @Query("SELECT * FROM cart_items WHERE userId = :userId ORDER BY addedAt DESC")
    fun observeCartItems(userId: String): Flow<List<CartItemEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addToCart(item: CartItemEntity)

    @Query("DELETE FROM cart_items WHERE userId = :userId AND bookId = :bookId")
    suspend fun removeFromCart(userId: String, bookId: String)

    @Query("DELETE FROM cart_items WHERE userId = :userId")
    suspend fun clearCart(userId: String)

    @Query("SELECT * FROM purchased_books WHERE userId = :userId ORDER BY unlockedAt DESC")
    fun observePurchasedBooks(userId: String): Flow<List<PurchasedBookEntity>>

    @Query("SELECT * FROM purchased_books")
    fun observeAllPurchasedBooks(): Flow<List<PurchasedBookEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPurchasedBooks(items: List<PurchasedBookEntity>)

    @Query("SELECT * FROM orders WHERE userId = :userId ORDER BY createdAt DESC")
    fun observeOrdersForUser(userId: String): Flow<List<OrderEntity>>

    @Query("SELECT * FROM orders ORDER BY createdAt DESC")
    fun observeAllOrders(): Flow<List<OrderEntity>>

    @Query("SELECT * FROM orders WHERE id = :orderId LIMIT 1")
    suspend fun getOrderById(orderId: String): OrderEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: OrderEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertOrdersIgnore(orders: List<OrderEntity>)

    @Query("UPDATE orders SET status = :status, verifiedAt = :verifiedAt, rejectionNote = :note WHERE id = :orderId")
    suspend fun updateOrderStatus(orderId: String, status: String, verifiedAt: Long?, note: String = "")
}
