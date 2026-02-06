package com.ebc.horoscopo_basic.ui.custom_components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import com.ebc.horoscopo_basic.viewmodel.HoroscopoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HoroscopoScreen(vm: HoroscopoViewModel) {
    val state by vm.uiState.collectAsState()

    var openPicker by remember { mutableStateOf(false) }

    // Estado del DatePicker (Material3)
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = System.currentTimeMillis()
    )

    Scaffold(
        topBar = { TopAppBar(title = { Text("Horóscopo por fecha") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Fecha seleccionada: ${state.fechaLabel}")

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = { openPicker = true }) {
                    Text("Elegir fecha")
                }

                Button(
                    onClick = { vm.consultarHoroscopo() },
                    enabled = !state.cargando
                ) {
                    Text(if (state.cargando) "Consultando..." else "Ver horóscopo")
                }
            }

            if (state.error != null) {
                AssistChip(onClick = {}, label = { Text(state.error!!) })
            }

            if (state.resultado.isNotBlank()) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = state.resultado,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            if (state.cargando) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) { CircularProgressIndicator() }
            }
        }
    }

    if (openPicker) {
        DatePickerDialog(
            onDismissRequest = { openPicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        val millis = datePickerState.selectedDateMillis
                        if (millis != null) {
                            // Convierte millis -> día/mes para el servicio
                            val tz = TimeZone.getDefault()
                            val cal = java.util.Calendar.getInstance(tz).apply { timeInMillis = millis }
                            val dia = cal.get(java.util.Calendar.DAY_OF_MONTH)
                            val mes = cal.get(java.util.Calendar.MONTH) + 1

                            // Solo para mostrar: dd/MM/yyyy (incluye año)
                            val label = SimpleDateFormat("dd/MM/yyyy", Locale("es", "MX"))
                                .format(Date(millis))

                            vm.setFecha(dia = dia, mes = mes, label = label)
                        }
                        openPicker = false
                    }
                ) { Text("Aceptar") }
            },
            dismissButton = {
                TextButton(onClick = { openPicker = false }) { Text("Cancelar") }
            }
        ) {
            DatePicker(
                state = datePickerState,
                showModeToggle = true
            )
        }
    }
}
