package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.local.dao.CatalogDao
import com.example.data.local.dao.CommerceDao
import com.example.data.local.dao.ReaderDao
import com.example.data.local.dao.UserDao
import com.example.data.local.entity.AcademicTaxonomyEntity
import com.example.data.local.entity.BookEntity
import com.example.data.local.entity.BookmarkEntity
import com.example.data.local.entity.OrderEntity
import com.example.data.local.entity.PurchasedBookEntity
import com.example.data.local.entity.ReadingProgressEntity
import com.example.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
        AcademicTaxonomyEntity::class,
        BookEntity::class,
        OrderEntity::class,
        PurchasedBookEntity::class,
        ReadingProgressEntity::class,
        BookmarkEntity::class
    ],
    version = 2,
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

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("DROP TABLE IF EXISTS cart_items")
            }
        }

        fun getInstance(context: Context): PolyBookDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PolyBookDatabase::class.java,
                    "polybook_local_db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
