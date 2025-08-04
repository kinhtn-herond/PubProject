package com.xt.baseproject.di.initializer

import android.app.Application
import com.google.firebase.FirebaseApp
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.xt.baseproject.BuildConfig
import javax.inject.Inject

/**
 * Initializes all Firebase services.
 */
class FirebaseInitializer @Inject constructor() : AppInitializer {

    override fun init(application: Application) {
//        // Initialize the default Firebase app instance.
//        FirebaseApp.initializeApp(application)
//        // Enable/disable Crashlytics collection based on the build type.
//        FirebaseCrashlytics.getInstance().isCrashlyticsCollectionEnabled = !BuildConfig.DEBUG
    }
}
