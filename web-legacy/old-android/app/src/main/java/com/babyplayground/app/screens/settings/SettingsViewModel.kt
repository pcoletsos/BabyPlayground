package com.babyplayground.app.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.babyplayground.app.data.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(private val repository: SettingsRepository) : ViewModel() {

    val soundOn = repository.soundOn.stateIn(viewModelScope, SharingStarted.Eagerly, true)
    val highContrast = repository.highContrast.stateIn(viewModelScope, SharingStarted.Eagerly, false)
    val calmMode = repository.calmMode.stateIn(viewModelScope, SharingStarted.Eagerly, false)
    val speed = repository.speed.stateIn(viewModelScope, SharingStarted.Eagerly, 0.5f)

    fun setSoundOn(isOn: Boolean) = viewModelScope.launch { repository.setSoundOn(isOn) }
    fun setHighContrast(isOn: Boolean) = viewModelScope.launch { repository.setHighContrast(isOn) }
    fun setCalmMode(isOn: Boolean) = viewModelScope.launch { repository.setCalmMode(isOn) }
    fun setSpeed(value: Float) = viewModelScope.launch { repository.setSpeed(value) }
}

class SettingsViewModelFactory(private val repository: SettingsRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SettingsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SettingsViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
