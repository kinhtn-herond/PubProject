package com.xt.baseproject.common.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * An abstract ViewModel for MVI architecture.
 * It encapsulates the common logic for state, event, and intent handling.
 *
 * @param S Represents the UI State.
 * @param I Represents the User Intent.
 * @param E Represents a one-time Event (Side Effect).
 * @property initialState The initial state of the screen.
 */
abstract class BaseViewModel<S : Any, I : Any, E : Any>(initialState: S) : ViewModel() {

    private val _state = MutableStateFlow(initialState)
    val state = _state.asStateFlow()

    private val _event = Channel<E>(Channel.BUFFERED)
    val event = _event.receiveAsFlow()

    /**
     * The single public entry point for the UI to send intents to the ViewModel.
     */
    fun onIntent(intent: I) {
        handleIntent(intent)
    }

    /**
     * Subclasses must implement this method to process specific intents.
     */
    protected abstract fun handleIntent(intent: I)

    /**
     * A helper function to safely update the state. It takes a reducer lambda
     * that transforms the current state into a new state.
     * e.g., updateState { currentState -> currentState.copy(isLoading = true) }
     */
    protected fun updateState(reducer: (currentState: S) -> S) {
        _state.update(reducer)
    }

    /**
     * A helper function to send a one-time event.
     * It launches a coroutine within the viewModelScope to ensure proper lifecycle management.
     */
    protected fun sendEvent(event: E) {
        viewModelScope.launch {
            _event.send(event)
        }
    }
}
