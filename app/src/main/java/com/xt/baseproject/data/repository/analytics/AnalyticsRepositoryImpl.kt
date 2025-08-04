package com.xt.baseproject.data.repository.analytics

import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics
import com.xt.baseproject.domain.model.analytics.AnalyticsEvent
import com.xt.baseproject.domain.repository.analytics.AnalyticsRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AnalyticsRepositoryImpl @Inject constructor(
    private val firebaseAnalytics: FirebaseAnalytics,
) : AnalyticsRepository {

    override fun logEvent(event: AnalyticsEvent) {
        // The data layer is responsible for converting the domain's Map
        // into an Android-specific Bundle for Firebase.
        val bundle = event.params.toBundle()
        firebaseAnalytics.logEvent(event.name, bundle)
    }

    /**
     * An extension function to convert a Map to a Bundle.
     */
    private fun Map<String, Any>.toBundle(): Bundle {
        val bundle = Bundle()
        forEach { (key, value) ->
            when (value) {
                is String -> bundle.putString(key, value)
                is Int -> bundle.putInt(key, value)
                is Long -> bundle.putLong(key, value)
                is Double -> bundle.putDouble(key, value)
                is Boolean -> bundle.putBoolean(key, value)
                // Add other supported types as needed.
            }
        }
        return bundle
    }
}
