package com.example.practicaandroid.composables.Ejemplos


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.practicaandroid.R

/* ============================================================================
 * GUÍA DE EXAMEN: VISUALIZACIÓN DE IMÁGENES DE INTERNET (COIL)
 * ============================================================================
 * 5 CLAVES QUE SIEMPRE ENTRAN EN EL EXAMEN:
 * 1. PERMISO OBLIGATORIO EN AndroidManifest.xml:
 *    - Si la app intenta descargar una imagen sin permiso de red, NO cargará
 *      (y en algunas librerías puede dar error).
 *    - Abre app/src/main/AndroidManifest.xml y asegúrate de que encima de
 *      <application ...> esté esta línea:
 *      <uses-permission android:name="android.permission.INTERNET" />
 *
 * 2. DEPENDENCIA DE COIL (Ya suele venir configurada en el proyecto base del examen):
 *    - En Compose se usa la librería Coil con el composable AsyncImage(...).
 *    - Nota: Si tu proyecto usa Coil 3, el import es coil3.compose.AsyncImage;
 *      si usa Coil 2 (el más habitual en plantilla), es coil.compose.AsyncImage.
 *
 * 3. TAMAÑO OBLIGATORIO (Modifier.size / height / width):
 *    - Una AsyncImage sin tamaño explícito empieza midiendo 0x0 píxeles mientras
 *      descarga y puede quedarse invisible. Dale SIEMPRE .size(...) o .fillMaxWidth().height(...).
 *
 * 4. PLACEHOLDER Y ERROR (Anti-crash y buena UX):
 *    - placeholder: Imagen local (R.drawable.xxx) que se ve mientras descarga.
 *    - error: Imagen local que se ve si la URL está rota, es null o no hay internet.
 *    - Truco de examen: Si no te dan imágenes en drawable, puedes usar
 *      R.drawable.ic_launcher_foreground (que viene en TODOS los proyectos Android).
 *
 * 5. RECORTES Y ESCALADO (ContentScale + .clip):
 *    - ContentScale.Crop: Rellena todo el cuadro recortando lo que sobre (ideal para
 *      avatares o tarjetas sin deformar la foto).
 *    - ContentScale.Fit: Muestra la imagen entera sin recortar (ideal para logos).
 *    - .clip(CircleShape) o .clip(RoundedCornerShape(12.dp)): Redondea los bordes.
 * ============================================================================ */

@Composable
fun PantallaImagenesInternet(
    urlAvatar: String = "https://picsum.photos/200",
    urlBanner: String = "https://picsum.photos/600/300"
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Carga de Imágenes Remotas",
            style = MaterialTheme.typography.headlineSmall
        )

        // =====================================================================
        // EJEMPLO A: Avatar circular con placeholder, error y ContentScale.Crop
        // =====================================================================
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AsyncImage(
                // 1. URL de internet (String). Si es null, salta directamente al 'error'
                model = urlAvatar,
                // 2. Descripción accesible (obligatoria en AsyncImage)
                contentDescription = "Foto de perfil",
                // 3. Imagen local mientras carga (ic_launcher_foreground siempre existe)
                placeholder = painterResource(id = R.drawable.ic_launcher_foreground),
                // 4. Imagen local si falla la descarga o la URL es inválida
                error = painterResource(id = R.drawable.ic_launcher_foreground),
                // 5. Cómo encaja la foto en el hueco (Crop recorta sin deformar)
                contentScale = ContentScale.Crop,
                // 6. Tamaño fijo obligatorio + recorte circular
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
            )

            Column {
                Text(
                    text = "Avatar Circular",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Usa ContentScale.Crop + .clip(CircleShape)",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        // =====================================================================
        // EJEMPLO B: Imagen panorámica dentro de una Card con ImageRequest
        // =====================================================================
        Card(modifier = Modifier.fillMaxWidth()) {
            Column {
                AsyncImage(
                    // ImageRequest permite añadir efectos como crossfade (transición suave)
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(urlBanner)
                        .crossfade(true)
                        .build(),
                    contentDescription = "Imagen de cabecera",
                    placeholder = painterResource(id = R.drawable.ic_launcher_foreground),
                    error = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .size(160.dp)
                        .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                )

                Text(
                    text = "Tarjeta con imagen remota y crossfade",
                    modifier = Modifier.padding(12.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

// ============================================================================
// NOTA IMPORTANTE SOBRE LAS @Preview CON IMÁGENES DE INTERNET:
// El panel Split de Android Studio NO tiene acceso a internet por seguridad,
// así que en la Preview verás el 'placeholder' (el muñeco de Android).
// Para ver la foto real descargada, debes ejecutar la app en el Emulador.
// ============================================================================
@Preview(showBackground = true)
@Composable
fun PreviewImagenesInternet() {
    PantallaImagenesInternet()
}