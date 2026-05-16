package com.novachleo.assessmen2.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "theme_pref"
)

class ThemePreference(
    private val context: Context
) {

    companion object {

        val DARK_MODE =
            booleanPreferencesKey("dark_mode")
    }

    val getTheme: Flow<Boolean> =
        context.dataStore.data.map {

            it[DARK_MODE] ?: false
        }

    suspend fun saveTheme(
        isDarkMode: Boolean
    ) {

        context.dataStore.edit {

            it[DARK_MODE] = isDarkMode
        }
    }
}