
/*
 * ============================================================================
 * EXPLICACIÓN DE EXAMEN: ARCHIVO CENTRAL DE ESTADO Y NAVEGACIÓN (AppPrincipal.kt)
 * ============================================================================
 * Este archivo cumple dos funciones fundamentales en Jetpack Compose:
 * 1. STATE HOISTING (Elevación de estado): Mantiene los datos en un nivel superior
 *    para que todas las pantallas lean y modifiquen la misma lista.
 * 2. NAVEGACIÓN (Navigation 3): Gestiona el historial de pantallas mediante una
 *    pila (`backStack`) y decide qué pantalla dibujar en cada momento (`NavDisplay`).
 * ============================================================================
 */
package com.example.examen

// --- IMPORTS DE INTERFAZ Y ESTADO EN COMPOSE ---
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview

// --- IMPORTS OBLIGATORIOS DE NAVIGATION 3 ---
// OJO EN EL EXAMEN: No confundir con `androidx.navigation.compose` (Navigation 2).
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay

// --- IMPORTS DE TU PROPIO PROYECTO ---
import com.example.examen.model.Elemento
import com.example.examen.model.listaInicialElementos
import com.example.examen.navigation.RutaCrear
import com.example.examen.navigation.RutaDetalle
import com.example.examen.navigation.RutaLista
import com.example.examen.ui.screens.PantallaCrear
import com.example.examen.ui.screens.PantallaDetalle
import com.example.examen.ui.screens.PantallaLista

@Composable
fun AppPrincipal() {
    // ========================================================================
    // BLOQUE 1: ESTADO GLOBAL DE LOS DATOS (Fuente única de la verdad)
    // ========================================================================
    // PREGUNTA TÍPICA DE EXAMEN: ¿Por qué `remember` y `mutableStateListOf`?
    // - `remember`: Evita que la lista se reinicie cada vez que Compose redibuja la pantalla.
    // - `mutableStateListOf`: A diferencia de un `List` o `ArrayList` normal, avisa
    //   automáticamente a la interfaz cuando añades, borras o modificas un elemento,
    //   provocando una recomposición (refresco visual) inmediata.
    // - `.apply { addAll(...) }`: Carga los datos iniciales de prueba al arrancar.
    val elementos = remember {
        mutableStateListOf<Elemento>().apply { addAll(listaInicialElementos) }
    }

    // ========================================================================
    // BLOQUE 2: PILA DE NAVEGACIÓN (BackStack de Navigation 3)
    // ========================================================================
    // Funciona exactamente como una pila de platos o cartas:
    // - La pantalla inicial se pasa entre paréntesis (`RutaLista`).
    // - El elemento que está en la cima (el último de la lista) es el que ve el usuario.
    // - Al usar `rememberNavBackStack`, sobrevive incluso si giras la pantalla del móvil.
    val backStack = rememberNavBackStack(RutaLista)

    // ========================================================================
    // BLOQUE 3: ENRUTADOR VISUAL (NavDisplay)
    // ========================================================================
    // `NavDisplay` observa la pila `backStack` y renderiza la pantalla que toque.
    NavDisplay(
        // 1. Le pasamos la pila que debe vigilar:
        backStack = backStack,

        // 2. Qué ocurre cuando el usuario pulsa el botón físico/gesto "Atrás" de Android:
        //    `removeLastOrNull()` saca la pantalla actual de la cima y vuelve a la anterior.
        onBack = { backStack.removeLastOrNull() },

        // 3. `entryProvider`: Recibe la `ruta` que está en la cima de la pila y devuelve
        //    un `NavEntry(ruta)` con el `@Composable` correspondiente a esa pantalla.
        entryProvider = { ruta ->
            when (ruta) {

                // ------------------------------------------------------------
                // CASO A: PANTALLA PRINCIPAL DE LISTADO (`RutaLista`)
                // ------------------------------------------------------------
                is RutaLista -> NavEntry(ruta) {
                    PantallaLista(
                        // Pasamos la lista hacia abajo para que la pinte el LazyColumn:
                        elementos = elementos,

                        // EVENTO SUBIENDO (Callback): Cuando pulsan una tarjeta, añadimos
                        // `RutaDetalle(id)` a la pila. Como pasa a estar arriba, se abre al instante.
                        onIrADetalle = { id -> backStack.add(RutaDetalle(id)) },

                        // EVENTO SUBIENDO: Cuando pulsan el botón '+', apilamos `RutaCrear`.
                        onIrACrear = { backStack.add(RutaCrear) },

                        // EVENTO SUBIENDO: Lógica para marcar/desmarcar favorito.
                        onToggleFavorito = { id ->
                            // 1. Buscamos en qué posición de la lista está el elemento con ese ID.
                            val index = elementos.indexOfFirst { it.id == id }

                            // 2. Si existe (`index != -1`), debemos REEMPLAZAR el objeto entero
                            //    usando `.copy(...)`.
                            //    ¡ERROR CLÁSICO DE EXAMEN!: Hacer `elementos[index].favorito = true`
                            //    NO refresca la pantalla en Compose. Hay que reasignar `elementos[index] = ...`.
                            if (index != -1) {
                                val actual = elementos[index]
                                elementos[index] = actual.copy(favorito = !actual.favorito)
                            }
                        }
                    )
                }

                // ------------------------------------------------------------
                // CASO B: PANTALLA DE DETALLE (`RutaDetalle`)
                // ------------------------------------------------------------
                // Fíjate que `ruta` aquí es una `data class` que trae dentro `ruta.elementoId`.
                is RutaDetalle -> NavEntry(ruta) {
                    // Buscamos el objeto completo a partir del ID recibido en la ruta.
                    val item = elementos.find { it.id == ruta.elementoId }

                    PantallaDetalle(
                        elemento = item,
                        // Al pulsar la flecha atrás de la TopAppBar, desapilamos esta pantalla:
                        onVolver = { backStack.removeLastOrNull() },
                        // Al pulsar "Eliminar", borramos de `elementos` el que tenga ese ID:
                        onEliminar = { id -> elementos.removeAll { it.id == id } }
                    )
                }

                // ------------------------------------------------------------
                // CASO C: PANTALLA DE FORMULARIO / CREACIÓN (`RutaCrear`)
                // ------------------------------------------------------------
                is RutaCrear -> NavEntry(ruta) {
                    PantallaCrear(
                        // Recibe los textos escritos en el formulario y crea el objeto:
                        onGuardar = { titulo, categoria, desc ->
                            // Calculamos un ID nuevo buscando el máximo actual y sumando 1
                            // (si la lista estuviera vacía, `?: 0` evita fallo y empieza en 1).
                            val nuevoId = (elementos.maxOfOrNull { it.id } ?: 0) + 1
                            elementos.add(Elemento(nuevoId, titulo, categoria, desc))
                        },
                        onVolver = { backStack.removeLastOrNull() }
                    )
                }

                // Rama obligatoria del `when` en Kotlin para cubrir cualquier ruta desconocida:
                else -> NavEntry(ruta) {}
            }
        }
    )
}

// ============================================================================
// BLOQUE 4: VISTA PREVIA EN TIEMPO DE DISEÑO (@Preview)
// ============================================================================
// Permite probar toda la aplicación (incluyendo clics y navegación entre pantallas)
// dentro del panel "Split" de Android Studio sin tener que arrancar el emulador.
@Preview(showBackground = true)
@Composable
fun PreviewAppCompleta() {
    MaterialTheme {
        AppPrincipal()
    }
}