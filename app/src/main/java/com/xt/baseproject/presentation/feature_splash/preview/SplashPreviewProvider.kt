package com.xt.baseproject.presentation.feature_splash.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.xt.baseproject.presentation.feature_splash.SplashUiState

class SplashPreviewProvider : PreviewParameterProvider<SplashUiState> {

    override val values = sequenceOf(
        // Scenario 1: Loading
        SplashUiState(isLoading = true),

        SplashUiState(
            isLoading = false
        )
    )
}
