package com.xt.baseproject.presentation.feature_onboarding

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable

/**
 * A data class to hold the content for a single onboarding page.
 * @property imageRes The drawable resource ID for the page's image.
 * @property title The main title text of the page.
 * @property description The descriptive text for the page.
 */
@Immutable
data class OnboardingPage(
    @DrawableRes val imageRes: Int,
    val title: String,
    val description: String
)

/**
 * Represents the entire state of the Onboarding screen.
 * @property pages The list of pages to be displayed in the pager.
 */
@Immutable
data class OnboardingState(
    val pages: List<OnboardingPage> = emptyList(),
)

/**
 * Represents the user actions that can be performed on the screen.
 */
sealed interface OnboardingIntent {
    /**
     * Triggered when the user clicks the final "Get Started" button.
     */
    data object GetStartedClicked : OnboardingIntent
}

/**
 * Represents one-time events or side effects that the ViewModel can send to the UI.
 */
sealed interface OnboardingEvent {
    /**
     * Signals that the UI should navigate to the main/home screen.
     */
    data object NavigateToHome : OnboardingEvent
}

