package com.babyplayground.app

import android.app.Application
import com.babyplayground.app.data.SettingsRepository

class BabyPlaygroundApplication : Application() {
    lateinit var settingsRepository: SettingsRepository

    override fun onCreate() {
        super.onCreate()
        settingsRepository = SettingsRepository(this)
    }
}
