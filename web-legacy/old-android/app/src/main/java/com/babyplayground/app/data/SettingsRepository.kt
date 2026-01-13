package com.babyplayground.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsRepository(context: Context) {

    private val dataStore = context.dataStore

    companion object {
        val SOUND_ON = booleanPreferencesKey("sound_on")
        val HIGH_CONTRAST = booleanPreferencesKey("high_contrast")
        val CALM_MODE = booleanPreferencesKey("calm_mode")
        val SPEED = floatPreferencesKey("speed")
    }

    val soundOn: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[SOUND_ON] ?: true
    }

    suspend fun setSoundOn(isOn: Boolean) {
        dataStore.edit { preferences ->
            preferences[SOUND_ON] = isOn
        }
    }

    val highContrast: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[HIGH_CONTRAST] ?: false
    }

    suspend fun setHighContrast(isOn: Boolean) {
        dataStore.edit { preferences ->
            preferences[HIGH_CONTRAST] = isOn
        }
    }

    val calmMode: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[CALM_MODE] ?: false
    }

    suspend fun setCalmMode(isOn: Boolean) {
        dataStore.edit { preferences ->
            preferences[CALM_MODE] = isOn
        }
    }

    val speed: Flow<Float> = dataStore.data.map { preferences ->
        preferences[SPEED] ?: 0.5f
    }

    suspend fun setSpeed(value: Float) {
        dataStore.edit { preferences ->
            preferences[SPEED] = value
        }
    }
}
