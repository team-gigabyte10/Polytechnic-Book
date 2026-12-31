package com.example.data.local

import android.content.Context
import com.example.data.local.entity.AcademicTaxonomyEntity
import com.example.data.local.entity.BookEntity
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import java.io.IOException
import java.util.concurrent.ConcurrentHashMap

data class BookMarksDto(
    val theoryContinuous: Int = 0,
    val theoryFinal: Int = 0,
    val practicalContinuous: Int = 0,
    val practicalFinal: Int = 0,
    val total: Int = 0
)

data class BookChapterDto(
    val id: String = "",
    val order: Int = 0,
    val file: String = "",
    val titleBn: String = "",
    val titleEn: String = "",
    val isFreePreview: Boolean = false,
    val status: String = "published",
    val figures: List<String> = emptyList()
)

data class BookManifestDto(
    val bookId: String = "",
    val subjectCode: String = "",
    val titleBn: String = "",
    val titleEn: String = "",
    val curriculum: String = "BTEB Probidhan-2022",
    val department: String = "Engineering",
    val technology: String = "Computer Science & Technology",
    val applicableTechnologies: List<String> = emptyList(),
    val semester: String = "",
    val applicableSemesters: List<String> = emptyList(),
    val author: String = "PolyBook Academic Editorial Board",
    val priceBdt: Int = 180,
    val pageCount: Int = 280,
    val rating: Float = 4.9f,
    val coverResKey: String = "electrical",
    val isFeatured: Boolean = true,
    val description: String = "",
    val credit: Int = 4,
    val theoryHoursPerWeek: Int = 3,
    val practicalHoursPerWeek: Int = 3,
    val marks: BookMarksDto? = null,
    val language: String = "bn-BD",
    val figureFormat: String = "svg",
    val fullBookFile: String = "",
    val version: String = "1.0.0",
    val chapters: List<BookChapterDto> = emptyList()
)

object AssetBookLoader {
    private const val ASSETS_BOOKS_DIR = "books"
    const val ASSET_URI_PREFIX = "asset://books/"

    private val moshi: Moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val manifestAdapter = moshi.adapter(BookManifestDto::class.java)
    private val markdownCache = ConcurrentHashMap<String, String>()

    fun previewMarker(folderName: String): String = "$ASSET_URI_PREFIX$folderName/preview"

    fun fullMarker(folderName: String): String = "$ASSET_URI_PREFIX$folderName/full"

    fun isAssetMarker(rawMarkdown: String): Boolean = rawMarkdown.startsWith(ASSET_URI_PREFIX)

    fun loadManifests(context: Context): List<Pair<String, BookManifestDto>> {
        val folders = try {
            context.assets.list(ASSETS_BOOKS_DIR)?.sorted().orEmpty()
        } catch (_: IOException) {
            emptyList()
        }
        return folders.mapNotNull { folder ->
            val manifest = readManifest(context, folder) ?: return@mapNotNull null
            folder to manifest
        }
    }

    fun loadBundledBooks(context: Context): List<BookEntity> {
        val baseTime = System.currentTimeMillis()
        return loadManifests(context).mapIndexed { index, (folder, manifest) ->
            val primaryTech = manifest.technology.ifBlank {
                manifest.applicableTechnologies.firstOrNull() ?: "Computer Science & Technology"
            }
            val primarySem = manifest.semester.ifBlank {
                manifest.applicableSemesters.firstOrNull() ?: "3rd Semester"
            }
            val displayTitle = when {
                manifest.titleBn.isNotBlank() && manifest.titleEn.isNotBlank() ->
                    "${manifest.titleBn} (${manifest.titleEn})"
                manifest.titleBn.isNotBlank() -> manifest.titleBn
                else -> manifest.titleEn.ifBlank { folder }
            }
            val fallbackDescription = buildString {
                append(manifest.curriculum)
                append(" — ")
                append(displayTitle)
                append(" (Code: ")
                append(manifest.subjectCode)
                append("). Includes ")
                append(manifest.chapters.count { it.status.equals("published", ignoreCase = true) })
                append(" published sections with vector SVG diagrams.")
            }

            BookEntity(
                id = "book_${manifest.subjectCode.ifBlank { folder }}",
                title = displayTitle,
                subjectCode = manifest.subjectCode.ifBlank { folder },
                subjectName = manifest.titleEn.ifBlank { manifest.titleBn.ifBlank { folder } },
                department = manifest.department.ifBlank { "Engineering" },
                technology = primaryTech,
                semester = primarySem,
                author = manifest.author.ifBlank { "PolyBook Academic Editorial Board" },
                priceBdt = manifest.priceBdt,
                description = manifest.description.ifBlank { fallbackDescription },
                coverResKey = manifest.coverResKey.ifBlank { "electrical" },
                previewMarkdown = previewMarker(folder),
                fullMarkdown = fullMarker(folder),
                pageCount = manifest.pageCount.coerceAtLeast(1),
                rating = manifest.rating,
                isFeatured = manifest.isFeatured,
                publishedAt = baseTime + 10_000L - index
            )
        }
    }

    fun loadBundledTaxonomy(context: Context): List<AcademicTaxonomyEntity> {
        val entries = mutableListOf<AcademicTaxonomyEntity>()
        loadManifests(context).forEach { (_, manifest) ->
            val primaryTech = manifest.technology.ifBlank {
                manifest.applicableTechnologies.firstOrNull() ?: "Computer Science & Technology"
            }
            val primarySem = manifest.semester.ifBlank {
                manifest.applicableSemesters.firstOrNull() ?: "3rd Semester"
            }
            entries.add(
                AcademicTaxonomyEntity(
                    department = manifest.department.ifBlank { "Engineering" },
                    technology = primaryTech,
                    semester = primarySem,
                    subjectCode = manifest.subjectCode,
                    subjectName = manifest.titleEn.ifBlank { manifest.titleBn }
                )
            )
        }
        return entries
    }

    fun resolveMarkdown(context: Context, rawMarkdown: String): String {
        if (!isAssetMarker(rawMarkdown)) return rawMarkdown
        markdownCache[rawMarkdown]?.let { return it }

        val remainder = rawMarkdown.removePrefix(ASSET_URI_PREFIX)
        val parts = remainder.split("/")
        if (parts.size < 2) return rawMarkdown

        val folder = parts[0]
        val mode = parts[1]
        val manifest = readManifest(context, folder) ?: return "# Book content unavailable\n\nCould not load `$folder/book.json`."

        val publishedChapters = manifest.chapters
            .filter { it.status.equals("published", ignoreCase = true) }
            .sortedBy { it.order }

        val selectedChapters = if (mode.equals("preview", ignoreCase = true)) {
            publishedChapters.filter { it.isFreePreview }.ifEmpty { publishedChapters.take(2) }
        } else {
            publishedChapters
        }

        val figureAssetBase = "file:///android_asset/$ASSETS_BOOKS_DIR/$folder/figures/"
        val assembled = selectedChapters.mapNotNull { chapter ->
            readAssetText(context, "$ASSETS_BOOKS_DIR/$folder/${chapter.file}")
                ?.let { rewriteRelativeAssetLinks(it, figureAssetBase) }
        }.joinToString(separator = "\n\n---\n\n")

        val resolved = assembled.ifBlank {
            "# ${manifest.titleBn.ifBlank { manifest.titleEn }}\n\nContent is being prepared."
        }
        markdownCache[rawMarkdown] = resolved
        return resolved
    }

    private fun readManifest(context: Context, folder: String): BookManifestDto? {
        val json = readAssetText(context, "$ASSETS_BOOKS_DIR/$folder/book.json") ?: return null
        return try {
            manifestAdapter.fromJson(json)
        } catch (_: Exception) {
            null
        }
    }

    private fun readAssetText(context: Context, assetPath: String): String? {
        return try {
            context.assets.open(assetPath).bufferedReader(Charsets.UTF_8).use { it.readText() }
        } catch (_: IOException) {
            null
        }
    }

    private fun rewriteRelativeAssetLinks(markdown: String, figureAssetBase: String): String {
        return markdown
            .replace("](../figures/", "]($figureAssetBase")
            .replace("](./figures/", "]($figureAssetBase")
            .replace("](figures/", "]($figureAssetBase")
    }
}
