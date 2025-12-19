package com.xt.baseproject.data.repository.language

import com.xt.baseproject.domain.model.language.LanguageModel
import com.xt.baseproject.domain.repository.language.LanguageRepository
import com.xt.baseproject.presentation.common.LanguageManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class LanguageRepositoryImpl
@Inject
constructor(
    private val languageManager: LanguageManager,
) : LanguageRepository {
    override fun getSupportedLanguages(): List<LanguageModel> {
        return listOf(
            LanguageModel(code = "en", name = "English", nativeName = "English"),
            LanguageModel(code = "vi", name = "Vietnamese", nativeName = "Tiếng Việt"),
            LanguageModel(code = "fr", name = "French", nativeName = "Français"),
            LanguageModel(code = "jp", name = "Japanese", nativeName = "日本語")
        )
    }

    override fun getSelectedLanguageCode(): Flow<String> {
        return flow {
            emit(languageManager.getCurrentLanguage() ?: "en")
        }
    }

    override suspend fun saveLanguageCode(code: String) {
        languageManager.changeLanguage(languageTag = code)
    }
}
