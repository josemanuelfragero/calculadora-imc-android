package com.example.practicaandroid.composables.Ejemplos


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practicaandroid.R
import kotlinx.coroutines.launch

// 1. ANOTACIÓN OBLIGATORIA: TopAppBar en Material 3 requiere @OptIn(ExperimentalMaterial3Api::class)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaConScaffold(
    onVolverAtras: () -> Unit = {} // Callback típico para conectar con Navigation 3
) {
    // 2. PIEZAS DEL SNACKBAR:
    // - snackbarHostState: controla la cola de mensajes
    // - scope: necesario porque showSnackbar() es una función suspend (asíncrona)
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // 3. ESTRUCTURA PRINCIPAL: Scaffold
    Scaffold(
        modifier = Modifier.fillMaxSize(),

        // HUECO A: Barra superior (TopAppBar)
        topBar = {
            TopAppBar(
                // Título (siempre desde strings.xml)
                title = {
                    Text(text = stringResource(id = R.string.titulo_app))
                },
                // Icono de la izquierda (Volver atrás)
                navigationIcon = {
                    IconButton(onClick = onVolverAtras) {
                        Icon(
                            // AutoMirrored adapta la flecha si el idioma se lee de derecha a izquierda
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                // Iconos de la derecha (Acciones rápidas)
                actions = {
                    IconButton(
                        onClick = {
                            // Lanzamos corrutina para mostrar un Snackbar simple
                            scope.launch {
                                snackbarHostState.showSnackbar("Buscando elementos...")
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = stringResource(id = R.string.desc_icono_buscar)
                        )
                    }

                    IconButton(
                        onClick = {
                            // Ejemplo de Snackbar CON BOTÓN DE ACCIÓN ("Deshacer")
                            scope.launch {
                                val resultado = snackbarHostState.showSnackbar(
                                    message = "Elemento eliminado",
                                    actionLabel = "Deshacer",
                                    duration = SnackbarDuration.Short
                                )
                                // Comprobamos si el usuario pulsó "Deshacer"
                                if (resultado == SnackbarResult.ActionPerformed) {
                                    // Aquí restaurarías el elemento
                                }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Eliminar"
                        )
                    }
                },
                // Personalización de colores (muy habitual en examen)
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },

        // HUECO B: Host del Snackbar (donde se dibuja el mensaje emergente)
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },

        // HUECO C: Botón flotante opcional (FAB)
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    scope.launch {
                        snackbarHostState.showSnackbar("Añadiendo nuevo registro...")
                    }
                }
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Añadir")
            }
        }
    ) { innerPadding ->
        // 4. CUERPO DE LA PANTALLA (Content)
        // REGLA DE ORO: Aplicar SIEMPRE .padding(innerPadding) aquí
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding) // <-- Evita que la TopAppBar tape este texto
                .padding(16.dp),       // <-- Margen interior propio de tu pantalla
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Contenido principal de la pantalla",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Si quitas .padding(innerPadding), este texto quedaría oculto debajo de la barra superior."
            )
        }
    }
}

// =============================================================================
// VARIANTE: CenterAlignedTopAppBar (Por si te piden el título centrado)
// =============================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EjemploTopBarCentrada() {
    CenterAlignedTopAppBar(
        title = { Text("Título Centrado") }
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewScaffoldCompleto() {
    PantallaConScaffold()
}