package com.example.kopapirollo

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kopapirollo.ui.theme.KopapirolloTheme
import kotlin.random.Random;

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                KoPapirOllo()
            }
        }
    }
}

private var score = 0;
private var computerGuess = "";

@Composable
fun KoPapirOllo() {
    val wins by remember { mutableStateOf(0) };
    var result by remember { mutableStateOf("") };
    var guess by remember { mutableStateOf("") };

    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxSize().padding(20.dp)){
        Text(
            text = "Kő-Papír-Olló"
        )
        Button(onClick = {guess ="kő"; result = Idk(guess) }, ) {
            Text("Kő");
        }
        Button(onClick = {guess = "papír"; result = Idk(guess) }, ) {
            Text("Papír");
        }
        Button(onClick = {guess = "olló"; result = Idk(guess) }, ) {
            Text("Olló");
        }
        Text(
            text = "Te választottad ${guess}"
        )
        Text(
            text = "Gép választása: ${computerGuess}"
        )
        Text(
            text = "Eredmény: ${result}"
        )
        Text(
            text = "Nyerések: ${score}"
        )
    }

}

fun Idk(valasztott: String): String {
    var guess = valasztott;
    var choices = listOf("kő", "papír", "olló")

    val randomInt = Random.nextInt(0,3)
    computerGuess = choices[randomInt];

    val result = when{
        guess == computerGuess -> "Döntetlen";
        guess == "kő" && computerGuess == "olló" -> "Te nyertél"
        guess == "kő" && computerGuess == "papír" -> "A gép nyert"
        guess == "papír" && computerGuess == "olló" -> "A gép nyert"
        guess == "papír" && computerGuess == "kő" -> "Te nyertél"
        guess == "olló" && computerGuess == "kő" -> "A gép nyert"
        guess == "olló" && computerGuess == "papír" -> "Te nyertél"
        else -> return "";
    }

    when(result){
        "Te nyertél" -> score++;
    }

    return result;
}