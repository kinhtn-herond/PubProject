package com.xt.baseproject.domain.repository.analytics

import com.xt.baseproject.domain.model.analytics.AnalyticsEvent

interface AnalyticsRepository {
    fun logEvent(event: AnalyticsEvent)
}


