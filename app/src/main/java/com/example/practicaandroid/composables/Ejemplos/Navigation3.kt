package com.example.practicaandroid.composables.Ejemplos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

/* ============================================================================
 * GUÍA DE EXAMEN: NAVEGACIÓN ENTRE PANTALLAS CON API NAVIGATION 3
 * ============================================================================
 * 4 CLAVES DE NAVIGATION 3 (MUY IMPORTANTE NO CONFUNDIRLA CON NAVIGATION 2):
 * 1. DEFINICIÓN DE RUTAS (NavKey + @Serializable):
 *    - Cada pantalla es un objeto o data class que implementa NavKey y lleva
 *      @Serializable (para que rememberNavBackStack sobreviva al girar el móvil).
 *    - Si la pantalla NO recibe datos -> data object ListaRuta : NavKey
 *    - Si la pantalla SÍ recibe datos -> data class DetalleRuta(val itemId: Int) : NavKey
 *
 * 2. LA PILA DE NAVEGACIÓN (rememberNavBackStack):
 *    - Se crea con: val backStack = rememberNavBackStack(ListaRuta)
 *    - Navegar hacia delante = añadir a la pila: backStack.add(DetalleRuta(id))
 *    - Volver atrás = quitar el último de la pila: backStack.removeLastOrNull()
 *      (Usamos removeLastOrNull() y nunca removeLast() para evitar crashes si
 *      el usuario pulsa atrás dos veces muy rápido).
 *
 * 3. EL CONTENEDOR DE PANTALLAS (NavDisplay + entryProvider):
 *    - NavDisplay recibe el backStack y un entryProvider { ... } donde registras
 *      qué Composable se dibuja para cada ruta con entry<TuRuta> { ruta -> ... }.
 * ============================================================================ */

// 1. DEFINICIÓN DE LAS RUTAS DE LA APP
@Serializable
data object RutaListado : NavKey

@Serializable
data class RutaDetalle(val productoId: Int) : NavKey

// 2. GESTOR PRINCIPAL DE NAVEGACIÓN
@Composable
fun NavegacionPrincipalApp() {
    // Creamos la pila inicializando la primera pantalla (RutaListado)
    val backStack = rememberNavBackStack(RutaListado)

    NavDisplay(
        backStack = backStack,
        // Qué ocurre cuando el usuario pulsa el botón físico/gesto "Atrás" del móvil
        onBack = { backStack.removeLastOrNull() },
        // Mapa que asocia cada clase Ruta con su pantalla @Composable
        entryProvider = entryProvider {

            // PANTALLA 1: Listado
            entry<RutaListado> {
                Column(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Pantalla 1: Listado", style = MaterialTheme.typography.headlineSmall)
                    Button(
                        onClick = {
                            // NAVEGAR A DETALLE PASANDO EL ID = 42
                            backStack.add(RutaDetalle(productoId = 42))
                        }
                    ) {
                        Text("Ir al detalle del producto 42")
                    }
                }
            }

            // PANTALLA 2: Detalle (recibe 'ruta', que es una instancia de RutaDetalle)
            entry<RutaDetalle> { ruta ->
                Column(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Leemos el parámetro recibido directamente desde ruta.productoId
                    Text(
                        text = "Pantalla 2: Detalle del ID ${ruta.productoId}",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Button(
                        onClick = {
                            // VOLVER ATRÁS DE FORMA SEGURA
                            backStack.removeLastOrNull()
                        }
                    ) {
                        Text("Volver al listado")
                    }
                }
            }
        }
    )
}