package com.xt.baseproject.data.local.datastore

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.xt.baseproject.data.local.datastore.PrefKeys.LANGUAGE_SELECTED
import com.xt.baseproject.data.local.datastore.PrefKeys.ONBOARDING_COMPLETED
import com.xt.baseproject.data.local.datastore.PrefKeys.SELECTED_LANGUAGE
import com.xt.baseproject.domain.datastore.AppDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

class AppDataStoreImpl
@Inject
constructor(
    private val prefDataStore: PreferenceDataStoreImpl,
) : AppDataStore {

    override var isFirstOpenApp: Boolean
        get() = prefDataStore.get(ONBOARDING_COMPLETED, true)
        set(value) {
            prefDataStore.set(ONBOARDING_COMPLETED, value)
        }

    override val onboardingCompleted: Flow<Boolean>
        get() = prefDataStore.flow(key = ONBOARDING_COMPLETED).map { it ?: false }

    override suspend fun saveFirstOpenStatus(isFirstOpen: Boolean) {
        prefDataStore.setValue(key = ONBOARDING_COMPLETED, isFirstOpen)
    }

    override val isLanguageSelected: Flow<Boolean>
        get() = prefDataStore.flow(key = LANGUAGE_SELECTED).map { it ?: false }

    override suspend fun setLanguageSelected(isLanguageSelected: Boolean) {
        prefDataStore.setValue(key = LANGUAGE_SELECTED, isLanguageSelected)
    }

    override val selectedLanguage: Flow<String?>
        get() = prefDataStore.flow(key = SELECTED_LANGUAGE)

    override suspend fun saveSelectedLanguage(languageCode: String) {
        prefDataStore.setValue(key = SELECTED_LANGUAGE, languageCode)
    }
}

private object PrefKeys {
    val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
    val LANGUAGE_SELECTED = booleanPreferencesKey("language_selected")
    val SELECTED_LANGUAGE = stringPreferencesKey("selected_language")
}
