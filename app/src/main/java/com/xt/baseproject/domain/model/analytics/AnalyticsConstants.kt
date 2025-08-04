package com.xt.baseproject.domain.model.analytics

/**
 * A single source of truth for all analytics event and parameter names.
 * This prevents typos and ensures consistency across the app.
 */
object AnalyticsConstants {

    // region Event Names
    object Event {
        const val SCREEN_VIEW = "screen_view"
        const val BUTTON_CLICK = "button_click"
        const val NOTE_CREATED = "note_created"
    }
    // endregion

    // region Parameter Names
    object Param {
        const val SCREEN_NAME = "screen_name"
        const val BUTTON_NAME = "button_name"
        const val NOTE_WORD_COUNT = "note_word_count"
    }
    // endregion
}
