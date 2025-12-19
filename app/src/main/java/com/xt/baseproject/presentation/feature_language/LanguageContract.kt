package com.xt.baseproject.presentation.feature_language

import androidx.compose.runtime.Immutable
import com.xt.baseproject.domain.model.language.LanguageModel

/**
 * Represents the UI state of the Language Screen.
 */
@Immutable
data class LanguageUiState(
    val supportedLanguages: List<LanguageModel> = emptyList(),
    val selectedLanguageCode: String? = null,
    val isLoading: Boolean = false
)

/**
 * Represents one-time side effects (navigation, toast, etc.).
 */
sealed interface LanguageEvent {
    data object NavigateToNextScreen : LanguageEvent
    data class ShowError(val message: String) : LanguageEvent
}

sealed interface LanguageIntent {
    data class SelectLanguage(val languageCode: String) : LanguageIntent
    data object Continue : LanguageIntent
    data object LoadData : LanguageIntent
}
