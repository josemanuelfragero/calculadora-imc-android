/*
 * ============================================================================
 * GUÍA RÁPIDA DE ESTE ARCHIVO (PANTALLA PRINCIPAL: BUSCADOR + FILTROS + LISTA)
 * ============================================================================
 * ¿PARA QUÉ SIRVE ESTE ARCHIVO?
 * Es la pantalla principal de la aplicación. Combina la estructura general
 * (`Scaffold`), una barra superior (`TopAppBar`), controles de filtrado y la
 * lista desplazable (`LazyColumn`).
 *
 * ¿CUÁNDO TENGO QUE VENIR AQUÍ?
 * Cuando te pidan:
 * - "Mostrar un listado de elementos".
 * - "Filtrar la lista por texto, por categoría, o mostrar solo favoritos".
 * - "Añadir un botón flotante (+) para crear un nuevo registro".
 *
 * ¿QUÉ TENGO QUE CAMBIAR SEGÚN EL ENUNCIADO?
 * 1. Las categorías del filtro: cambia `val categorias = listOf(...)` por las
 *    que diga el examen (deja siempre `"Todas"` la primera para poder ver todo).
 * 2. La condición de filtrado (`val listaFiltrada = elementos.filter { ... }`):
 *    si te piden filtrar por otro campo (ej. precio máximo o solo favoritos),
 *    añade esa condición booleana dentro del `filter`.
 * 3. Si NO te piden buscador o desplegable, simplemente borra el `OutlinedTextField`
 *    o el `SelectorDesplegable` de dentro de la `Column`, y deja solo el `LazyColumn`.
 * ============================================================================
 */
package com.example.examen.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.examen.model.Elemento
import com.example.examen.ui.components.SelectorDesplegable
import com.example.examen.ui.components.TarjetaElemento

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLista(
    elementos: List<Elemento>,          // Lista completa que viene desde MainActivity
    onIrADetalle: (Int) -> Unit,        // Evento: el usuario pulsó una tarjeta (pasa su ID)
    onIrACrear: () -> Unit,             // Evento: el usuario pulsó el botón '+'
    onToggleFavorito: (Int) -> Unit     // Evento: el usuario pulsó el corazón (pasa su ID)
) {
    // ESTADOS LOCALES DE LA PANTALLA (se guardan mientras estés en esta pantalla)
    var textoBusqueda by remember { mutableStateOf("") }
    var categoriaSeleccionada by remember { mutableStateOf("Todas") }
    val categorias = listOf("Todas", "Periféricos", "Pantallas", "Audio")

    // LÓGICA DE FILTRADO: se recalcula automáticamente cada vez que escribes o cambias categoría
    val listaFiltrada = elementos.filter { item ->
        val coincideTexto = item.titulo.contains(textoBusqueda, ignoreCase = true)
        val coincideCategoria = categoriaSeleccionada == "Todas" || item.categoria == categoriaSeleccionada
        coincideTexto && coincideCategoria
    }

    // ESTRUCTURA BASE DE PANTALLA MATERIAL 3
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Catálogo") })
        },
        floatingActionButton = {
            // Botón redondo abajo a la derecha para crear un nuevo elemento
            FloatingActionButton(onClick = onIrACrear) {
                Icon(Icons.Default.Add, contentDescription = "Añadir")
            }
        }
    ) { innerPadding ->
        // IMPORTANTE: Aplicar siempre `innerPadding` para que la TopAppBar no tape el contenido
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp) // Separación automática entre elementos
        ) {
            // 1. Buscador por texto
            OutlinedTextField(
                value = textoBusqueda,
                onValueChange = { textoBusqueda = it },
                label = { Text("Buscar por título...") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // 2. Desplegable de categorías
            SelectorDesplegable(
                etiqueta = "Categoría",
                opciones = categorias,
                seleccionada = categoriaSeleccionada,
                onSeleccionar = { categoriaSeleccionada = it }
            )

            // 3. Lista dinámica (solo renderiza lo que cabe en pantalla)
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // `key = { it.id }` mejora el rendimiento y evita fallos al borrar/actualizar filas
                items(listaFiltrada, key = { it.id }) { elemento ->
                    TarjetaElemento(
                        elemento = elemento,
                        onClick = { onIrADetalle(elemento.id) },
                        onToggleFavorito = { onToggleFavorito(elemento.id) }
                    )
                }
            }
        }
    }
}
