package com.xt.baseproject.presentation.feature_language

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xt.baseproject.domain.datastore.AppDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LanguageViewModel
@Inject
constructor(
    private val dataStore: AppDataStore
) : ViewModel() {

    /**
     * Called from the UI when the user confirms their language selection.
     * @param languageCode The chosen language code (e.g., "en").
     */
    fun onLanguageSelected(languageCode: String) {
        viewModelScope.launch {
            dataStore.saveSelectedLanguage(languageCode)
        }
    }
}
