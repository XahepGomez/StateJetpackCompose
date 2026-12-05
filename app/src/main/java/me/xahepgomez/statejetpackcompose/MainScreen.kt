package me.xahepgomez.statejetpackcompose

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.xahepgomez.statejetpackcompose.ui.theme.StateJetpackComposeTheme

/**
 * Qué hace: Define la función composable principal de la pantalla (MainScreen).
 * Por qué: Separa la interfaz de usuario de MainActivity para mantener el código ordenado
 * y listo para recibir el estado más adelante.
 */
@Composable
fun MainScreen(modifier: Modifier = Modifier) {

    var contador2 by rememberSaveable { mutableStateOf(0) }

    // Qué hace: Contenedor vertical que ocupa el área disponible y centra su contenido.
    // Por qué: Permite apilar el texto y el botón uno debajo del otro en el centro de la pantalla.
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Qué hace: Muestra en pantalla el texto fijo "Contador=1".
        // Por qué: Representa visualmente el contador sin usar estado todavía, tal como se solicitó.
        Text(text = "Contador= $contador2")

        // Qué hace: Añade una separación vertical de 16 dp entre el texto y el botón.
        // Por qué: Evita que ambos elementos queden pegados y mejora la presentación visual.
        Spacer(modifier = Modifier.height(16.dp))

        // Qué hace: Dibuja un botón de Material 3 con la acción onClick vacía por ahora.
        // Por qué: Deja preparado el control visual sin agregar lógica ni estado todavía.
        Button(onClick = {
            contador2++
            Log.i("INFO", "Clic")
        }) {
            Text(text = "Incrementar")
        }
    }
}

/**
 * Qué hace: Genera una vista previa de MainScreen en Android Studio usando el tema de la app.
 * Por qué: Facilita revisar cómo queda la interfaz directamente en el editor sin ejecutar en un emulador.
 */
@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    StateJetpackComposeTheme {
        MainScreen()
    }
}
