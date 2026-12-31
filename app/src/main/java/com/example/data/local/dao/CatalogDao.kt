package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.local.entity.AcademicTaxonomyEntity
import com.example.data.local.entity.BookEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CatalogDao {
    @Query("SELECT * FROM books ORDER BY isFeatured DESC, publishedAt DESC")
    fun observeAllBooks(): Flow<List<BookEntity>>

    @Query("SELECT * FROM books WHERE id = :bookId LIMIT 1")
    fun observeBookById(bookId: String): Flow<BookEntity?>

    @Query("SELECT * FROM books WHERE id = :bookId LIMIT 1")
    suspend fun getBookById(bookId: String): BookEntity?

    @Query("SELECT COUNT(*) FROM books")
    suspend fun countBooks(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBook(book: BookEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBooksIgnore(books: List<BookEntity>)

    @Update
    suspend fun updateBook(book: BookEntity)

    @Query("UPDATE books SET priceBdt = :newPrice WHERE id = :bookId")
    suspend fun updateBookPrice(bookId: String, newPrice: Int)

    @Query("DELETE FROM books WHERE id = :bookId")
    suspend fun deleteBookById(bookId: String)

    @Query("SELECT * FROM academic_taxonomy ORDER BY department, technology, semester, subjectCode")
    fun observeAllTaxonomy(): Flow<List<AcademicTaxonomyEntity>>

    @Query("SELECT COUNT(*) FROM academic_taxonomy")
    suspend fun countTaxonomy(): Int

    @Query("SELECT COUNT(*) FROM academic_taxonomy WHERE subjectCode = :subjectCode AND technology = :technology")
    suspend fun countTaxonomyEntry(subjectCode: String, technology: String): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTaxonomy(entry: AcademicTaxonomyEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTaxonomyIgnore(entries: List<AcademicTaxonomyEntity>)

    @Query("DELETE FROM academic_taxonomy WHERE id = :id")
    suspend fun deleteTaxonomyById(id: Long)
}
