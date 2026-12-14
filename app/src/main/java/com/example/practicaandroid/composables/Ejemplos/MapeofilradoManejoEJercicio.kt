package com.example.practicaandroid.composables.Ejemplos


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// =========================================================================
// 1. MODELO DE DATOS (Lo que suele venir dado en el examen)
// =========================================================================
data class Curso(
    val id: Int,
    val titulo: String,
    val categoria: String,
    val horas: Int,
    val precio: Double,
    val matriculado: Boolean
)

val catalogoCursos = listOf(
    Curso(1, "Jetpack Compose desde cero", "Android", 25, 49.99, true),
    Curso(2, "Kotlin Avanzado y Corrutinas", "Android", 30, 59.99, false),
    Curso(3, "Diseño de Interfaces Material 3", "UI/UX", 15, 29.99, false),
    Curso(4, "Arquitectura MVVM y Room", "Android", 40, 79.99, true),
    Curso(5, "Git y GitHub profesional", "Herramientas", 10, 0.0, true),
    Curso(6, "Testing en Android", "Android", 20, 39.99, false)
)

// =========================================================================
// 2. RESOLUCIÓN DEL EXAMEN (Todas las operaciones de listas)
// =========================================================================
fun resolverExamenListas(): List<String> {
    val logResultados = mutableListOf<String>()

    // --- APARTADO A: Filtrado compuesto (filter) ---
    // Enunciado típico: "Obtén los cursos de la categoría 'Android' en los que el alumno NO esté matriculado."
    val androidDisponibles = catalogoCursos.filter { curso ->
        curso.categoria == "Android" && !curso.matriculado
    }
    logResultados.add("A) Android no matriculados: ${androidDisponibles.map { it.titulo }}")


    // --- APARTADO B: Ordenación (sortedBy / sortedByDescending) ---
    // Enunciado típico: "Ordena los cursos disponibles de menor a mayor precio."
    val ordenadosPorPrecio = androidDisponibles.sortedBy { it.precio }
    logResultados.add("B) Ordenados por precio: ${ordenadosPorPrecio.map { "${it.titulo} (${it.precio}€)" }}")


    // --- APARTADO C: Mapeo y transformación de objetos (map + copy) ---
    // Enunciado típico: "Aplica un 20% de descuento a los cursos de pago en los que NO estás matriculado."
    // IMPORTANTE: Usamos .copy() porque las propiedades de un data class suelen ser inmutables (val).
    val cursosConDescuento = catalogoCursos
        .filter { !it.matriculado && it.precio > 0.0 }
        .map { curso ->
            curso.copy(precio = curso.precio * 0.80)
        }
    logResultados.add("C) Con 20% dto: ${cursosConDescuento.map { "${it.titulo}: ${String.format("%.2f", it.precio)}€" }}")


    // --- APARTADO D: Extracción de valores únicos para DropdownMenu (map + distinct) ---
    // Enunciado típico: "Obtén una lista de Strings con las categorías disponibles sin repetir para rellenar un desplegable."
    val categoriasParaMenu: List<String> = catalogoCursos
        .map { it.categoria } // Primero pasamos de List<Curso> a List<String>
        .distinct()           // Eliminamos los repetidos ("Android" aparecía 4 veces)
    logResultados.add("D) Categorías únicas: $categoriasParaMenu")


    // --- APARTADO E: Búsqueda segura por ID para Navegación (find) ---
    // Enunciado típico: "Al pulsar un item recibes el id = 4. Recupera el curso de forma segura sin que crashee si no existe."
    val idRecibidoPorNavigation = 4
    val cursoEncontrado: Curso? = catalogoCursos.find { it.id == idRecibidoPorNavigation }
    // Usamos el operador Elvis (?:) para evitar NullPointerException (la app no debe crashear en ejecución)
    val textoDetalle = cursoEncontrado?.titulo ?: "Error: Curso no encontrado"
    logResultados.add("E) Búsqueda ID 4: $textoDetalle")


    // --- APARTADO F: Actualización inmutable en estado de Compose (map + if) ---
    // Enunciado típico: "El usuario pulsa 'Matricularse' en el curso con id = 2. Devuelve una nueva lista con ese estado actualizado."
    // En Compose, actualizar una lista así provoca la recomposición automática de la UI.
    val idAMatricular = 2
    val listaActualizadaUI = catalogoCursos.map { curso ->
        if (curso.id == idAMatricular) {
            curso.copy(matriculado = true) // Modificamos solo el que coincide
        } else {
            curso // El resto se quedan intactos
        }
    }
    val estadoCurso2 = listaActualizadaUI.find { it.id == 2 }?.matriculado
    logResultados.add("F) Curso 2 matriculado ahora es: $estadoCurso2")


    // --- APARTADO G: Cálculos agregados (sumOf / count / any) ---
    // Enunciado típico: "Calcula el total de horas de los cursos en los que ya estás matriculado."
    val totalHorasMatriculadas = catalogoCursos
        .filter { it.matriculado }
        .sumOf { it.horas }
    logResultados.add("G) Total horas matriculadas: $totalHorasMatriculadas h")

    return logResultados
}

// =========================================================================
// 3. PREVIEW PARA QUE LO VEAS COMPILADO DIRECTAMENTE EN ANDROID STUDIO
// =========================================================================
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewExamenListas() {
    val resultados = resolverExamenListas()
    Column(modifier = Modifier.padding(16.dp)) {
        resultados.forEach { linea ->
            Text(
                text = linea,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
    }
}