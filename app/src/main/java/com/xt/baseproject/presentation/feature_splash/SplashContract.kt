package com.xt.baseproject.presentation.feature_splash

data class SplashUiState(
    val isLoading: Boolean = false,
)

sealed interface SplashIntent { data object CheckAppStart : SplashIntent }

sealed interface SplashEvent {
    data class NavigateToNextScreen(val route: String) : SplashEvent
}
