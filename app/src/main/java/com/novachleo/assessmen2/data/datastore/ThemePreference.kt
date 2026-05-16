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
        val IS_GRID =
            booleanPreferencesKey("is_grid")
        val DARK_MODE =
            booleanPreferencesKey("dark_mode")
    }

    val getTheme: Flow<Boolean> =
        context.dataStore.data.map {

            it[DARK_MODE] ?: false
        }
    val getLayoutMode: Flow<Boolean> =
        context.dataStore.data.map {

            it[IS_GRID] ?: false
        }
    suspend fun saveTheme(
        isDarkMode: Boolean
    ) {

        context.dataStore.edit {

            it[DARK_MODE] = isDarkMode
        }
    }
    suspend fun saveLayoutMode(
        isGrid: Boolean
    ) {

        context.dataStore.edit {

            it[IS_GRID] = isGrid
        }
    }
}