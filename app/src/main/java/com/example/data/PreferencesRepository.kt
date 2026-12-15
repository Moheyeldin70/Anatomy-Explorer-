package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "coratlas_prefs")

data class UserPreferences(
    val language: AppLanguage = AppLanguage.DEVICE,
    val darkTheme: Boolean = true,
    val showLabels: Boolean = true
)

class PreferencesRepository(private val context: Context) {
    private val keyLanguage = stringPreferencesKey("language_code")
    private val keyDarkTheme = booleanPreferencesKey("dark_theme")
    private val keyShowLabels = booleanPreferencesKey("show_labels")

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val code = prefs[keyLanguage] ?: AppLanguage.DEVICE.code
        val lang = AppLanguage.entries.firstOrNull { it.code == code } ?: AppLanguage.DEVICE
        UserPreferences(
            language = lang,
            darkTheme = prefs[keyDarkTheme] ?: true,
            showLabels = prefs[keyShowLabels] ?: true
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { it[keyLanguage] = language.code }
    }

    suspend fun setDarkTheme(isDark: Boolean) {
        context.dataStore.edit { it[keyDarkTheme] = isDark }
    }

    suspend fun setShowLabels(show: Boolean) {
        context.dataStore.edit { it[keyShowLabels] = show }
    }
}
