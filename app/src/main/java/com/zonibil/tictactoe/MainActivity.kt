package com.zonibil.tictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme()) {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    GameScreen()
                }
            }
        }
    }
}

private val gameSaver = listSaver<Game, Any>(
    save = { game ->
        listOf(
            game.board.joinToString("") { it?.name ?: "." },
            game.turn.name,
            game.result?.name ?: "",
            game.xScore,
            game.oScore,
            game.draws,
            game.mode.name,
        )
    },
    restore = { saved ->
        Game(
            board = (saved[0] as String).map { if (it == '.') null else Mark.valueOf(it.toString()) },
            turn = Mark.valueOf(saved[1] as String),
            result = (saved[2] as String).takeIf { it.isNotEmpty() }?.let(Result::valueOf),
            xScore = saved[3] as Int,
            oScore = saved[4] as Int,
            draws = saved[5] as Int,
            mode = Mode.valueOf(saved[6] as String),
        )
    },
)

@Composable
private fun GameScreen() {
    var game by rememberSaveable(stateSaver = gameSaver) { mutableStateOf(Game()) }
    Column(
        modifier = Modifier.fillMaxSize().safeDrawingPadding().verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().widthIn(max = 480.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Spacer(Modifier.height(8.dp))
            Text("Tic-Tac-Toe", style = MaterialTheme.typography.headlineMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = game.mode == Mode.LOCAL,
                    onClick = { game = game.changeMode(Mode.LOCAL) },
                    label = { Text("Two players") },
                )
                FilterChip(
                    selected = game.mode == Mode.COMPUTER,
                    onClick = { game = game.changeMode(Mode.COMPUTER) },
                    label = { Text("Vs computer") },
                )
            }
            Text(
                text = when (game.result) {
                    Result.X_WINS -> "X wins!"
                    Result.O_WINS -> "O wins!"
                    Result.DRAW -> "It's a draw!"
                    null -> "${game.turn}'s turn"
                },
                style = MaterialTheme.typography.titleLarge,
            )
            Text(
                "X: ${game.xScore}    Draws: ${game.draws}    O: ${game.oScore}",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
            )
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                repeat(3) { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        repeat(3) { column ->
                            val index = row * 3 + column
                            val mark = game.board[index]
                            Button(
                                onClick = { game = game.play(index) },
                                enabled = mark == null && game.result == null,
                                modifier = Modifier.weight(1f).aspectRatio(1f).semantics {
                                    contentDescription = "Row ${row + 1}, column ${column + 1}: ${mark ?: "empty"}"
                                },
                                contentPadding = PaddingValues(0.dp),
                            ) {
                                Text(mark?.name ?: "", style = MaterialTheme.typography.displayMedium)
                            }
                        }
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { game = game.resetBoard() }) { Text("Reset board") }
                OutlinedButton(onClick = { game = game.resetScores() }) { Text("Reset scores") }
            }
            if (game.mode == Mode.COMPUTER) {
                Text("You are X. The computer is O.", style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}
