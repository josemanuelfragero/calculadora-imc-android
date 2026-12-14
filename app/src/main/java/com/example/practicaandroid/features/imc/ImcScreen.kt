package com.example.practicaandroid.features.imc

import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.example.practicaandroid.R
import com.example.practicaandroid.features.imc.composable.CounterSelector
import com.example.practicaandroid.features.imc.composable.GenderSelector
import com.example.practicaandroid.features.imc.composable.HeightSelector
import com.example.practicaandroid.ui.theme.Appbackground
import com.example.practicaandroid.ui.theme.BackgroundComponent
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CheckboxDefaults.colors

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun ImcScreen(
    onResultSelected: (Float) -> Unit,
    onBackSelected: () -> NavKey?
) {
    var isMaleSelected by remember { mutableStateOf(true) }
    var height by remember { mutableStateOf(160f) }
    var age by remember { mutableStateOf(30) }
    var weight by remember { mutableStateOf(80) }


    Scaffold(
        containerColor = Appbackground,
        topBar = {
        TopAppBar(title = {Text("Calculadora de IMC", fontWeight= FontWeight.Bold, fontSize = 32.sp )},
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Appbackground,
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White
            ),
            navigationIcon = {
                IconButton(onClick = {onBackSelected()}){
                    Icon(painter =painterResource(R.drawable.ic_back),
                        contentDescription = "")
                }
            }
        )
    }
        ) { paddingValues ->
        Column(Modifier
            .padding(paddingValues)
            .fillMaxSize()) {
            GenderSelector(
                isMaleSelected = isMaleSelected,
                onGenderSelected = { isMaleSelected = it }
            )
            HeightSelector(height, onHeightChange = { height = it })

            CounterSelector(
                weight = weight,
                onPlusWeightSelected = { weight++ },
                onMinusWeightSelected = { if (weight > 1) weight-- },
                age = age,
                onPlusAgeSelected = { age++ },
                onMinusAgeSelected = { if (age > 1) age-- }
            )
            Spacer(Modifier.weight(1f))
            Button( modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp)
                    .height(70.dp),
                    colors = ButtonDefaults.buttonColors(
                    containerColor = BackgroundComponent,
                    contentColor = Color.White
                ),
                onClick = {
                    val result = CalcularImc(height, weight)
                    onResultSelected(result)

                }) {
                Text("Calcular", fontSize = 33.sp)
            }
            Spacer(Modifier.weight(1f))

        }

    }

}

fun CalcularImc(
    height:Float,
    weight:Int
): Float{

    val heightInMeters = height/100
    return weight/(heightInMeters*heightInMeters)
}