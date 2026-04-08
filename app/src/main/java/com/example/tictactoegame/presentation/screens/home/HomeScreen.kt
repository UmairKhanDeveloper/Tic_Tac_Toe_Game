package com.example.tictactoegame.presentation.screens.home

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tictactoegame.R
import com.example.tictactoegame.presentation.navigation.Screens

@Composable
fun HomeScreen(navController: NavController) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 100.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            FloatingTik()
            Image(
                painter = painterResource(id = R.drawable.playbutton),
                contentDescription = null,
                modifier = Modifier
                    .padding(bottom = 10.dp)
                    .size(height = 68.dp, width = 300.dp)
                    .clickable {navController.navigate(Screens.SelectLevelScreen.route)}

            )
            Image(
                painter = painterResource(id = R.drawable.settingbutton),
                contentDescription = null,
                modifier = Modifier
                    .size(height = 68.dp, width = 300.dp)
                    .clickable {}

            )
        }


    }


}


@Composable
fun FloatingTik() {

    val infiniteTransition = rememberInfiniteTransition()

    val translateY by infiniteTransition.animateFloat(
        initialValue = -20f,
        targetValue = 20f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    Image(
        painter = painterResource(id = R.drawable.tik),
        contentDescription = null,
        modifier = Modifier
            .padding(bottom = 100.dp)
            .size(height = 58.dp, width = 200.dp)
            .graphicsLayer {
                translationY = translateY
            }
    )
}