package me.xahepgomez.statejetpackcompose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.xahepgomez.statejetpackcompose.ui.theme.StateJetpackComposeTheme

@Composable
fun DiceScreen(modifier: Modifier = Modifier) {
    // Estado que guarda el número actual del dado (inicia en 1)
    var numero by rememberSaveable { mutableIntStateOf(1) }

    // Lista con los recursos de imagen correspondientes a las 6 caras del dado
    val caras = listOf(
        R.drawable.dice_1,
        R.drawable.dice_2,
        R.drawable.dice_3,
        R.drawable.dice_4,
        R.drawable.dice_5,
        R.drawable.dice_6,
    )

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Muestra la imagen de la cara según el número (índice = numero - 1)
        Image(
            painter = painterResource(id = caras[numero - 1]),
            contentDescription = "Dado mostrando el número $numero",
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Al presionar el botón, genera un número aleatorio del 1 al 6 y actualiza el estado
        Button(onClick = { numero = (1..6).random() }) {
            Text(text = "Girar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DiceScreenPreview() {
    StateJetpackComposeTheme {
        DiceScreen()
    }
}
