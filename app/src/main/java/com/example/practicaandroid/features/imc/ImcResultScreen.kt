package com.example.practicaandroid.features.imc

import android.R.attr.text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicaandroid.features.ImcResult
import com.example.practicaandroid.ui.theme.Appbackground
import com.example.practicaandroid.ui.theme.BackgroundComponent

@OptIn(ExperimentalMaterial3Api::class)

@Composable

fun ImcResultScreen(result: Float  = 20f,onBackSelect:()-> Unit){

    val category =getImcCategoria(result)
    val description =getImcDescripcion(result)
    val color =getImcColor(result)

    Scaffold(
        containerColor = Appbackground,
        topBar = { TopAppBar(
            title  = {Text("Resultado orientativo, no es un diagnóstico médico", fontSize = 16.sp,color = Color.White)},
            colors = TopAppBarDefaults.topAppBarColors(containerColor =Appbackground, titleContentColor = Color.White)
        )
        }
    ) {
        paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp)){

            Text("Tu resultado:", fontSize = 40.sp, fontWeight = FontWeight.ExtraBold,color= Color.White)
            Spacer(Modifier.height(32.dp))
            Card(
                modifier = Modifier.fillMaxWidth().weight(1f)
            ) {
                Column(Modifier.fillMaxSize().padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceEvenly
                    ) {
                    Text(category,color = color, fontSize = 40.sp)
                    Text(String.format("%.2f",result),color=color, fontSize = 40.sp)
                    Text(description,color = color, fontSize = 28.sp, textAlign = TextAlign.Center)


                }
            }
            Spacer(Modifier.padding(16.dp))
            Button(
                colors = ButtonDefaults.buttonColors(
                 containerColor = BackgroundComponent,
                  contentColor = Color.White),
                onClick = {onBackSelect()},
                modifier = Modifier.fillMaxWidth().height(100.dp)) {
                Text("Calcular otra vez", fontSize = 30.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.padding(16.dp))
        }
    }
}

fun getImcCategoria(Imc: Float): String{
   return when {
        Imc <18.5f -> "Bajo peso"
        Imc <25f -> "Normal"
        Imc <30f -> "Sobrepeso"
        else -> "Obesidad"
    }
}


fun getImcDescripcion(Imc: Float): String{
   return when {
        Imc <18.5f -> "Estás un poco por debajo del peso recomendado."
        Imc <25f -> "Estás en tu peso óptimo."
        Imc <30f -> "Tienes algunos kilos de más. Conviene vigilarlo."
        else -> "Estás muy por encima de lo recomendado. Consulta con un profesional."
    }
}

fun getImcColor(Imc: Float): Color{
    return when {
        Imc <18.5f ->Color(0xFF74CAD7)
        Imc <25f ->Color(0xFF4CAF50)
        Imc <30f ->Color(0xFFC78B3A)
        else -> Color(0xFFFA1212)
    }
}


