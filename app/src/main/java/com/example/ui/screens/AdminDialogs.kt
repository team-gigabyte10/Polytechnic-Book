package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import com.example.ui.theme.MonoFontFamily
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.local.AssetBookLoader
import com.example.data.local.PolyBookSeedData
import com.example.data.local.entity.AcademicTaxonomyEntity
import com.example.data.local.entity.BookEntity
import java.util.UUID

@Composable
fun AdminBookEditorDialog(
    initialBook: BookEntity?,
    taxonomy: List<AcademicTaxonomyEntity>,
    onDismiss: () -> Unit,
    onSave: (BookEntity) -> Unit
) {
    val context = LocalContext.current
    var title by remember { mutableStateOf(initialBook?.title ?: "") }
    var subjectCode by remember { mutableStateOf(initialBook?.subjectCode ?: "28545") }
    var subjectName by remember { mutableStateOf(initialBook?.subjectName ?: "") }
    var department by remember { mutableStateOf(initialBook?.department ?: "Engineering") }
    var technology by remember { mutableStateOf(initialBook?.technology ?: "Computer Science & Technology") }
    var semester by remember { mutableStateOf(initialBook?.semester ?: "4th Semester") }
    var author by remember { mutableStateOf(initialBook?.author ?: "") }
    var priceText by remember { mutableStateOf((initialBook?.priceBdt ?: 180).toString()) }
    var description by remember { mutableStateOf(initialBook?.description ?: "") }
    var coverResKey by remember { mutableStateOf(initialBook?.coverResKey ?: "computer") }
    var coverImageUri by remember { mutableStateOf(initialBook?.coverImageUri ?: "") }
    var fullMarkdown by remember {
        mutableStateOf(
            initialBook?.fullMarkdown ?: """
# Chapter 1: Introduction

Write your academic Polytechnic chapter here in **Markdown**.

${'$'}${'$'} P = V \times I ${'$'}${'$'}

```diagram
[Input] ---> [Processor] ---> [Output]
```
            """.trimIndent()
        )
    }

    val coverPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            coverImageUri = uri.toString()
        }
    }

    val markdownPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
            }.getOrNull()?.takeIf { it.isNotBlank() }?.let { content ->
                fullMarkdown = content
            }
        }
    }

    val departments = remember(taxonomy) {
        taxonomy.map { it.department }.distinct().ifEmpty { listOf("Engineering", "Textile & Apparel") }
    }
    val technologies = remember(taxonomy) {
        taxonomy.map { it.technology }.distinct().ifEmpty {
            listOf("Computer Science & Technology", "Electrical Technology", "Civil Technology", "Mechanical Technology")
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialBook == null) "Publish Markdown Book" else "Edit Book") },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Book Title") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = subjectCode,
                        onValueChange = { subjectCode = it },
                        label = { Text("Code") },
                        singleLine = true,
                        modifier = Modifier.weight(0.9f)
                    )
                    OutlinedTextField(
                        value = priceText,
                        onValueChange = { priceText = it.filter { ch -> ch.isDigit() } },
                        label = { Text("Price (৳)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
                OutlinedTextField(
                    value = subjectName,
                    onValueChange = { subjectName = it },
                    label = { Text("Subject Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = author,
                    onValueChange = { author = it },
                    label = { Text("Author / Instructor") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                AcademicDropdownField("Department", department, departments, onSelect = { department = it })
                AcademicDropdownField("Technology", technology, technologies, onSelect = { technology = it })
                AcademicDropdownField("Semester", semester, PolyBookSeedData.semesters, onSelect = { semester = it })
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Book Description") },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )

                Text("Cover Artwork", style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("computer", "electrical", "civil").forEach { key ->
                        FilterChip(
                            selected = coverResKey == key && coverImageUri.isBlank(),
                            onClick = {
                                coverResKey = key
                                coverImageUri = ""
                            },
                            label = { Text(key.replaceFirstChar { it.uppercase() }) }
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = {
                            coverPickerLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.Image, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (coverImageUri.isNotBlank()) "Cover Picked" else "Pick Cover")
                    }
                    OutlinedButton(
                        onClick = { markdownPickerLauncher.launch(arrayOf("text/markdown", "text/plain", "*/*")) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.FileUpload, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Import .md")
                    }
                }

                OutlinedTextField(
                    value = fullMarkdown,
                    onValueChange = { fullMarkdown = it },
                    label = { Text("Markdown Content (.md)") },
                    textStyle = TextStyle(fontFamily = MonoFontFamily, fontSize = 13.sp),
                    shape = RoundedCornerShape(14.dp),
                    minLines = 6,
                    maxLines = 10,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val previewLines = if (AssetBookLoader.isAssetMarker(fullMarkdown)) {
                        initialBook?.previewMarkdown?.takeIf { AssetBookLoader.isAssetMarker(it) }
                            ?: fullMarkdown.replace("/full", "/preview")
                    } else {
                        fullMarkdown.lines().take(12).joinToString("\n")
                    }
                    val book = BookEntity(
                        id = initialBook?.id ?: "book_${UUID.randomUUID().toString().take(8)}",
                        title = title.trim(),
                        subjectCode = subjectCode.trim(),
                        subjectName = subjectName.trim().ifBlank { title.trim() },
                        department = department,
                        technology = technology,
                        semester = semester,
                        author = author.trim().ifBlank { "PolyBook Academic Faculty" },
                        priceBdt = priceText.toIntOrNull() ?: 150,
                        description = description.trim().ifBlank { "Polytechnic academic Markdown edition." },
                        coverResKey = coverResKey,
                        coverImageUri = coverImageUri,
                        previewMarkdown = previewLines,
                        fullMarkdown = fullMarkdown,
                        pageCount = initialBook?.pageCount ?: 180,
                        rating = initialBook?.rating ?: 4.8f,
                        isFeatured = initialBook?.isFeatured ?: false
                    )
                    onSave(book)
                }
            ) {
                Text("Save Book")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
fun AdminTaxonomyEditorDialog(
    onDismiss: () -> Unit,
    onSave: (department: String, technology: String, semester: String, subjectCode: String, subjectName: String) -> Unit
) {
    var department by remember { mutableStateOf("Engineering") }
    var technology by remember { mutableStateOf("Computer Science & Technology") }
    var semester by remember { mutableStateOf("4th Semester") }
    var subjectCode by remember { mutableStateOf("") }
    var subjectName by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Academic Subject") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = department,
                    onValueChange = { department = it },
                    label = { Text("Department") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = technology,
                    onValueChange = { technology = it },
                    label = { Text("Technology") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                AcademicDropdownField("Semester", semester, PolyBookSeedData.semesters, onSelect = { semester = it })
                OutlinedTextField(
                    value = subjectCode,
                    onValueChange = { subjectCode = it },
                    label = { Text("Subject Code (e.g. 28571)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = subjectName,
                    onValueChange = { subjectName = it },
                    label = { Text("Subject Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(department, technology, semester, subjectCode, subjectName) }
            ) {
                Text("Add Entry")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
