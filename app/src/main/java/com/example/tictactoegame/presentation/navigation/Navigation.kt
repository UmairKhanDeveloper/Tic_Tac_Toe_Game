package com.example.tictactoegame.presentation.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.tictactoegame.presentation.screens.gamescreen.GameScreen
import com.example.tictactoegame.presentation.screens.home.HomeScreen
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun Navigation(navController: NavHostController) {

    AnimatedNavHost(
        navController = navController,
        startDestination = Screens.HomeScreen.route
    ) {

        composable(
            Screens.HomeScreen.route,
            enterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Right,
                    tween(400)
                ) + fadeIn(tween(400))
            },
            exitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    tween(400)
                ) + fadeOut(tween(400))
            },
            popEnterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    tween(400)
                ) + fadeIn(tween(400))
            },
            popExitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Right,
                    tween(400)
                ) + fadeOut(tween(400))
            }
        ) {
            HomeScreen(navController)
        }


        // GameScreen
        composable(
            Screens.GameScreen.route,
            enterTransition = {
                scaleIn(initialScale = 0.8f, animationSpec = tween(400)) + fadeIn(
                    tween(400)
                )
            },
            exitTransition = {
                scaleOut(targetScale = 1.2f, animationSpec = tween(400)) + fadeOut(
                    tween(400)
                )
            },
            popEnterTransition = {
                scaleIn(
                    initialScale = 0.8f,
                    animationSpec = tween(400)
                ) + fadeIn(tween(400))
            },
            popExitTransition = {
                scaleOut(
                    targetScale = 1.2f,
                    animationSpec = tween(400)
                ) + fadeOut(tween(400))
            }
        ) {
            GameScreen(navController)
        }
    }
}

sealed class Screens(val title: String, val route: String) {
    object HomeScreen : Screens("HomeScreen", "HomeScreen")
    object GameScreen : Screens("GameScreen", "GameScreen")
}