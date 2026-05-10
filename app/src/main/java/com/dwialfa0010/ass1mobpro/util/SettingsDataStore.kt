package com.dwialfa0010.ass1mobpro.util

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "settings"
)

class SettingsDataStore(
    private val context: Context
) {

    companion object {

        private val SHOW_LIST_KEY =
            booleanPreferencesKey("show_list")
    }

    val layoutFlow: Flow<Boolean> = context.dataStore.data.map {

        it[SHOW_LIST_KEY] ?: true
    }

    suspend fun saveLayout(isList: Boolean) {

        context.dataStore.edit {

            it[SHOW_LIST_KEY] = isList
        }
    }
}