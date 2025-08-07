package com.xt.baseproject.domain.datastore

import kotlinx.coroutines.flow.Flow

interface AppDataStore {
    var isFirstOpenApp: Boolean
    val onboardingCompleted: Flow<Boolean>
    suspend fun saveFirstOpenStatus(isFirstOpen: Boolean)

    val isLanguageSelected: Flow<Boolean>
    suspend fun setLanguageSelected(isLanguageSelected: Boolean)

    val selectedLanguage: Flow<String?>
    suspend fun saveSelectedLanguage(languageCode: String)
}
