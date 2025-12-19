package com.xt.baseproject.presentation.feature_language.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.xt.baseproject.domain.model.language.LanguageModel
import com.xt.baseproject.presentation.feature_language.LanguageUiState

class LanguagePreviewProvider : PreviewParameterProvider<LanguageUiState> {

    private val mockLanguages = listOf(
        LanguageModel("en", "English", "English"),
        LanguageModel("vi", "Vietnamese", "Tiếng Việt"),
        LanguageModel("jp", "Japanese", "日本語"),
        LanguageModel("kr", "Korean", "한국어") // Added more to test scrolling
    )

    override val values = sequenceOf(
        // Scenario 1: Loading
        LanguageUiState(isLoading = true),

        // Scenario 2: Data loaded, nothing selected
        LanguageUiState(
            supportedLanguages = mockLanguages,
            selectedLanguageCode = null
        ),

        // Scenario 3: User selected Vietnamese
        LanguageUiState(
            supportedLanguages = mockLanguages,
            selectedLanguageCode = "vi"
        )
    )
}
