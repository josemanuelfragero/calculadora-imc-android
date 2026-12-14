package com.example.practicaandroid.composables.Ejemplos


data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    val categoria: String,
    val enStock: Boolean
)

val listaProductos = listOf(
    Producto(1, "Teclado Mecánico", 85.0, "Periféricos", true),
    Producto(2, "Ratón Inalámbrico", 45.0, "Periféricos", false),
    Producto(3, "Monitor 27\"", 220.0, "Pantallas", true),
    Producto(4, "Alfombrilla XL", 18.0, "Accesorios", true)
)


//1.---filtrado
/*
* Sirve para quedarte solo con los
* elementos que cumplen una condición. Devuelve una
* nueva lista sin modificar la original.
*
* */

// Quedarse solo con los que tienen stock
val disponibles = listaProductos.filter { it.enStock }

// Filtrar por texto de búsqueda (ignorando mayúsculas/minúsculas)
val textoBusqueda = "teclado"
val resultados = listaProductos.filter {
    it.nombre.contains(textoBusqueda, ignoreCase = true)
}


//2.---Mapeo
/*Transforma cada elemento de la lista en otra cosa (otro objeto, un
String, un cálculo, etc.). La lista resultante
tiene exactamente el mismo tamaño que la original. */

// Obtener una List<String> solo con los nombres (muy útil para DropdownMenus)
val nombres: List<String> = listaProductos.map { it.nombre }

// Transformar los objetos aplicando un 10% de descuento con .copy()
val productosRebajados = listaProductos.map { producto ->
    producto.copy(precio = producto.precio * 0.90)
}


//3.---fin,firsOrNull
/*Cuando haces clic en un elemento de una LazyColumn y
pasas su id a otra pantalla mediante Navigation,
necesitas recuperar el objeto completo a partir de ese id.*/

val idRecibido = 3
// Devuelve el Producto con id 3, o null si no existe (evita crashes)
val productoSeleccionado: Producto? = listaProductos.find { it.id == idRecibido }


//4. ---Ordenación sortedBy, sortedByDescending
//Para ordenar la lista antes de pintarla en pantalla.

// De más barato a más caro
val porPrecioAsc = listaProductos.sortedBy { it.precio }

// De más caro a más barato
val porPrecioDesc = listaProductos.sortedByDescending { it.precio }


/*5. Agrupación y Eliminación de duplicados (distinct, groupBy)
Muy útil si tienes que llenar un menú desplegable
con las categorías disponibles sin que se repitan.
*/

// Sacar categorías únicas: ["Periféricos", "Pantallas", "Accesorios"]
val categoriasUnicas: List<String> = listaProductos
    .map { it.categoria }
    .distinct()


/*6. Encadenamiento de operaciones (El combo de examen)
En la práctica casi siempre vas a encadenar varias operaciones seguidas.
En Compose, además, si esto depende de un estado (como un TextField de búsqueda),
conviene envolverlo en un remember:*/

val productosFiltradosYOrdenados = listaProductos
    .filter { it.enStock && it.precio < 100.0 } // 1. Filtra
    .sortedBy { it.precio }                     // 2. Ordena
    .map { "${it.nombre} - ${it.precio}€" }     // 3. Formatea a texto

/*7. Modificación de listas mutables (Añadir / Borrar / Actualizar)
Si el examen te pide añadir un elemento desde un TextField o borrarlo al pulsar un icono en la
lista, recuerda que en Compose se usa mutableStateListOf (o una lista dentro de mutableStateOf):*/



// Añadir
/*
Si el examen te pide añadir un elemento desde un
TextField o borrarlo al pulsar un icono en la lista, recuerda que en
Compose se usa mutableStateListOf (o una lista dentro de mutableStateOf):
listaMutable.add(nuevoProducto)

// Borrar por condición
listaMutable.removeAll { it.id == idABorrar }

// Actualizar un elemento concreto (usando map)
val listaActualizada = listaInmutable.map {
    if (it.id == idEditar) it.copy(enStock = !it.enStock) else it
}*/