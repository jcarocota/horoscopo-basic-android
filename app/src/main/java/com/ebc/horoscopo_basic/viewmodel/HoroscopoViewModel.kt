package com.ebc.horoscopo_basic.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ebc.horoscopo_basic.network.Network
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class HoroscopoUiState(
    val dia: Int? = null,
    val mes: Int? = null,
    val fechaLabel: String = "Sin seleccionar",
    val resultado: String = "",
    val cargando: Boolean = false,
    val error: String? = null
)

class HoroscopoViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HoroscopoUiState())
    val uiState: StateFlow<HoroscopoUiState> = _uiState

    fun setFecha(dia: Int, mes: Int, label: String) {
        _uiState.value = _uiState.value.copy(
            dia = dia,
            mes = mes,
            fechaLabel = label,
            resultado = "",
            error = null
        )
    }

    fun consultarHoroscopo() {
        val dia = _uiState.value.dia
        val mes = _uiState.value.mes

        if (dia == null || mes == null) {
            _uiState.value = _uiState.value.copy(error = "Selecciona una fecha primero.")
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(cargando = true, error = null, resultado = "")
            try {
                val resp = Network.api.getHoroscopoPorFecha(dia, mes)
                if (resp.isSuccessful) {
                    _uiState.value = _uiState.value.copy(
                        cargando = false,
                        resultado = resp.body().orEmpty().trim()
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        cargando = false,
                        error = "Error HTTP ${resp.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    cargando = false,
                    error = "No se pudo conectar: ${e.message}"
                )
            }
        }
    }
}
