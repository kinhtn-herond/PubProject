package com.xt.baseproject.presentation.feature_language

import app.cash.turbine.test
import com.xt.baseproject.MainDispatcherRule
import com.xt.baseproject.domain.model.language.LanguageModel
import com.xt.baseproject.domain.repository.language.LanguageRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class LanguageViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository: LanguageRepository = mockk()
    private lateinit var viewModel: LanguageViewModel

    private val mockLanguages = listOf(
        LanguageModel("en", "English", "English"),
        LanguageModel("vi", "Vietnamese", "Tiếng Việt")
    )

    @Before
    fun setUp() {
        coEvery { repository.getSupportedLanguages() } returns mockLanguages
        coEvery { repository.saveLanguageCode(any()) } returns Unit
    }

    @Test
    fun `init loads data and updates state successfully`() = runTest {
        // Given (Mock setup in @Before)

        // When
        viewModel = LanguageViewModel(languageRepository = repository)

        // Then
        viewModel.state.test {
            val state = awaitItem()
            assertEquals(false, state.isLoading)
            assertEquals(mockLanguages, state.supportedLanguages)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `SelectLanguage intent updates selectedLanguageCode`() = runTest {
        // Given
        viewModel = LanguageViewModel(languageRepository = repository)

        // When
        viewModel.onIntent(intent = LanguageIntent.SelectLanguage("vi"))

        // Then
        viewModel.state.test {
            val state = awaitItem()
            assertEquals("vi", state.selectedLanguageCode)
        }
    }

    @Test
    fun `Continue intent saves to repo and emits Navigate event`() = runTest {
        // Given
        viewModel = LanguageViewModel(repository)
        viewModel.onIntent(LanguageIntent.SelectLanguage("vi")) // Select first

        // When
        viewModel.onIntent(LanguageIntent.Continue)

        // Then
        // 1. Verify Repository was called
        coVerify(exactly = 1) { repository.saveLanguageCode("vi") }

        // 2. Verify Event was emitted
        viewModel.event.test {
            assertEquals(LanguageEvent.NavigateToNextScreen, awaitItem())
        }
    }

    @Test
    fun `Continue intent does nothing if no language selected`() = runTest {
        // Given
        viewModel = LanguageViewModel(repository)
        // No selection made

        // When
        viewModel.onIntent(LanguageIntent.Continue)

        // Then
        coVerify(exactly = 0) { repository.saveLanguageCode(any()) }

        viewModel.event.test {
            expectNoEvents()
        }
    }

    @Test
    fun `LoadData failure emits ShowError event`() = runTest {
        // Given
        val errorMessage = "Network Error"
        coEvery { repository.getSupportedLanguages() } coAnswers {
            delay(100)
            throw RuntimeException(errorMessage)
        }

        // When
        viewModel = LanguageViewModel(repository)

        // Then
        viewModel.event.test {
            val event = awaitItem()
            assert(event is LanguageEvent.ShowError)
            assertEquals(errorMessage, (event as LanguageEvent.ShowError).message)
        }
    }


}
