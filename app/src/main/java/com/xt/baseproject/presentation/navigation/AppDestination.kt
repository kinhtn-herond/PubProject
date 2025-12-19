package com.xt.baseproject.presentation.navigation

/**
 * A contract for all navigation destinations in the app.
 * Using a sealed interface ensures type safety and prevents typos in routes.
 */
sealed interface AppDestination {
    val route: String

    data object Splash : AppDestination {
        override val route: String = "splash"
    }

    data object Onboarding : AppDestination {
        override val route: String = "onboarding"
    }
    data object Language : AppDestination {
        override val route: String = "language"
    }

    // Destination for the list of notes
    data object NotesList : AppDestination {
        override val route: String = "notes_list"
    }

    data object NoteDetail : AppDestination {
        // The base route pattern with an argument placeholder
        override val route: String = "note_detail/{noteId}"

        // Constant for the argument name
        const val ARG_NOTE_ID = "noteId"

        // A helper function to create the actual navigation route with a specific ID
        fun createRoute(noteId: String): String = "note_detail/$noteId"
    }
}
