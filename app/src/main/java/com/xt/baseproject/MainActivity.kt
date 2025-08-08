package com.xt.baseproject

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import com.xt.baseproject.presentation.MainViewModel
import com.xt.baseproject.presentation.StartupDestination
import com.xt.baseproject.presentation.navigation.AppNavHost
import com.xt.baseproject.presentation.theme.BaseProjectTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // This is the key to a seamless transition.
        splashScreen.setKeepOnScreenCondition {
            viewModel.startupDestination.value == StartupDestination.Loading
        }

        setContent {
            val destination by viewModel.startupDestination.collectAsStateWithLifecycle()

            BaseProjectTheme {
                if (destination is StartupDestination.Destination) {
                    val navController = rememberNavController()
                    AppNavHost(
                        navController = navController,
                        startDestination = (destination as StartupDestination.Destination).route
                    )
                }
            }
        }
    }
}
