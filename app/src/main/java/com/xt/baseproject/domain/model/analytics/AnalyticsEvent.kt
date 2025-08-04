package com.xt.baseproject.domain.model.analytics

import android.os.Bundle

/**
 * A completely decoupled, framework-agnostic sealed interface for analytics events.
 * It uses a Map for parameters instead of an Android Bundle.
 */
sealed interface AnalyticsEvent {
    // The name of the event, sourced from our constants.
    val name: String
    // The parameters of the event, as a simple map.
    val params: Map<String, Any>

    // An event for when a user views a screen.
    data class ScreenView(val screenName: String) : AnalyticsEvent {
        override val name: String = AnalyticsConstants.Event.SCREEN_VIEW
        override val params: Map<String, Any> = mapOf(
            AnalyticsConstants.Param.SCREEN_NAME to screenName
        )
    }

    // An event for when a user clicks a button.
    data class ButtonClick(val buttonName: String) : AnalyticsEvent {
        override val name: String = AnalyticsConstants.Event.BUTTON_CLICK
        override val params: Map<String, Any> = mapOf(
            AnalyticsConstants.Param.BUTTON_NAME to buttonName
        )
    }

    // A more complex custom event.
    data class NoteCreated(val wordCount: Int) : AnalyticsEvent {
        override val name: String = AnalyticsConstants.Event.NOTE_CREATED
        override val params: Map<String, Any> = mapOf(
            AnalyticsConstants.Param.NOTE_WORD_COUNT to wordCount
        )
    }
}
