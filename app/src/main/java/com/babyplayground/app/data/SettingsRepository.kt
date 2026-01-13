package com.babyplayground.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsRepository(private val context: Context) {
    
    companion object {
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val HIGH_CONTRAST = booleanPreferencesKey("high_contrast")
        val CALM_MODE = booleanPreferencesKey("calm_mode")
        // Add more keys as needed
    }

    val soundEnabled: Flow<Boolean> = context.dataStore.data
        .map { preferences -> preferences[SOUND_ENABLED] ?: true }

    val highContrast: Flow<Boolean> = context.dataStore.data
        .map { preferences -> preferences[HIGH_CONTRAST] ?: false }

    val calmMode: Flow<Boolean> = context.dataStore.data
        .map { preferences -> preferences[CALM_MODE] ?: false }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[SOUND_ENABLED] = enabled
        }
    }

    suspend fun setHighContrast(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[HIGH_CONTRAST] = enabled
        }
    }

    suspend fun setCalmMode(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[CALM_MODE] = enabled
        }
    }
}
