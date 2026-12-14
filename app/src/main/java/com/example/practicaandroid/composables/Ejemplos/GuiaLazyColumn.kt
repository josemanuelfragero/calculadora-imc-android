package com.example.practicaandroid.composables.Ejemplos

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/* ============================================================================
 * GUÍA DE EXAMEN: LAZYCOLUMNS PARA MOSTRAR LISTAS DE OBJETOS MODELO
 * ============================================================================
 * 5 CLAVES QUE SIEMPRE ENTRAN EN EL EXAMEN:
 * 1. POR QUÉ LAZYCOLUMN Y NO COLUMN:
 *    - Una Column normal dibuja TODOS los elementos de golpe (si hay 500, la app
 *      va lenta o se cierra) y NO tiene scroll por defecto.
 *    - LazyColumn solo dibuja los elementos visibles en pantalla y recicla los
 *      demás al hacer scroll (equivale al antiguo RecyclerView).
 * 2. EL IMPORT CORRECTO DE items():
 *    - ¡CUIDADO! Dentro de LazyColumn escribe items(lista) { item -> ... }.
 *    - Al importar items, elige SIEMPRE:
 *      import androidx.compose.foundation.lazy.items
 *    - NUNCA elijas items(count: Int) por error si le pasas una List<Objeto>,
 *      o te dará error de tipos.
 * 3. EL PARÁMETRO key = { it.id }:
 *    - Siempre que tu objeto modelo tenga un identificador único (id), pásalo en:
 *      items(items = lista, key = { it.id }) { ... }
 *    - Sirve para que Compose identifique cada fila si borras, ordenas o añades
 *      elementos sin perder el estado ni hacer parpadeos raros.
 * 4. ESPACIADOS (contentPadding vs verticalArrangement):
 *    - contentPadding = PaddingValues(16.dp): Da margen por fuera de la lista SIN
 *      cortar los elementos al hacer scroll hasta arriba o abajo del todo.
 *    - verticalArrangement = Arrangement.spacedBy(8.dp): Separa cada tarjeta entre sí.
 * 5. REGLA ANTI-CRASH DE SCROLL ANIDADO:
 *    - NUNCA metas una LazyColumn dentro de una Column con .verticalScroll(...)
 *      sin darle una altura fija, porque Android Studio lanzará una excepción:
 *      "Vertically scrollable component was measured with an infinity maximum height".
 *    - Si tienes cabecera + lista, mete la cabecera dentro de un bloque item { ... }
 *      de la propia LazyColumn, o usa Modifier.weight(1f) en la LazyColumn.
 * ============================================================================ */

// 1. MODELO DE DATOS DE EJEMPLO
data class AlumnoExamen(
    val id: Int,
    val nombre: String,
    val ciclo: String,
    val notaMedia: Double
)

// ============================================================================
// 2. COMPOSABLE PRINCIPAL CON LAZYCOLUMN
// ============================================================================
@Composable
fun ListaAlumnosScreen(
    alumnos: List<AlumnoExamen>,
    // Callbacks típicos de examen para conectar con Navigation 3 o borrar de la lista
    onAlumnoClick: (Int) -> Unit = {},
    onEliminarAlumno: (AlumnoExamen) -> Unit = {}
) {
    // TRUCO EXAMEN: Si la lista está vacía (por ejemplo, tras filtrar en un TextField),
    // muestra un mensaje amigable en lugar de dejar la pantalla en blanco.
    if (alumnos.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "No hay elementos para mostrar",
                style = MaterialTheme.typography.bodyLarge
            )
        }
        return // Salimos de la función para no pintar la LazyColumn vacía
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        // Margen exterior que respeta el scroll en los bordes superior e inferior
        contentPadding = PaddingValues(16.dp),
        // Separación automática de 10.dp entre cada elemento de la lista
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // BLOQUE A: item { ... } (Para pintar un elemento único, como una cabecera)
        item {
            Text(
                text = "Listado de Alumnos (${alumnos.size})",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }

        // BLOQUE B: items(...) { ... } (Para recorrer la List<AlumnoExamen>)
        // IMPORTANTE: Usa el import androidx.compose.foundation.lazy.items
        items(
            items = alumnos,
            key = { alumno -> alumno.id } // Clave única obligatoria para rendimiento y borrado seguro
        ) { alumno ->
            // Llamamos a un Composable separado para dibujar cada fila (buena práctica de examen)
            AlumnoItemCard(
                alumno = alumno,
                onClick = { onAlumnoClick(alumno.id) },
                onDelete = { onEliminarAlumno(alumno) }
            )
        }
    }
}

// ============================================================================
// 3. COMPOSABLE PARA CADA FILA / TARJETA DE LA LISTA
// ============================================================================
@Composable
fun AlumnoItemCard(
    alumno: AlumnoExamen,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            // Hace que toda la tarjeta sea pulsable (por ejemplo, para navegar al detalle)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Columna izquierda con los datos del objeto modelo
            // Modifier.weight(1f) hace que ocupe todo el espacio disponible sin empujar
            // el botón de borrar fuera de la pantalla si el nombre es muy largo
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = alumno.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${alumno.ciclo} • Nota: ${alumno.notaMedia}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Botón derecho para acción rápida sobre ese objeto modelo concreto
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar ${alumno.nombre}",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

// ============================================================================
// 4. PREVIEW PARA VER LA LISTA EN ANDROID STUDIO
// ============================================================================
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewLazyColumnAlumnos() {
    val datosPrueba = listOf(
        AlumnoExamen(1, "Jose García", "2º DAM", 8.75),
        AlumnoExamen(2, "Laura Martínez", "2º DAM", 9.10),
        AlumnoExamen(3, "Carlos López", "1º DAW", 7.40),
        AlumnoExamen(4, "Ana Sánchez", "2º ASIR", 8.20)
    )
    ListaAlumnosScreen(alumnos = datosPrueba)
}

