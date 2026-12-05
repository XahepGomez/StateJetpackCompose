package me.xahepgomez.statejetpackcompose

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.math.round

data class IvaUiState(
    val valorInput: String = "",
    val porcentajeInput: String = "",
    val redondear: Boolean = false,
    val valor: Double = 0.0,
    val porcentaje: Double = 0.0,
    val total: Double = 0.0,
)

class IvaViewModel : ViewModel() {

    init {
        Log.i("my-app", "IVAViewModel CREADO id =${hashCode()}")
    }

    var uiState by mutableStateOf(IvaUiState())
        private set

    fun onValorInputChange(newValor: String) {
        actualizarEstado(valorInput = newValor)
    }

    fun onPorcentajeInputChange(newPorcentaje: String) {
        actualizarEstado(porcentajeInput = newPorcentaje)
    }

    fun onRedondearChange(newRedondear: Boolean) {
        actualizarEstado(redondear = newRedondear)
    }

    private fun actualizarEstado(
        valorInput: String = uiState.valorInput,
        porcentajeInput: String = uiState.porcentajeInput,
        redondear: Boolean = uiState.redondear,
    ) {
        val valor = valorInput.toDoubleOrNull() ?: 0.0
        val porcentaje = porcentajeInput.toDoubleOrNull() ?: 0.0
        val totalSinRedondeo = valor + (valor * porcentaje / 100)
        val total = if (redondear) round(totalSinRedondeo) else totalSinRedondeo

        uiState = uiState.copy(
            valorInput = valorInput,
            porcentajeInput = porcentajeInput,
            redondear = redondear,
            valor = valor,
            porcentaje = porcentaje,
            total = total,
        )
    }
}