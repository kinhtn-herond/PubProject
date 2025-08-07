package com.xt.baseproject.domain.model.note

/**
 * A contract that defines all data flows and interactions for the Notes screen.
 * This file serves as a single source of truth for the screen's behavior.
 */
class NotesContract {

    /**
     * Represents the complete state of the UI at any given moment.
     * The UI will observe this state and render itself accordingly.
     *
     * @property notes The list of notes to display.
     * @property isLoading True if data is being loaded, false otherwise.
     * @property error A message to display if an error occurs.
     */
    data class State(
        val notes: List<NoteModel> = emptyList(),
        val isLoading: Boolean = false,
        val error: String? = null
    )

    /**
     * Represents all possible user actions that can be sent from the UI to the ViewModel.
     */
    sealed interface Event {
        // Event triggered when the screen first loads or is manually refreshed.
        data object LoadAndSyncNotes : Event

        // Event triggered when the user clicks on a specific note.
        data class OnNoteClick(val noteId: String) : Event

        // Event triggered when the user clicks the "Add Note" FAB.
        data object OnAddNoteClick : Event

        // Event triggered when the user confirms the deletion of a note.
        data class OnDeleteNoteConfirm(val note: NoteModel) : Event
    }

    /**
     * Represents one-time actions that the ViewModel sends to the UI.
     * These are not part of the permanent UI state.
     */
    sealed interface Effect {
        // Effect to navigate to the note detail screen.
        data class NavigateToNoteDetail(val noteId: String) : Effect

        // Effect to navigate to the screen for creating a new note.
        data object NavigateToCreateNote : Effect

        // Effect to show a temporary message to the user.
        data class ShowToast(val message: String) : Effect
    }
}
