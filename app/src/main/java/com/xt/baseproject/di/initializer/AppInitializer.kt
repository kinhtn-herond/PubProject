package com.xt.baseproject.di.initializer

import android.app.Application

/**
 * A contract for all components that need to be initialized at app startup.
 */
interface AppInitializer {
    fun init(application: Application)
}
