/*
 * ============================================================================
 * GUÍA RÁPIDA DE ESTE ARCHIVO (PIEZAS REUTILIZABLES DE INTERFAZ)
 * ============================================================================
 * ¿PARA QUÉ SIRVE ESTE ARCHIVO?
 * Guarda piezas visuales (tarjetas, desplegables, botones) para no ensuciar tus
 * pantallas principales con cientos de líneas de diseño.
 *
 * ¿CUÁNDO TENGO QUE VENIR AQUÍ?
 * - Cuando necesites cambiar qué información se muestra dentro de cada fila/tarjeta
 *   del LazyColumn (por ejemplo: añadir un precio, una fecha o un icono distinto).
 * - Cuando el examen te pida un menú desplegable (Spinner / Dropdown) para elegir
 *   una categoría o filtrar datos.
 *
 * ¿QUÉ TENGO QUE CAMBIAR SEGÚN EL ENUNCIADO?
 * 1. En `TarjetaElemento`: cambia los `Text(...)` de dentro de la `Column` para
 *    pintar los campos que pida el examen (`elemento.precio`, `elemento.autor`, etc.).
 *    Si no te piden favoritos, simplemente borra el `IconButton` de la derecha.
 * 2. En `SelectorDesplegable`: NO lo toques por dentro. Ya funciona perfectamente
 *    tal cual está. Solo llámalo desde tu pantalla pasándole la lista de opciones.
 * ============================================================================
 */
package com.example.examen.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.examen.model.Elemento

// Dibuja una tarjeta individual para cada fila del listado
@Composable
fun TarjetaElemento(
    elemento: Elemento,
    onClick: () -> Unit,           // Qué pasa al pulsar toda la tarjeta (ir al detalle)
    onToggleFavorito: () -> Unit   // Qué pasa al pulsar el corazón
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() } // Hace que toda la tarjeta sea pulsable
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp), // Margen interior para que el texto no toque los bordes
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Bloque izquierdo con los textos apilados en vertical
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = elemento.titulo,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = elemento.categoria,
                    style = MaterialTheme.typography.labelMedium
                )
            }

            // Botón derecho para marcar/desmarcar favorito
            IconButton(onClick = onToggleFavorito) {
                Icon(
                    imageVector = if (elemento.favorito) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorito"
                )
            }
        }
    }
}

// Menú desplegable estándar de Material 3 (reutilizable para filtros y formularios)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectorDesplegable(
    etiqueta: String,                 // Texto flotante del campo (ej: "Categoría")
    opciones: List<String>,           // Lista de opciones a elegir
    seleccionada: String,             // Opción marcada actualmente
    onSeleccionar: (String) -> Unit,  // Avisa al padre cuando el usuario elige una
    modifier: Modifier = Modifier
) {
    // Controla si el desplegable está abierto o cerrado
    var expandido by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expandido,
        onExpandedChange = { expandido = !expandido },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = seleccionada,
            onValueChange = {},
            readOnly = true, // Impide que el usuario escriba texto a mano; obliga a elegir
            label = { Text(etiqueta) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido) },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable) // Ancla el menú al campo de texto
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expandido,
            onDismissRequest = { expandido = false } // Se cierra si pulsas fuera
        ) {
            opciones.forEach { opcion ->
                DropdownMenuItem(
                    text = { Text(opcion) },
                    onClick = {
                        onSeleccionar(opcion) // Devuelve la opción elegida
                        expandido = false     // Cierra el menú
                    }
                )
            }
        }
    }
}

