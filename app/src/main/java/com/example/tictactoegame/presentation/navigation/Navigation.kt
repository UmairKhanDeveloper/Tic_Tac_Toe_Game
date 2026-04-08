package com.example.tictactoegame.presentation.navigation


import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.tictactoegame.presentation.screens.Picker.PickerScreen
import com.example.tictactoegame.presentation.screens.Winner.WinnerScreen
import com.example.tictactoegame.presentation.screens.home.HomeScreen
import com.example.tictactoegame.presentation.screens.selectLevel.SelectLevelScreen
import com.google.accompanist.navigation.animation.*

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun Navigation(navController: NavHostController) {

    AnimatedNavHost(
        navController = navController,
        startDestination = Screens.HomeScreen.route
    ) {

        composable(
            Screens.HomeScreen.route,
            exitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    animationSpec = tween(400)
                )
            },
            popEnterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(400)
                )
            }
        ) {
            HomeScreen(navController)
        }

        composable(
            Screens.SelectLevelScreen.route,
            enterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    animationSpec = tween(400)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    animationSpec = tween(400)
                )
            },
            popEnterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(400)
                )
            }
        ) {
            SelectLevelScreen(navController)
        }

        composable(
            Screens.PickerScreen.route,
            enterTransition = {
                fadeIn(animationSpec = tween(300))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(300))
            }
        ) {
            PickerScreen(navController)
        }

        composable(
            Screens.WinnerScreen.route,
            enterTransition = {
                scaleIn(
                    initialScale = 0.8f,
                    animationSpec = tween(400)
                ) + fadeIn()
            }
        ) {
            WinnerScreen(navController)
        }
    }
}

sealed class Screens(val title: String, val route: String) {
    object HomeScreen : Screens("HomeScreen", "HomeScreen")
    object SelectLevelScreen : Screens("SelectLevelScreen", "SelectLevelScreen")
    object PickerScreen : Screens("PickerScreen", "PickerScreen")
    object WinnerScreen : Screens("WinnerScreen", "WinnerScreen")
}