package com.xt.baseproject.presentation.feature_onboarding

import androidx.compose.runtime.Stable
import androidx.lifecycle.viewModelScope
import com.xt.baseproject.R
import com.xt.baseproject.common.base.BaseViewModel
import com.xt.baseproject.domain.datastore.AppDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@Stable
@HiltViewModel
class OnboardingViewModel
@Inject
constructor(
    private val appDataStore: AppDataStore,
) : BaseViewModel<OnboardingState, OnboardingIntent, OnboardingEvent>(initialState = OnboardingState()) {

    init {
        viewModelScope.launch {
            loadOnboardingPages()
        }
    }

    /**
     * Overrides the abstract method from BaseViewModel.
     * This is the single entry point for handling all user intents for this screen.
     */
    override fun handleIntent(intent: OnboardingIntent) {
        when (intent) {
            is OnboardingIntent.GetStartedClicked -> {
                finishOnboarding()
            }
        }
    }

    /**
     * Loads the static content for the onboarding pages.
     * In a real app, this might come from a remote source or local database.
     */
    private fun loadOnboardingPages() {
        val pages = listOf(
            OnboardingPage(
                imageRes = R.drawable.ic_backuping,
                title = "Welcome to Our App",
                description = "Discover amazing features that will enhance your productivity and daily life."
            ),
            OnboardingPage(
                imageRes = R.drawable.ic_backuping,
                title = "Stay Organized",
                description = "Easily manage your tasks, notes, and schedules all in one place."
            ),
            OnboardingPage(
                imageRes = R.drawable.ic_backuping,
                title = "Let's Get Started",
                description = "You're all set! Let's begin your journey with our amazing application."
            )
        )
        // Use the helper from BaseViewModel to update the state.
        updateState { it.copy(pages = pages) }
    }

    /**
     * Handles the business logic for completing the onboarding process.
     */
    private fun finishOnboarding() {
        viewModelScope.launch {
            appDataStore.saveOnboardingCompleted(completed = true)
            sendEvent(OnboardingEvent.NavigateToHome)
        }
    }
}
