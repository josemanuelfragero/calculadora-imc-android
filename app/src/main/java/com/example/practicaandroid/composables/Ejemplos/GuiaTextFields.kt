package com.example.practicaandroid.composables.Ejemplos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/* ============================================================================
 * GUÍA DE EXAMEN: USO DE TEXTFIELDS PARA ENTRADA DE DATOS DEL USUARIO
 * ============================================================================
 * 4 CLAVES QUE SIEMPRE ENTRAN EN EL EXAMEN:
 * 1. ESTADO OBLIGATORIO: Un TextField NO guarda el texto por sí solo. Necesita:
 *    - value = variableDeEstado (pinta lo que hay guardado)
 *    - onValueChange = { variableDeEstado = it } (actualiza al pulsar cada tecla)
 * 2. VARIANTES:
 *    - OutlinedTextField: Caja con borde alrededor (la más usada en formularios).
 *    - TextField: Caja con fondo relleno.
 * 3. TECLADO Y LÍNEA ÚNICA:
 *    - singleLine = true: Evita que al pulsar Enter se haga un salto de línea gigante.
 *    - keyboardOptions: Configura el tipo de teclado (Number, Decimal, Password, Email...).
 * 4. VALIDACIÓN ANTI-CRASH (REQUISITO: "LA APP NO DEBE CRASHEAR EN EJECUCIÓN"):
 *    - Un TextField SIEMPRE devuelve un String.
 *    - NUNCA uses .toDouble() o .toInt() directos porque si el campo está vacío
 *      o tiene letras lanzará NumberFormatException y cerrará la app.
 *    - USA SIEMPRE .toDoubleOrNull() o .toIntOrNull().
 * ============================================================================ */

@Composable
fun PantallaFormularioTextFields(
    // Callback típico de examen para devolver los datos ya validados a la pantalla padre
    onGuardarItem: (String, Double) -> Unit = { _, _ -> }
) {
    // 1. ESTADOS DE LOS CAMPOS (Siempre se inicializan como String vacío "")
    var nombreInput by remember { mutableStateOf("") }
    var precioInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }

    // 2. CONTROL DE ERRORES Y VALIDACIONES EN TIEMPO REAL
    // Esta bandera evita que salgan errores en rojo nada más abrir la pantalla antes de escribir
    var intentoGuardar by remember { mutableStateOf(false) }

    // isBlank() devuelve true si está vacío "" o solo tiene espacios "   "
    val errorNombre = intentoGuardar && nombreInput.isBlank()

    // Conversión segura: devuelve Double si es válido, o null si está vacío/mal escrito
    val precioNumerico: Double? = precioInput.toDoubleOrNull()
    val errorPrecio = (precioInput.isNotEmpty() && precioNumerico == null) ||
            (intentoGuardar && (precioNumerico == null || precioNumerico <= 0.0))

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Nuevo Producto",
            style = MaterialTheme.typography.headlineSmall
        )

        // =====================================================================
        // EJEMPLO A: OutlinedTextField estándar (Ideal también para barras de búsqueda)
        // =====================================================================
        OutlinedTextField(
            value = nombreInput,
            onValueChange = { nuevoTexto ->
                nombreInput = nuevoTexto
                // TRUCO EXAMEN (Si fuera barra de búsqueda en una LazyColumn):
                // listaFiltrada = listaOriginal.filter { it.nombre.contains(nuevoTexto, ignoreCase = true) }
            },
            label = { Text("Nombre del producto") },        // Etiqueta que sube al borde al escribir
            placeholder = { Text("Ej: Teclado mecánico") }, // Texto guía cuando está vacío
            leadingIcon = {
                // Icono decorativo a la izquierda
                Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = null)
            },
            trailingIcon = {
                // Icono a la derecha: botón para limpiar el texto rápido si no está vacío
                if (nombreInput.isNotEmpty()) {
                    IconButton(onClick = { nombreInput = "" }) {
                        Icon(imageVector = Icons.Default.Clear, contentDescription = "Borrar texto")
                    }
                }
            },
            isError = errorNombre, // Si es true, pinta el borde y la etiqueta en rojo
            supportingText = {
                // Mensaje explicativo que aparece justo debajo de la caja
                if (errorNombre) {
                    Text(text = "El nombre no puede estar vacío")
                }
            },
            singleLine = true, // Obligatorio para que no crezca hacia abajo al pulsar Enter
            modifier = Modifier.fillMaxWidth()
        )

        // =====================================================================
        // EJEMPLO B: Entrada numérica segura (KeyboardType.Decimal / Number)
        // =====================================================================
        OutlinedTextField(
            value = precioInput,
            onValueChange = { nuevoValor ->
                // TRUCO EXAMEN: El teclado español usa coma (,) para decimales, pero Kotlin
                // necesita un punto (.) para hacer .toDoubleOrNull(). Lo reemplazamos al vuelo:
                precioInput = nuevoValor.replace(',', '.')
            },
            label = { Text("Precio (€)") },
            placeholder = { Text("0.00") },
            // Abre directamente el teclado numérico con punto decimal en el dispositivo
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            isError = errorPrecio,
            supportingText = {
                if (errorPrecio) {
                    Text(text = "Introduce un precio válido mayor que 0")
                }
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // =====================================================================
        // EJEMPLO C: TextField relleno para contraseñas / PIN
        // =====================================================================
        TextField(
            value = passwordInput,
            onValueChange = { passwordInput = it },
            label = { Text("PIN de autorización") },
            leadingIcon = {
                Icon(imageVector = Icons.Default.Lock, contentDescription = null)
            },
            // Oculta los caracteres escritos sustituyéndolos por puntos (••••)
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // =====================================================================
        // BOTÓN DE ENVÍO CON VALIDACIÓN ANTI-CRASH
        // =====================================================================
        Button(
            onClick = {
                // Activamos la validación visual por si algún campo está mal
                intentoGuardar = true

                // Comprobamos que el texto no esté vacío y que el número no sea null ni <= 0
                if (nombreInput.isNotBlank() && precioNumerico != null && precioNumerico > 0.0) {
                    // Llamamos al callback enviando el texto limpio (.trim() quita espacios sobrantes)
                    onGuardarItem(nombreInput.trim(), precioNumerico)

                    // Reseteamos el formulario tras guardar con éxito
                    nombreInput = ""
                    precioInput = ""
                    intentoGuardar = false
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Guardar Producto")
        }
    }
}

// =============================================================================
// PREVIEW INTERACTIVA: En la pestaña Split, pulsa el icono de la mano/dedo
// ("Start Interactive Mode") arriba a la derecha de la vista previa para poder
// escribir dentro de los TextFields y probar los errores sin abrir el emulador.
// =============================================================================
@Preview(showBackground = true)
@Composable
fun PreviewTextFields() {
    PantallaFormularioTextFields()
}