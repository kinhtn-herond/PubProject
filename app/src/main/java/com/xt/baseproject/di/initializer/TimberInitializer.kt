package com.xt.baseproject.di.initializer

import android.app.Application
import com.xt.baseproject.BuildConfig
import timber.log.Timber
import javax.inject.Inject

/**
 * Initializes Timber for logging.
 */
class TimberInitializer @Inject constructor() : AppInitializer {

    override fun init(application: Application) {
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
            Timber.d("TimberInitializer: Debug tree planted.")
        }
    }
}
