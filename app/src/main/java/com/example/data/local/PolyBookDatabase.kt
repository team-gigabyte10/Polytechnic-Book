package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.local.dao.CatalogDao
import com.example.data.local.dao.CommerceDao
import com.example.data.local.dao.ReaderDao
import com.example.data.local.dao.UserDao
import com.example.data.local.entity.AcademicTaxonomyEntity
import com.example.data.local.entity.BookEntity
import com.example.data.local.entity.BookmarkEntity
import com.example.data.local.entity.CartItemEntity
import com.example.data.local.entity.OrderEntity
import com.example.data.local.entity.PurchasedBookEntity
import com.example.data.local.entity.ReadingProgressEntity
import com.example.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
        AcademicTaxonomyEntity::class,
        BookEntity::class,
        CartItemEntity::class,
        OrderEntity::class,
        PurchasedBookEntity::class,
        ReadingProgressEntity::class,
        BookmarkEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class PolyBookDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun catalogDao(): CatalogDao
    abstract fun commerceDao(): CommerceDao
    abstract fun readerDao(): ReaderDao

    companion object {
        @Volatile
        private var INSTANCE: PolyBookDatabase? = null

        fun getInstance(context: Context): PolyBookDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PolyBookDatabase::class.java,
                    "polybook_local_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
