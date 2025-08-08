package com.xt.baseproject.presentation.feature_language

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xt.baseproject.presentation.common.LanguageManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LanguageViewModel
@Inject
constructor(
    private val languageManager: LanguageManager
) : ViewModel() {

    /**
     * Called from the UI when the user confirms their language selection.
     * @param languageCode The chosen language code (e.g., "en").
     */
    fun onLanguageSelected(languageCode: String) {
        viewModelScope.launch {
            languageManager.changeLanguage(languageTag = languageCode)
        }
    }
}
