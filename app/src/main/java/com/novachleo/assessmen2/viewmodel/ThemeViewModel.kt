package com.novachleo.assessmen2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.novachleo.assessmen2.data.datastore.ThemePreference
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ThemeViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val pref =
        ThemePreference(application)

    val isDarkMode =
        pref.getTheme.stateIn(
            scope = viewModelScope,
            started =
                SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )
    val isGridMode =
        pref.getLayoutMode.stateIn(
            scope = viewModelScope,
            started =
                SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )
    fun saveTheme(
        isDark: Boolean
    ) {

        viewModelScope.launch {

            pref.saveTheme(isDark)
        }
    }
    fun saveLayoutMode(
        isGrid: Boolean
    ) {

        viewModelScope.launch {

            pref.saveLayoutMode(isGrid)
        }
    }
}