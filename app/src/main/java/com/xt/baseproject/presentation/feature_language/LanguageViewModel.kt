package com.xt.baseproject.presentation.feature_language

import androidx.compose.runtime.Stable
import androidx.lifecycle.viewModelScope
import com.xt.baseproject.common.base.BaseViewModel
import com.xt.baseproject.domain.repository.language.LanguageRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@Stable
@HiltViewModel
class LanguageViewModel
@Inject
constructor(
    private val languageRepository: LanguageRepository,
) : BaseViewModel<LanguageUiState, LanguageIntent, LanguageEvent>(initialState = LanguageUiState()) {

    init {
        onIntent(intent = LanguageIntent.LoadData)
    }

    /**
     * Loads the list of supported languages from the repository.
     * Updates the UI state to show the loading indicator,
     * then fetches the list of supported languages and updates the UI state with the result.
     * If an error occurs, it updates the UI state to hide the loading indicator
     * and sends a [LanguageEvent.ShowError] event with the error message.
     */
    private fun loadLanguages() {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }
            kotlin.runCatching {
                val languages = languageRepository.getSupportedLanguages()
                updateState {
                    it.copy(
                        isLoading = false,
                        supportedLanguages = languages
                    )
                }
            }.onFailure { throwable ->
                updateState { it.copy(isLoading = false) }
                sendEvent(event = LanguageEvent.ShowError(message = throwable.message.toString()))
            }
        }
    }

    /**
     * Updates the temporarily selected language in the UI state.
     * This does NOT save to preference yet, just updates the UI highlight.
     */
    private fun onLanguageItemClicked(code: String) {
        updateState { it.copy(selectedLanguageCode = code) }
    }

    /**
     * Confirms the selection, saves to manager, and triggers navigation.
     */
    private fun onContinueClicked() {
        val selectedCode = state.value.selectedLanguageCode ?: return

        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }

            languageRepository.saveLanguageCode(code = selectedCode)

            updateState { it.copy(isLoading = false) }
            sendEvent(event = LanguageEvent.NavigateToNextScreen)
        }
    }

    /**
     * Handles the user intent for the language selection screen.
     * This function processes the given intent and calls the corresponding logic.
     * @param intent The user intent (e.g. continue, select language).
     */
    override fun handleIntent(intent: LanguageIntent) {
        when (intent) {
            LanguageIntent.Continue -> onContinueClicked()
            is LanguageIntent.SelectLanguage -> onLanguageItemClicked(code = intent.languageCode)
            is LanguageIntent.LoadData -> loadLanguages()
        }
    }

}
