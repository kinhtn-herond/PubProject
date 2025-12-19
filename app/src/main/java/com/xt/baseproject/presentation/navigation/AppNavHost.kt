package com.xt.baseproject.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.xt.baseproject.presentation.feature_language.LanguageRoute
import com.xt.baseproject.presentation.feature_language.LanguageScreen
import com.xt.baseproject.presentation.feature_onboarding.OnboardingRoute
import com.xt.baseproject.presentation.feature_splash.SplashRoute

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: String,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = AppDestination.Splash.route) {
            SplashRoute(
                onNavigateNext = { targetRoute ->
                    navController.navigate(route = targetRoute) {
                        popUpTo(AppDestination.Splash.route) { inclusive = true }
                    }
                },
            )
        }
        composable(route = AppDestination.Language.route) {
            LanguageRoute(
                onNavigateNext = {
                    // After choosing a language, navigate to the Onboarding screen
                    navController.navigate(AppDestination.Onboarding.route) {
                        // Clear the language screen from the back stack
                        popUpTo(AppDestination.Language.route) { inclusive = true }
                    }
                }
            )
        }

        composable(route = AppDestination.Onboarding.route) {
            OnboardingRoute(
                onFinished = {
                    // After onboarding, navigate to the main screen
                    navController.navigate(AppDestination.NotesList.route) {
                        // Clear the onboarding screen from the back stack
                        popUpTo(AppDestination.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        // Define the composable for the Notes List screen
        composable(route = AppDestination.NotesList.route) {
//            NotesScreen(
//                onNoteClick = { noteId ->
//                    // Navigate using the type-safe destination's helper function
//                    val destination = AppDestination.NoteDetail(noteId = noteId)
//                    navController.navigate(destination.createActualRoute())
//                }
//            )
        }

        // Define the composable for the Note Detail screen
        composable(
            route = AppDestination.NoteDetail.route, // Use the base route pattern here
            arguments = listOf(
                navArgument(AppDestination.NoteDetail.ARG_NOTE_ID) { type = NavType.StringType }
            )
        ) { backStackEntry ->
            // Retrieve the argument safely
            val noteId =
                backStackEntry.arguments?.getString(AppDestination.NoteDetail.ARG_NOTE_ID)
            // NoteDetailScreen(noteId = noteId)
        }
    }
}
