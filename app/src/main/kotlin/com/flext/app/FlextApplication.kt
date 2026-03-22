package com.flext.app

import android.app.Application
import com.flext.app.di.AppContainer

class FlextApplication : Application() {
    lateinit var appContainer: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        appContainer = AppContainer.create()
    }
}
