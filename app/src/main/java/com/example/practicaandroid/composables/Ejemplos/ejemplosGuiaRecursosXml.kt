package com.example.practicaandroid.composables.Ejemplos


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
// CUIDADO EN EL EXAMEN: Asegúrate siempre de importar la R de TU proyecto
import com.example.practicaandroid.R

@Composable
fun PantallaEjemploRecursos() {
    // Estado para probar el TextField y mostrar el mensaje
    var textoInput by remember { mutableStateOf("") }
    var mensajeEvento by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // =====================================================================
        // CASO 1: Uso básico en un Text (stringResource)
        // =====================================================================
        Text(
            text = stringResource(id = R.string.titulo_app),
            style = MaterialTheme.typography.headlineMedium
        )

        HorizontalDivider()

        // =====================================================================
        // CASO 2: Texto con variables dinámicas (%1$s, %2$d, %3$.2f)
        // =====================================================================
        Text(
            text = stringResource(
                id = R.string.resumen_pedido,
                "Jose",   // Sustituye a %1$s (String)
                4,        // Sustituye a %2$d (Int)
                125.5     // Sustituye a %3$.2f (Double)
            ),
            style = MaterialTheme.typography.bodyLarge
        )

        // =====================================================================
        // CASO 3: Uso dentro de un TextField (label / placeholder) e Iconos
        // =====================================================================
        OutlinedTextField(
            value = textoInput,
            onValueChange = { textoInput = it },
            // El label del TextField también debe usar stringResource
            label = { Text(text = stringResource(id = R.string.titulo_app)) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    // Accesibilidad obligatoria en iconos usando recursos
                    contentDescription = stringResource(id = R.string.desc_icono_buscar)
                )
            },
            modifier = Modifier.fillMaxWidth()
        )

        // =====================================================================
        // CASO 4: Uso de Plurales (pluralStringResource)
        // =====================================================================
        val cantidadEncontrada = 1 // Prueba a cambiar este número a 0, 1 o 5
        Text(
            text = pluralStringResource(
                id = R.plurals.productos_encontrados,
                count = cantidadEncontrada, // Decide qué <item> del XML elegir (zero, one, other)
                cantidadEncontrada           // Sustituye el %d dentro del texto elegido
            )
        )

        // =====================================================================
        // CASO 5: Leer un Array de Strings del XML (stringArrayResource)
        // =====================================================================
        val listaCategorias: Array<String> = stringArrayResource(id = R.array.categorias_array)
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            listaCategorias.forEach { categoria ->
                Text(
                    text = "[$categoria]",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }

        // =====================================================================
        // CASO 6: Leer un recurso para usarlo dentro de un evento (onClick)
        // =====================================================================
        // En Compose, es mejor leer la String con stringResource() dentro del Composable
        // y luego asignarla en el onClick
        val mensajeExito = stringResource(id = R.string.msg_guardado_ok)

        Button(
            onClick = {
                mensajeEvento = mensajeExito
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            // Dentro del contenido visual del botón SÍ usamos stringResource()
            Text(text = stringResource(id = R.string.btn_guardar))
        }

        // Mostramos el resultado de pulsar el botón
        if (mensajeEvento.isNotEmpty()) {
            Text(
                text = mensajeEvento,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

// =============================================================================
// PREVIEWS: Te permiten comprobar ambos idiomas a la vez en el panel Split
// =============================================================================
@Preview(showBackground = true, name = "1. Vista en Español (Base)")
@Composable
fun PreviewEspanol() {
    PantallaEjemploRecursos()
}

@Preview(showBackground = true, name = "2. Vista en Inglés (values-en)", locale = "en")
@Composable
fun PreviewIngles() {
    PantallaEjemploRecursos()
}