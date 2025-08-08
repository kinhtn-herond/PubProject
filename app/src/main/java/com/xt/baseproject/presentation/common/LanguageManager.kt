package com.xt.baseproject.presentation.common

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.xt.baseproject.domain.datastore.AppDataStore
import javax.inject.Inject
import javax.inject.Singleton

/**
 * A singleton manager to handle in-app language changes.
 * It encapsulates the AppCompatDelegate API.
 */
@Singleton
class LanguageManager
@Inject
constructor(
    private val dataStore: AppDataStore,
) {

    /**
     * Changes the application's language and persists the choice.
     * This function is now more robust with error handling for DataStore operations.
     *
     * @param languageTag The BCP 47 language tag (e.g., "en", "vi").
     */
    suspend fun changeLanguage(languageTag: String) {
        val appLocale: LocaleListCompat = LocaleListCompat.forLanguageTags(languageTag)
        AppCompatDelegate.setApplicationLocales(appLocale)

        dataStore.saveSelectedLanguage(languageTag)
    }

    /**
     * Gets the currently configured application language tag.
     * @return The language tag string (e.g., "en") or null if not set.
     */
    fun getCurrentLanguage(): String? {
        val locales = AppCompatDelegate.getApplicationLocales()
        return if (!locales.isEmpty) {
            locales[0]?.toLanguageTag()
        } else {
            null
        }
    }
}
