package com.example.lab1


import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences


import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.io.IOException

class SettingsRepo(private val dataStore: DataStore<Preferences>) {

    private object PreferencesKeys {
        val CHECKBOX = booleanPreferencesKey("checkbox")
    }

    suspend fun getCheckbox() : Boolean{
        val pref = dataStore.data.first()
        return pref[PreferencesKeys.CHECKBOX] ?: false
    }

    suspend fun setCheckbox(value: Boolean) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.CHECKBOX] = value
        }
    }
}