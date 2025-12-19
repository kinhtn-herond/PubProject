package com.xt.baseproject.presentation.feature_splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xt.baseproject.R
import kotlinx.coroutines.flow.collectLatest
import timber.log.Timber

@Composable
fun SplashRoute(
    viewModel: SplashViewModel = hiltViewModel(),
    onNavigateNext: (route: String) -> Unit = {},
) {

    val uiState by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = Unit) {
        viewModel.event.collectLatest { event ->
            when (event) {
                is SplashEvent.NavigateToNextScreen -> {
                    Timber.d("NavigateToNextScreen route : ${event.route}")
                    onNavigateNext(event.route)
                }
            }
        }
    }
    SplashScreen(uiState = uiState)

}

@Composable
internal fun SplashScreen(
    uiState: SplashUiState
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
    ) {
        if (uiState.isLoading) {
            CircularProgressIndicator(
                color = Color.White
            )
        } else {
            Image(
                painter = painterResource(id = R.drawable.ic_widget_backup),
                contentDescription = "logo app",
                alignment = Alignment.Center,
                modifier = Modifier.size(250.dp)
            )
        }

    }

}
