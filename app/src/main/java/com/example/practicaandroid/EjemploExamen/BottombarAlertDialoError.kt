package com.example.practicaandroid.EjemploExamen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaFacilExamen() {
    // 1. VARIABLE PARA LA BARRA DE ABAJO (0 = Inicio, 1 = Favoritos)
    var pestana by remember { mutableIntStateOf(0) }

    // 2. VARIABLE PARA ABRIR/CERRAR LA VENTANA DE CONFIRMAR BORRADO
    var abrirAlerta by remember { mutableStateOf(false) }

    // 3. VARIABLES PARA EL FORMULARIO Y EL ERROR EN ROJO
    var texto by remember { mutableStateOf("") }
    var hayError by remember { mutableStateOf(false) }

    // 4. VARIABLES PARA EL CALENDARIO
    var abrirCalendario by remember { mutableStateOf(false) }
    var fechaElegida by remember { mutableStateOf("Ninguna") }
    val estadoCalendario = rememberDatePickerState()

    Scaffold(
        // BARRA DE ARRIBA
        topBar = {
            TopAppBar(title = { Text("Mi Examen") })
        },
        // BARRA DE ABAJO (BottomBar)
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = pestana == 0,
                    onClick = { pestana = 0 },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Inicio") }
                )
                NavigationBarItem(
                    selected = pestana == 1,
                    onClick = { pestana = 1 },
                    icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
                    label = { Text("Favoritos") }
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // CAMBIA LO QUE SE VE SEGÚN LA PESTAÑA DE ABAJO
            if (pestana == 0) {
                Text("ESTÁS EN INICIO", style = MaterialTheme.typography.titleLarge)

                // CAJA DE TEXTO CON ERROR EN ROJO
                OutlinedTextField(
                    value = texto,
                    onValueChange = {
                        texto = it
                        hayError = false // Quita el rojo en cuanto escribes
                    },
                    label = { Text("Escribe algo") },
                    isError = hayError, // Si es true, se pone roja
                    supportingText = {
                        if (hayError) Text("¡No puedes dejarlo vacío!")
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                // BOTÓN PARA VALIDAR
                Button(
                    onClick = {
                        if (texto.isBlank()) {
                            hayError = true // Activa el error rojo
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Comprobar texto")
                }

                // BOTÓN PARA ABRIR EL CALENDARIO
                Button(
                    onClick = { abrirCalendario = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Fecha: $fechaElegida")
                }

                // BOTÓN PARA ABRIR LA ALERTA DE BORRAR
                Button(
                    onClick = { abrirAlerta = true },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Borrar")
                }

            } else {
                // LO QUE SE VE SI PULSAS LA PESTAÑA 1 (FAVORITOS)
                Text("ESTÁS EN FAVORITOS", style = MaterialTheme.typography.titleLarge)
            }
        }

        // --- VENTANA EMERGENTE DE CONFIRMACIÓN (AlertDialog) ---
        if (abrirAlerta) {
            AlertDialog(
                onDismissRequest = { abrirAlerta = false },
                title = { Text("¿Seguro?") },
                text = { Text("Se va a borrar el elemento.") },
                confirmButton = {
                    TextButton(onClick = {
                        texto = "" // Aquí pones lo que quieras hacer al confirmar
                        abrirAlerta = false
                    }) {
                        Text("Sí, borrar")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { abrirAlerta = false }) {
                        Text("Cancelar")
                    }
                }
            )
        }

        // --- VENTANA DEL CALENDARIO (DatePickerDialog) ---
        if (abrirCalendario) {
            DatePickerDialog(
                onDismissRequest = { abrirCalendario = false },
                confirmButton = {
                    TextButton(onClick = {
                        // Guarda los milisegundos o un texto simple si se eligió día
                        if (estadoCalendario.selectedDateMillis != null) {
                            fechaElegida = java.time.Instant.ofEpochMilli(estadoCalendario.selectedDateMillis!!)
                                .toString().substring(0, 10) // Saca "2026-11-17" sin usar SimpleDateFormat
                        }
                        abrirCalendario = false
                    }) {
                        Text("OK")
                    }
                }
            ) {
                DatePicker(state = estadoCalendario)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFacil() {
    PantallaFacilExamen()
}