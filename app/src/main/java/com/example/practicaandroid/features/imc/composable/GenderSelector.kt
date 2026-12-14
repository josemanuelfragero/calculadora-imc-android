package com.example.practicaandroid.features.imc.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicaandroid.ui.theme.BackgroundComponent
import com.example.practicaandroid.ui.theme.BackgroundComponentSelect
import com.example.practicaandroid.ui.theme.SecondaryText

@Preview
@Composable

fun GenderSelector(isMaleSelected: Boolean = true, onGenderSelected:(Boolean) -> Unit={}
                   ){
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)){
        GenderCard(
            modifier = Modifier.weight(1f),
            gender = "Hombre",
            symbol = "♂",
            isSelected = isMaleSelected,
            onClick = { onGenderSelected(true) }
        )

        GenderCard(
            modifier = Modifier.weight(1f),
            gender = "Mujer",
            symbol = "♀",
            isSelected = !isMaleSelected,
            onClick = { onGenderSelected(false) }
        )
    }
}
@Preview
@Composable
fun GenderCard(
    modifier: Modifier= Modifier,
    isSelected: Boolean=true,
    gender: String = "",
    symbol: String="",
    onClick:()-> Unit={}
){
    val containerColor =if(isSelected){
        BackgroundComponentSelect
    } else {
        BackgroundComponent
    }
    Card(modifier= modifier
        .height(160.dp)
        .clickable{onClick()},
        colors = CardDefaults.cardColors(
            containerColor = containerColor,
            contentColor = Color.White
        )
        )
    {
        Column(modifier=Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ) {
            Text(gender, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold , color= Color.White)
            Text(symbol, fontSize = 55.sp, fontWeight = FontWeight.ExtraBold, color = SecondaryText)
        }
    }
}