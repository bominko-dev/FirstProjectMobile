package com.example.firstprojectmobile

import android.app.Application
import com.example.firstprojectmobile.di.AppContainer

class CinemaBookApplication : Application() {

    lateinit var appContainer: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        appContainer = AppContainer()
    }
}
