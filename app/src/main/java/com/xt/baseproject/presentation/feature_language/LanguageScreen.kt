package com.xt.baseproject.presentation.feature_language

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.xt.baseproject.presentation.theme.AppTheme

@Composable
fun LanguageScreen(
    viewModel: LanguageViewModel = hiltViewModel(),
    onLanguageChosen: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(AppTheme.dimensions.paddingLarge),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Choose your language",
            style = AppTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Example language option
        Card(modifier = Modifier.clickable {
            // In a real app, you would handle the actual language selection logic here.
        }) {
            Text(
                text = "English",
                modifier = Modifier.padding(AppTheme.dimensions.paddingLarge),
                style = AppTheme.typography.titleLarge
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Example language option
        Card(modifier = Modifier.clickable {
            // ...
        }) {
            Text(
                text = "Tiếng Việt",
                modifier = Modifier.padding(AppTheme.dimensions.paddingLarge),
                style = AppTheme.typography.titleLarge
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                viewModel.onLanguageSelected("en")
                onLanguageChosen()
            }
        ) {
            Text(text = "Continue")
        }
    }
}
