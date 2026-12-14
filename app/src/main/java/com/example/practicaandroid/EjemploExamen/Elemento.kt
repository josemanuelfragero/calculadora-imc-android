/*
 * ============================================================================
 * GUÍA RÁPIDA DE ESTE ARCHIVO (MODELO DE DATOS)
 * ============================================================================
 * ¿PARA QUÉ SIRVE ESTE ARCHIVO?
 * Es el punto de partida de todo el examen. Define qué "cosa" vas a manejar en
 * la aplicación (un producto, una película, un alumno, una tarea, un coche...).
 *
 * ¿CUÁNDO TENGO QUE VENIR AQUÍ?
 * Nada más leer el enunciado del examen. Es el PRIMER archivo que se edita.
 *
 * ¿QUÉ TENGO QUE CAMBIAR SEGÚN EL ENUNCIADO?
 * 1. Cambia el nombre `Elemento` por lo que pida el examen (ej: `Libro`, `Tarea`, `Juego`).
 * 2. Cambia los campos de dentro (ej: si te piden precio, añade `val precio: Double`;
 *    si te piden si está completada, añade `val completada: Boolean = false`).
 * 3. Mantén SIEMPRE un campo `val id: Int` único para cada elemento: te salvará la
 *    vida para navegar al detalle, eliminar o marcar favoritos sin errores.
 * 4. Rellena la lista de ejemplo (`listaInicialElementos`) con 3 o 4 objetos reales
 *    para que al darle a Play veas cosas en pantalla desde el segundo 1.
 * ============================================================================
 */
package com.example.examen.model

// Representa cada objeto de tu aplicación.
// Los valores con `= false` o `= ""` son valores por defecto por si no los pasas al crearlo.
data class Elemento(
    val id: Int,
    val titulo: String,
    val categoria: String,
    val descripcion: String,
    val favorito: Boolean = false
)

// Lista de datos falsos (hardcodeados) para probar la interfaz sin depender de internet ni BBDD.
val listaInicialElementos = listOf(
    Elemento(1, "Teclado Mecánico", "Periféricos", "Switches rojos y retroiluminación RGB"),
    Elemento(2, "Monitor 27 pulgadas", "Pantallas", "Panel IPS 144Hz resolución 2K"),
    Elemento(3, "Ratón Inalámbrico", "Periféricos", "Sensor óptico ligero de baja latencia"),
    Elemento(4, "Auriculares Estudio", "Audio", "Cancelación pasiva y cable desmontable")
)

