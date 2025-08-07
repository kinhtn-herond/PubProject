package com.xt.baseproject.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xt.baseproject.domain.datastore.AppDataStore
import com.xt.baseproject.presentation.navigation.AppDestination
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    appDataStore: AppDataStore,
) : ViewModel() {

    val startupDestination: StateFlow<StartupDestination> = combine(
        flow = appDataStore.onboardingCompleted,
        flow2 = appDataStore.selectedLanguage,
    ) { hasCompletedOnboarding, languageCode ->
        val route = when {
            // If the language code is null, the user hasn't chosen yet.
            languageCode == null -> AppDestination.Language.route
            // If language is selected but onboarding is not complete, go to Onboarding.
            !hasCompletedOnboarding -> AppDestination.Onboarding.route
            // Otherwise, go to the main screen.
            else -> AppDestination.NotesList.route
        }
        StartupDestination.Destination(route)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = StartupDestination.Loading // Start with a loading state
    )

}

sealed interface StartupDestination {
    data object Loading : StartupDestination
    data class Destination(val route: String) : StartupDestination
}
