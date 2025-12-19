package com.xt.baseproject.presentation.feature_splash

import androidx.compose.runtime.Stable
import androidx.lifecycle.viewModelScope
import com.xt.baseproject.common.base.BaseViewModel
import com.xt.baseproject.domain.datastore.AppDataStore
import com.xt.baseproject.presentation.navigation.AppDestination
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@Stable
@HiltViewModel
class SplashViewModel
@Inject
constructor(
    private val dataStore: AppDataStore,
) : BaseViewModel<SplashUiState, SplashIntent, SplashEvent>(initialState = SplashUiState()) {

    init {
        onIntent(intent = SplashIntent.CheckAppStart)
    }

    override fun handleIntent(intent: SplashIntent) {
        when (intent) {
            SplashIntent.CheckAppStart -> {
                determineNextScreen()
            }
        }
    }

    /**
     * Determines the next screen based on the following conditions:
     * 1. Whether ads are loaded
     * 2. Whether onboarding is completed
     * 3. Whether a language code is selected
     * After determining the next screen, it sends a navigation event to the UI.
     */
    private fun determineNextScreen() {
        viewModelScope.launch {
            // 1. Load Ads / Config / Fake Delay
            val adLoadingTime = launch {
                delay(3000)
            }

            val hasCompletedOnboarding = dataStore.onboardingCompleted.first()
            val languageCode = dataStore.selectedLanguage.first()

            val nextRoute = when {
                languageCode == null -> AppDestination.Language.route
                !hasCompletedOnboarding -> AppDestination.Onboarding.route
                else -> AppDestination.NotesList.route
            }

            adLoadingTime.join()

            sendEvent(SplashEvent.NavigateToNextScreen(nextRoute))
        }
    }
}
