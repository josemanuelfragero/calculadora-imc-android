package com.example.practicaandroid.features.imc.composable

import android.health.connect.datatypes.HeightRecord
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicaandroid.ui.theme.Appbackground
import com.example.practicaandroid.ui.theme.BackgroundComponent


@Composable

fun HeightSelector(height: Float, onHeightChange:(Float) -> Unit){
        Card (modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(containerColor = BackgroundComponent)
        ){
            Column(modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center){
                Text("Altura", fontSize = 18.sp, color = Color.White)
                Text("${height.toInt()} cm", fontSize = 28.sp, fontWeight = FontWeight.Bold,color = Color.White)
                Slider(
                    value = height,
                    onValueChange= {onHeightChange(it)},
                    valueRange = 120f..220f
                )
            }
        }
}

@Preview
@Composable
fun HeightSelectorPreview(){
    HeightSelector(200f, onHeightChange = {})
}