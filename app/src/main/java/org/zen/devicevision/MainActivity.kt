package org.zen.devicevision

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.zen.devicevision.models.Application
import org.zen.devicevision.screens.application.ApplicationDetailsScreen
import org.zen.devicevision.screens.start.HomeScreen
import org.zen.devicevision.screens.Routes
import org.zen.devicevision.screens.application.SearchScreen
import org.zen.devicevision.screens.start.SplashScreen
import org.zen.devicevision.ui.theme.AppTheme
import org.zen.devicevision.viewmodels.ApplicationViewModel
import org.zen.devicevision.viewmodels.ApplicationViewModelFactory
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

class MainActivity : ComponentActivity() {
    /* Create application view model using factory */
    private val applicationViewModel: ApplicationViewModel by viewModels(
        factoryProducer = {
            ApplicationViewModelFactory(application)
        })

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController, startDestination = Routes.SPLASH_SCREEN
                    ) {
                        composable(Routes.SPLASH_SCREEN) {
                            SplashScreen(
                                innerPadding = innerPadding, onNavigateToHome = {
                                    /* Navigate to home screen and destroy splash screen */
                                    navController.navigate(Routes.HOME_SCREEN) {
                                        popUpTo(Routes.SPLASH_SCREEN) {
                                            inclusive = true
                                        }
                                    }
                                })
                        }

                        composable(Routes.HOME_SCREEN) {
                            HomeScreen(
                                viewModel = applicationViewModel,
                                innerPadding = innerPadding,
                                showDetailsClick = { application ->
                                    navController.navigate(
                                        Routes.createDetailsRoute(application)
                                    )
                                },
                                onNavigateToSearch = {
                                    navController.navigate(Routes.SEARCH_SCREEN)
                                })
                        }

                        /* Receive application as JSON string and convert it back to Application object */
                        composable(
                            route = Routes.DETAILS_SCREEN, arguments = listOf(
                                navArgument("applicationJson") {
                                    type = NavType.StringType
                                })
                        ) { navBackStackEntry ->
                            /* Get the encoded JSON and decode it */
                            val encodedJson =
                                navBackStackEntry.arguments?.getString("applicationJson") ?: ""
                            val decodedJson =
                                URLDecoder.decode(encodedJson, StandardCharsets.UTF_8.toString())

                            /* Convert JSON to Application object */
                            val application = Application.fromJson(decodedJson)

                            if (application != null) {
                                ApplicationDetailsScreen(
                                    viewModel = applicationViewModel,
                                    innerPadding = innerPadding,
                                    application = application,
                                    onBackPressed = {
                                        navController.navigateUp()
                                    })
                            } else {
                                // If application is null, go back
                                navController.navigateUp()
                            }
                        }

                        composable(Routes.SEARCH_SCREEN) {
                            SearchScreen(
                                viewModel = applicationViewModel, onItemClick = { application ->
                                    /* Navigate to the application details screen */
                                    navController.navigate(
                                        Routes.createDetailsRoute(application)
                                    )
                                }, innerPadding = innerPadding
                            )
                        }
                    }
                }
            }
        }
    }
}