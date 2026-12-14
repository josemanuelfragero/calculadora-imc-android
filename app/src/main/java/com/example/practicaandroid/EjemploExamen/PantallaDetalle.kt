/*
 * ============================================================================
 * GUÍA RÁPIDA DE ESTE ARCHIVO (PANTALLAS SECUNDARIAS: DETALLE Y FORMULARIO)
 * ============================================================================
 * ¿PARA QUÉ SIRVE ESTE ARCHIVO?
 * Contiene las pantallas a las que navegas desde la lista principal:
 * - `PantallaDetalle`: muestra toda la información de un elemento y permite borrarlo.
 * - `PantallaCrear`: muestra un formulario con campos de texto para añadir uno nuevo.
 *
 * ¿CUÁNDO TENGO QUE VENIR AQUÍ?
 * - Cuando tengas que mostrar más campos en el detalle del elemento.
 * - Cuando tengas que añadir o quitar campos en el formulario de creación (por
 *   ejemplo, añadir un campo numérico, un Switch o un Checkbox) o validar que
 *   no guarden campos vacíos.
 *
 * ¿QUÉ TENGO QUE CAMBIAR SEGÚN EL ENUNCIADO?
 * 1. En `PantallaDetalle`: añade más `Text(...)` dentro de la `Column` para mostrar
 *    todos los atributos de tu `Elemento`.
 * 2. En `PantallaCrear`: crea una variable `var campo by remember { mutableStateOf("") }`
 *    por cada dato que pida el formulario, enlázala a un `OutlinedTextField` y
 *    pásala en la llamada `onGuardar(...)` al pulsar el botón.
 * ============================================================================
 */
package com.example.examen.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.examen.model.Elemento
import com.example.examen.ui.components.SelectorDesplegable

// PANTALLA A: Ver detalle completo de un elemento y opción de eliminar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalle(
    elemento: Elemento?,         // Puede ser null si el ID no existiera
    onVolver: () -> Unit,        // Acción para retroceder a la pantalla anterior
    onEliminar: (Int) -> Unit    // Acción para borrar este elemento de la lista global
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle") },
                navigationIcon = {
                    // Flecha atrás estándar en la esquina superior izquierda
                    IconButton(onClick = onVolver) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (elemento == null) {
                Text("Elemento no encontrado")
            } else {
                Text(text = elemento.titulo, style = MaterialTheme.typography.headlineMedium)
                Text(text = "Categoría: ${elemento.categoria}", style = MaterialTheme.typography.titleMedium)
                HorizontalDivider() // Línea separadora horizontal
                Text(text = elemento.descripcion, style = MaterialTheme.typography.bodyLarge)

                // Empuja el botón de eliminar hasta el fondo de la pantalla
                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = {
                        onEliminar(elemento.id)
                        onVolver() // Tras borrar, volvemos automáticamente a la lista
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Eliminar elemento")
                }
            }
        }
    }
}

// PANTALLA B: Formulario para crear un elemento nuevo
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaCrear(
    onGuardar: (String, String, String) -> Unit, // Envía los datos escritos hacia MainActivity
    onVolver: () -> Unit
) {
    // Variables de estado para cada campo del formulario
    var titulo by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("Periféricos") }
    var descripcion by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nuevo Elemento") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = titulo,
                onValueChange = { titulo = it },
                label = { Text("Título") },
                modifier = Modifier.fillMaxWidth()
            )
            SelectorDesplegable(
                etiqueta = "Categoría",
                opciones = listOf("Periféricos", "Pantallas", "Audio"),
                seleccionada = categoria,
                onSeleccionar = { categoria = it }
            )
            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )
            Button(
                onClick = {
                    // Validación básica: solo guarda si el título no está vacío
                    if (titulo.isNotBlank()) {
                        onGuardar(titulo, categoria, descripcion)
                        onVolver() // Cierra el formulario y vuelve al listado
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }
        }
    }
}

