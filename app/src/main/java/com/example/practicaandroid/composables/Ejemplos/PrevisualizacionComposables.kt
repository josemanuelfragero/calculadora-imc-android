package com.example.practicaandroid.composables.Ejemplos

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp

/* ============================================================================
 * GUÍA DE EXAMEN: PREVISUALIZACIÓN DE COMPOSABLES Y PreviewParameterProvider
 * ============================================================================
 * 4 CLAVES QUE SIEMPRE ENTRAN EN EL EXAMEN:
 * 1. REGLA DE ORO DE @Preview:
 *    - Una función marcada con @Preview NO puede recibir parámetros normales
 *      sin valor por defecto (ej: @Preview fun MiVista(item: Producto) DA ERROR
 *      de compilación porque Android Studio no sabe qué dato inventarse).
 *    - SOLUCIÓN 1: Dar valores por defecto en el Composable o crear una función
 *      wrapper sin parámetros que llame a tu Composable con datos falsos.
 *    - SOLUCIÓN 2 (La que pide este punto del temario): Usar @PreviewParameter
 *      junto con una clase que implemente PreviewParameterProvider<T>.
 *
 * 2. QUÉ ES UN PreviewParameterProvider<T>:
 *    - Es una clase que genera una secuencia de datos de prueba (sequenceOf(...))
 *      para que Android Studio renderice AUTOMÁTICAMENTE varias previews a la vez
 *      (una por cada elemento de la secuencia: ej. caso normal, texto muy largo,
 *      lista vacía, sin stock, etc.).
 *    - Ventaja en examen: No ensucias tu código de producción con datos falsos y
 *      pruebas varios casos límite de golpe.
 *
 * 3. PARÁMETROS ÚTILES DE @Preview:
 *    - showBackground = true -> Pone fondo blanco (si no, es transparente y no se lee).
 *    - showSystemUi = true   -> Muestra el marco completo del móvil (hora, batería, barra).
 *    - name = "..."          -> Pone título a cada ventana de preview en Split.
 *    - locale = "en"         -> Fuerza el idioma para probar strings.xml traducidos.
 *    - uiMode = Configuration.UI_MODE_NIGHT_YES -> Prueba el modo oscuro.
 *
 * 4. MULTIPREVIEWS (Anotaciones personalizadas):
 *    - Puedes apilar varias @Preview encima de una misma función o crear tu propia
 *      anotación (ej: @PreviewClaroOscuro) para reutilizarla en todas tus pantallas.
 * ============================================================================ */

// 1. MODELO DE DATOS DE EJEMPLO
data class Videojuego(
    val id: Int,
    val titulo: String,
    val estudio: String,
    val precio: Double,
    val disponible: Boolean
)

// ============================================================================
// 2. COMPOSABLE QUE QUEREMOS PREVISUALIZAR (Recibe el modelo por parámetro)
// ============================================================================
@Composable
fun TarjetaVideojuego(
    juego: Videojuego,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = juego.titulo,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Estudio: ${juego.estudio}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = if (juego.disponible) "Precio: ${juego.precio} €" else "AGOTADO",
                color = if (juego.disponible) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.error
                },
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

// ============================================================================
// 3. PROVEEDOR DE PARÁMETROS DE PREVISUALIZACIÓN (PreviewParameterProvider)
// ============================================================================
// Implementa la interfaz PreviewParameterProvider<TipoDeDatoQueInyecta>
class ProveedorVideojuegosPreview : PreviewParameterProvider<Videojuego> {

    // Sobrescribimos 'values' devolviendo una Sequence<Videojuego> con los casos a probar.
    // Android Studio dibujará una Preview independiente por cada elemento de esta secuencia.
    override val values: Sequence<Videojuego> = sequenceOf(
        // Caso 1: Producto estándar disponible
        Videojuego(
            id = 1,
            titulo = "Persona 3 Reload",
            estudio = "Atlus",
            precio = 69.99,
            disponible = true
        ),
        // Caso 2: Producto agotado (para comprobar el texto rojo)
        Videojuego(
            id = 2,
            titulo = "Baldur's Gate 3",
            estudio = "Larian Studios",
            precio = 59.99,
            disponible = false
        ),
        // Caso 3: Título extremadamente largo (para comprobar que no rompe el diseño)
        Videojuego(
            id = 3,
            titulo = "The Legend of Heroes: Trails into Reverie Deluxe Edition",
            estudio = "Nihon Falcom",
            precio = 49.99,
            disponible = true
        )
    )
}

// ============================================================================
// 4. USO DEL PROVEEDOR EN LA @Preview
// ============================================================================
// Fíjate: Aquí SÍ podemos poner un parámetro en la @Preview porque lleva
// la anotación @PreviewParameter(NuestraClaseProveedor::class)
@Preview(showBackground = true, name = "Caso con Provider")
@Composable
fun PreviewTarjetaConProvider(
    @PreviewParameter(ProveedorVideojuegosPreview::class) juegoDePrueba: Videojuego
) {
    // En el panel Split verás 3 tarjetas distintas generadas automáticamente
    TarjetaVideojuego(juego = juegoDePrueba)
}

// ============================================================================
// 5. BONUS DE EXAMEN: PROVEEDOR PARA UNA LISTA COMPLETA (List<Videojuego>)
// ============================================================================
// Si quieres previsualizar una LazyColumn entera, el tipo genérico es List<Videojuego>
class ProveedorListaVideojuegos : PreviewParameterProvider<List<Videojuego>> {
    override val values: Sequence<List<Videojuego>> = sequenceOf(
        // Escenario A: Lista con elementos
        listOf(
            Videojuego(1, "Elden Ring", "FromSoftware", 59.99, true),
            Videojuego(2, "Hollow Knight", "Team Cherry", 14.99, true)
        ),
        // Escenario B: Lista vacía (para comprobar nuestro estado vacío / empty state)
        emptyList()
    )
}

@Preview(showBackground = true, name = "Lista Completa vs Vacía")
@Composable
fun PreviewListaConProvider(
    @PreviewParameter(ProveedorListaVideojuegos::class) listaJuegos: List<Videojuego>
) {
    Column {
        if (listaJuegos.isEmpty()) {
            Text(text = "Lista vacía correctamente gestionada", modifier = Modifier.padding(16.dp))
        } else {
            listaJuegos.forEach { TarjetaVideojuego(juego = it) }
        }
    }
}

// ============================================================================
// 6. BONUS DE EXAMEN: MULTIPREVIEW (Modo Claro + Modo Oscuro a la vez)
// ============================================================================
@Preview(name = "Modo Claro", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "Modo Oscuro", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
annotation class PreviewClaroOscuro

@PreviewClaroOscuro
@Composable
fun PreviewTemaCompleto() {
    // Surface aplica el color de fondo del tema (blanco en claro, gris oscuro en noche)
    Surface {
        TarjetaVideojuego(
            juego = Videojuego(1, "Deadlock", "Valve", 0.0, true)
        )
    }
}

