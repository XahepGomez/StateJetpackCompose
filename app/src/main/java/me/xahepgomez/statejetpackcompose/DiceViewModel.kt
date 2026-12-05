package me.xahepgomez.statejetpackcompose

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class DiceUiState(
    val numero: Int = 1,
    val lanzamientos: Int = 0,
    val conteoCaras: List<Int> = List(6) { 0 },
    val porcentajeCaras: List<Double> = List(6) { 0.0 },
)

class DiceViewModel : ViewModel() {

    init {
        Log.i("my-app", "DiceViewModel CREADO id=${hashCode()}")
    }

    var uiState by mutableStateOf(DiceUiState())
        private set

    fun onLanzar() {
        val nuevoNumero = (1..6).random()
        val nuevosLanzamientos = uiState.lanzamientos + 1

        val nuevoConteo = uiState.conteoCaras.toMutableList()
        nuevoConteo[nuevoNumero - 1] = nuevoConteo[nuevoNumero - 1] + 1

        val nuevosPorcentajes = nuevoConteo.map { veces ->
            (veces * 100.0) / nuevosLanzamientos
        }

        uiState = uiState.copy(
            numero = nuevoNumero,
            lanzamientos = nuevosLanzamientos,
            conteoCaras = nuevoConteo,
            porcentajeCaras = nuevosPorcentajes,
        )
    }

    fun onReiniciar() {
        uiState = DiceUiState()
    }
}
