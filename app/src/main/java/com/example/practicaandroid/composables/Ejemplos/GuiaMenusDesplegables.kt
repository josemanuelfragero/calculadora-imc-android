package com.example.practicaandroid.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/* ============================================================================
 * GUÍA DE EXAMEN: MENÚS DESPLEGABLES (DropdownMenu y ExposedDropdownMenuBox)
 * ============================================================================
 * 3 CLAVES DE EXAMEN:
 * 1. ESTADO DE APERTURA (expanded):
 *    - Todo menú desplegable necesita un Boolean: var expandido by remember { mutableStateOf(false) }
 *    - Cuando pulsas el botón/caja -> expandido = true.
 *    - Cuando pulsas una opción o fuera del menú (onDismissRequest) -> expandido = false.
 * 2. ExposedDropdownMenuBox (Selector de opciones tipo formulario):
 *    - Es el estándar en Material 3 para elegir una categoría o filtro.
 *    - Lleva dentro un OutlinedTextField con readOnly = true (para que el usuario
 *      no escriba a mano, solo elija de la lista) y Modifier.menuAnchor(...).
 * 3. DropdownMenu clásico (Menú de 3 puntos en TopAppBar):
 *    - Debe ir siempre envuelto dentro de un Box { ... } junto al IconButton que lo abre,
 *      para que el menú sepa exactamente debajo de qué botón desplegarse.
 * ============================================================================ */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaMenusDesplegables() {
    val opcionesCategorias = listOf("Todas", "Periféricos", "Pantallas", "Accesorios")

    // =========================================================================
    // EJEMPLO A: ExposedDropdownMenuBox (Selector tipo formulario / filtro)
    // =========================================================================
    var menuFormularioExpandido by remember { mutableStateOf(false) }
    var categoriaSeleccionada by remember { mutableStateOf(opcionesCategorias[0]) }

    // =========================================================================
    // EJEMPLO B: DropdownMenu clásico (Menú de 3 puntos)
    // =========================================================================
    var menuTresPuntosExpandido by remember { mutableStateOf(false) }
    var ultimaAccion by remember { mutableStateOf("Ninguna") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // --- BLOQUE A: SELECTOR DE CATEGORÍA ---
        Text(text = "1. Selector tipo Formulario (ExposedDropdownMenuBox):")

        ExposedDropdownMenuBox(
            expanded = menuFormularioExpandido,
            onExpandedChange = { menuFormularioExpandido = !menuFormularioExpandido }
        ) {
            OutlinedTextField(
                value = categoriaSeleccionada,
                onValueChange = {}, // Vacío porque readOnly = true
                readOnly = true,    // Impide abrir el teclado; solo despliega opciones
                label = { Text("Categoría") },
                // Pinta la flechita hacia arriba/abajo automáticamente
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = menuFormularioExpandido)
                },
                // ANCLA OBLIGATORIA: Conecta el TextField con el menú desplegable
                modifier = Modifier
                    .menuAnchor(type = MenuAnchorType.PrimaryNotEditable)
                    .fillMaxWidth()
            )

            // Lista de opciones que se despliega
            ExposedDropdownMenu(
                expanded = menuFormularioExpandido,
                onDismissRequest = { menuFormularioExpandido = false }
            ) {
                opcionesCategorias.forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(text = opcion) },
                        onClick = {
                            categoriaSeleccionada = opcion   // Guardamos la elegida
                            menuFormularioExpandido = false   // Cerramos el menú
                        }
                    )
                }
            }
        }

        // --- BLOQUE B: MENÚ DE 3 PUNTOS (Típico de TopAppBar) ---
        Text(text = "2. Menú de opciones (DropdownMenu en Box):")

        // El Box ancla la posición del menú justo debajo del IconButton
        Box {
            IconButton(onClick = { menuTresPuntosExpandido = true }) {
                Icon(imageVector = Icons.Default.MoreVert, contentDescription = "Más opciones")
            }

            DropdownMenu(
                expanded = menuTresPuntosExpandido,
                onDismissRequest = { menuTresPuntosExpandido = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Ordenar por precio") },
                    onClick = {
                        ultimaAccion = "Ordenado por precio"
                        menuTresPuntosExpandido = false
                    }
                )
                DropdownMenuItem(
                    text = { Text("Restablecer filtros") },
                    onClick = {
                        categoriaSeleccionada = "Todas"
                        ultimaAccion = "Filtros restablecidos"
                        menuTresPuntosExpandido = false
                    }
                )
            }
        }

        Text(text = "Última acción ejecutada: $ultimaAccion")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMenusDesplegables() {
    PantallaMenusDesplegables()
}
