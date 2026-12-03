package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.ReaderSettings
import com.example.domain.model.ReaderTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.polyBookDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "polybook_prefs"
)

class UserPreferencesStore(private val context: Context) {

    private object Keys {
        val ACTIVE_USER_ID = stringPreferencesKey("active_user_id")
        val READER_FONT_SIZE = intPreferencesKey("reader_font_size")
        val READER_THEME = stringPreferencesKey("reader_theme")
    }

    val activeUserIdFlow: Flow<String?> = context.polyBookDataStore.data.map { prefs ->
        prefs[Keys.ACTIVE_USER_ID]?.takeIf { it.isNotBlank() }
    }

    val readerSettingsFlow: Flow<ReaderSettings> = context.polyBookDataStore.data.map { prefs ->
        val fontSize = (prefs[Keys.READER_FONT_SIZE] ?: 16).coerceIn(13, 24)
        val themeName = prefs[Keys.READER_THEME] ?: ReaderTheme.PAPER.name
        val theme = ReaderTheme.entries.firstOrNull { it.name == themeName } ?: ReaderTheme.PAPER
        ReaderSettings(fontSizeSp = fontSize, readerTheme = theme)
    }

    suspend fun setActiveUserId(userId: String?) {
        context.polyBookDataStore.edit { prefs ->
            if (userId.isNullOrBlank()) {
                prefs.remove(Keys.ACTIVE_USER_ID)
            } else {
                prefs[Keys.ACTIVE_USER_ID] = userId
            }
        }
    }

    suspend fun updateReaderFontSize(sizeSp: Int) {
        context.polyBookDataStore.edit { prefs ->
            prefs[Keys.READER_FONT_SIZE] = sizeSp.coerceIn(13, 24)
        }
    }

    suspend fun updateReaderTheme(theme: ReaderTheme) {
        context.polyBookDataStore.edit { prefs ->
            prefs[Keys.READER_THEME] = theme.name
        }
    }
}
