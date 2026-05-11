package com.dwialfa0010.ass1mobpro.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.core.stringPreferencesKey

private val Context.dataStore by preferencesDataStore("settings")

class ViewPreference(private val context: Context) {

    companion object {
        val SHOW_LIST_KEY = booleanPreferencesKey("show_list")
        val THEME_KEY = stringPreferencesKey("theme_key")
    }

    val showListFlow: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[SHOW_LIST_KEY] ?: true
    }

    val themeFlow: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[THEME_KEY] ?: "purple"
    }

    suspend fun saveViewMode(isList: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[SHOW_LIST_KEY] = isList
        }
    }

    suspend fun saveTheme(theme: String) {
        context.dataStore.edit { preferences ->
            preferences[THEME_KEY] = theme
        }
    }
}