package com.xt.baseproject.di.initializer

import android.app.Application
import com.xt.baseproject.di.anotation.ApplicationScope
import com.xt.baseproject.domain.repository.ads.AdvertisingRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

/**
 * Initializes Ad ID fetching at application startup.
 */
class AdIdInitializer @Inject constructor(
    private val advertisingRepository: AdvertisingRepository,
    @ApplicationScope
    private val scope: CoroutineScope, // Inject the application scope
) : AppInitializer {

    override fun init(application: Application) {
        // Launch the task on the shared application scope.
        scope.launch {
            advertisingRepository.getAdvertisingId()
                .onSuccess { id -> Timber.d("Application level - Advertising ID: $id") }
                .onFailure { error -> Timber.e(error, "Application level - Failed to get Ad ID") }
        }
    }
}
