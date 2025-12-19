package com.xt.baseproject.domain.repository.language

import com.xt.baseproject.domain.model.language.LanguageModel
import kotlinx.coroutines.flow.Flow

interface LanguageRepository {
    /**
     * Retrieves the list of supported languages.
     * Can be fetched from local config, assets, or remote API.
     */
    fun getSupportedLanguages(): List<LanguageModel>

    /**
     * Gets the code of the currently selected language.
     * Returns a Flow to observe changes in real-time.
     */
    fun getSelectedLanguageCode(): Flow<String>

    /**
     * Saves the selected language code to persistent storage (DataStore/Prefs).
     */
    suspend fun saveLanguageCode(code: String)
}
