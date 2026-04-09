package com.example.tictactoegame.presentation.screens.gamescreen

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.tictactoegame.R
import kotlinx.coroutines.*

enum class Player { X, O }

data class Cell(
    val row: Int,
    val col: Int,
    var player: Player? = null
)

class GameViewModel : ViewModel() {

    var board = mutableStateListOf<Cell>()
        private set

    var currentPlayer by mutableStateOf(Player.X)
        private set

    var winner by mutableStateOf<Player?>(null)
        private set

    var timeLeft by mutableStateOf(30)
        private set

    private var timerJob: Job? = null

    init { resetGame() }

    fun resetGame() {
        timerJob?.cancel()
        board.clear()
        for (i in 0..2) {
            for (j in 0..2) {
                board.add(Cell(i, j, null))
            }
        }
        currentPlayer = Player.X
        winner = null
        startTimer()
    }

    fun onCellClick(cell: Cell) {
        if (cell.player != null || winner != null) return

        // Update cell immutably to trigger recomposition
        val index = board.indexOf(cell)
        board[index] = cell.copy(player = currentPlayer)

        if (checkWinner()) {
            winner = currentPlayer
            timerJob?.cancel()
        } else if (board.all { it.player != null }) {
            // All cells filled and no winner → draw
            timerJob?.cancel()
        } else {
            switchPlayer()
        }
    }

    private fun switchPlayer() {
        if (winner != null) return  // prevent switching after game over
        currentPlayer = if (currentPlayer == Player.X) Player.O else Player.X
        startTimer()
    }

    private fun startTimer() {
        timerJob?.cancel()
        if (winner != null) return  // stop timer if game over
        timeLeft = 30

        timerJob = viewModelScope.launch {
            while (timeLeft > 0) {
                delay(1000)
                timeLeft--
            }
            // Only switch player if game not over
            if (winner == null) switchPlayer()
        }
    }

    private fun checkWinner(): Boolean {
        val b = board
        val lines = listOf(
            listOf(b[0], b[1], b[2]),
            listOf(b[3], b[4], b[5]),
            listOf(b[6], b[7], b[8]),
            listOf(b[0], b[3], b[6]),
            listOf(b[1], b[4], b[7]),
            listOf(b[2], b[5], b[8]),
            listOf(b[0], b[4], b[8]),
            listOf(b[2], b[4], b[6])
        )
        return lines.any { line -> line.all { it.player == currentPlayer } }
    }
}
@Composable
fun GameScreen(
    navController: NavController,
    viewModel: GameViewModel = viewModel()
) {
    val board = viewModel.board
    val currentPlayer = viewModel.currentPlayer
    val winner = viewModel.winner
    val timeLeft = viewModel.timeLeft

    val isDraw = winner == null && board.all { it.player != null }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(R.drawable.background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .padding(top = 50.dp, start = 20.dp, end = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(R.drawable.back),
                contentDescription = null,
                modifier = Modifier
                    .size(50.dp)
                    .clickable { navController.popBackStack() }
            )
            Image(
                painter = painterResource(R.drawable.setting),
                contentDescription = null,
                modifier = Modifier.size(50.dp)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 120.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // PLAYER INFO
            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                Box(
                    modifier = Modifier
                        .background(Color(0xFFFFF3E0), CircleShape)
                        .border(1.dp, Color(0xFFFFB300), CircleShape)
                        .padding(8.dp)
                ) {
                    Image(
                        painter = painterResource(
                            if (currentPlayer == Player.X) R.drawable.x else R.drawable.o
                        ),
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = when {
                        winner != null -> if (winner == Player.X) "Player 1 Wins 🎉" else "Player 2 Wins 🎉"
                        isDraw -> "Match Draw"
                        currentPlayer == Player.X -> "Player 1 Turn"
                        else -> "Player 2 Turn"
                    },
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .background(Color(0xFFFFE0B2), RoundedCornerShape(50))
                        .border(1.dp, Color(0xFFFFB300), RoundedCornerShape(50))
                        .padding(horizontal = 22.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "0:${timeLeft.toString().padStart(2, '0')}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF5D4037)
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // BOARD
            Column(
                modifier = Modifier
                    .background(Color(0xFFF5F5F5), RoundedCornerShape(30.dp))
                    .border(2.dp, Color(0xFFD7CCC8), RoundedCornerShape(30.dp))
                    .padding(12.dp)
            ) {
                for (i in 0..2) {
                    Row {
                        for (j in 0..2) {
                            val cell = board.first { it.row == i && it.col == j }

                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .padding(2.dp)
                                    .background(Color.White, RoundedCornerShape(12.dp))
                                    .border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(12.dp))
                                    .clickable(enabled = winner == null && !isDraw) {
                                        viewModel.onCellClick(cell)
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                when (cell.player) {
                                    Player.X -> Image(
                                        painter = painterResource(R.drawable.x),
                                        contentDescription = null,
                                        modifier = Modifier.size(60.dp)
                                    )
                                    Player.O -> Image(
                                        painter = painterResource(R.drawable.o),
                                        contentDescription = null,
                                        modifier = Modifier.size(60.dp)
                                    )
                                    null -> {}
                                }
                            }
                        }
                    }
                }
            }
        }

        GameResultOverlay(
            winner = winner,
            isDraw = isDraw,
            navController = navController,
            onResetGame = { viewModel.resetGame() }
        )
    }
}

@Composable
fun GameResultOverlay(
    winner: Player?,
    isDraw: Boolean,
    navController: NavController,
    onResetGame: () -> Unit
) {
    if (winner != null || isDraw) {

        val gold = Color(0xFFE0A52E)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(0.7f))
        ) {
            Card(
                modifier = Modifier.align(Alignment.Center),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(Color(0xFFFAFAFA)),
                elevation = CardDefaults.cardElevation(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = when {
                            winner != null -> if (winner == Player.X) "PLAYER 1 WINS" else "PLAYER 2 WINS"
                            isDraw -> "DRAW"
                            else -> ""
                        },
                        fontSize = 30.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = gold,
                        letterSpacing = 3.sp
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {

                        Button(
                            onClick = { navController.popBackStack() },
                            shape = RoundedCornerShape(50),
                            elevation = ButtonDefaults.buttonElevation(6.dp),
                            colors = ButtonDefaults.buttonColors(gold)
                        ) {
                            Text("Home", color = Color.Black)
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(Icons.Default.Home, null)
                        }

                        Button(
                            onClick = onResetGame,
                            shape = RoundedCornerShape(50),
                            elevation = ButtonDefaults.buttonElevation(6.dp),
                            colors = ButtonDefaults.buttonColors(gold)
                        ) {
                            Text("Retry", color = Color.Black)
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(Icons.Default.Refresh, null)
                        }
                    }
                }
            }
        }
    }
}