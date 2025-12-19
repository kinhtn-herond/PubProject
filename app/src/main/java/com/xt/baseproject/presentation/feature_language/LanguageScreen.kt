package com.xt.baseproject.presentation.feature_language

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.xt.baseproject.domain.model.language.LanguageModel
import com.xt.baseproject.presentation.feature_language.preview.LanguagePreviewProvider
import com.xt.baseproject.presentation.preview.DevicePreviews
import com.xt.baseproject.presentation.preview.ThemePreviews
import com.xt.baseproject.presentation.theme.BaseProjectTheme
import kotlinx.coroutines.flow.collectLatest

@Composable
/**
 * A composable function that represents the language selection route.
 * It displays the language selection screen based on the state provided by the [LanguageViewModel].
 * When the user finishes the language selection process, it calls the [onNavigateNext] callback.
 *
 * @param viewModel The view model that provides the state and handles the user intents.
 * @param onNavigateNext The callback to be called when the user finishes the language selection process.
 */
fun LanguageRoute(
    viewModel: LanguageViewModel = hiltViewModel(),
    onNavigateNext: () -> Unit
) {

    val uiState by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = Unit) {
        viewModel.event.collectLatest { event ->
            when (event) {
                LanguageEvent.NavigateToNextScreen -> onNavigateNext()
                is LanguageEvent.ShowError -> {

                }
            }
        }
    }

    LanguageScreen(
        uiState = uiState,
        onLanguageSelect = { languageCode ->
            viewModel.onIntent(intent = LanguageIntent.SelectLanguage(languageCode = languageCode))
        },
        onContinueClick = {
            viewModel.onIntent(intent = LanguageIntent.Continue)
        }
    )
}

/**
 * A composable function that represents the language selection screen.
 * It displays a list of supported languages and a "Continue" button.
 * When a language is selected, it calls the [onLanguageSelect] callback.
 * When the "Continue" button is clicked, it calls the [onContinueClick] callback.
 *
 * @param uiState The state of the language selection screen.
 * @param onLanguageSelect The callback to be called when a language is selected.
 * @param onContinueClick The callback to be called when the "Continue" button is clicked.
 */
@Composable
internal fun LanguageScreen(
    uiState: LanguageUiState,
    onLanguageSelect: (String) -> Unit,
    onContinueClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Choose your language",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(top = 32.dp, bottom = 32.dp)
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(
                items = uiState.supportedLanguages,
                key = { it.code }
            ) { language ->
                LanguageItem(
                    language = language,
                    isSelected = language.code == uiState.selectedLanguageCode,
                    onClick = { onLanguageSelect(language.code) }
                )
            }
        }

        Button(
            onClick = onContinueClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            // Disable button if loading or no language selected
            enabled = uiState.selectedLanguageCode != null && !uiState.isLoading
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(size = 24.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            } else {
                Text(text = "Continue")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

/**
 * A reusable component for a single language item.
 * Handles the visual state for selection (border, color, checkmark).
 *
 * @param language The data model for the language.
 * @param isSelected Boolean flag to determine if this item is currently selected.
 * @param onClick Callback when the item is clicked.
 */
@Composable
internal fun LanguageItem(
    language: LanguageModel,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val borderColor = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent
    val containerColor =
        if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        border = BorderStroke(2.dp, borderColor),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = language.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = language.nativeName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Selected",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@ThemePreviews
@DevicePreviews
@Composable
private fun LanguageScreenPreview(
    @PreviewParameter(LanguagePreviewProvider::class) uiState: LanguageUiState
) {
    BaseProjectTheme {
        LanguageScreen(
            uiState = uiState,
            onLanguageSelect = {},
            onContinueClick = {},
        )
    }
}
