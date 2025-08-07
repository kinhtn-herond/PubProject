package com.xt.baseproject.presentation.feature_onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xt.baseproject.domain.datastore.AppDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel
@Inject
constructor(
    private val appDataStore: AppDataStore,
) : ViewModel() {

    /**
     * Called from the UI when the user finishes the onboarding process.
     */
    fun onOnboardingFinished() {
        viewModelScope.launch {
            appDataStore.saveFirstOpenStatus(isFirstOpen = false)
        }
    }
}
