package com.example.lostfound.ui

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class LostFoundApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        // Initialize any application-level components here
    }
}