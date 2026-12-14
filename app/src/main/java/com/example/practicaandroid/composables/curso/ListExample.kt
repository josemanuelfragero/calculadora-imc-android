package com.example.practicaandroid.composables.curso

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp



@Preview
@Composable
fun ListExample(modifier: Modifier = Modifier){

    val names = listOf(
        "Josr","djmsa","luvid","ferdn","holahola","oeee", "Josr","djmsa","luvid","ferdn","holahola","oeee","oeee", "Josr","djmsa","luvid","ferdn","holahola","oeee"
    )

    LazyColumn(modifier=modifier
              .fillMaxSize()
              .systemBarsPadding()

    ) {
        item {
            Box(Modifier
                .fillMaxWidth()
                .height(40.dp)
                .background(Color.Blue)
                .systemBarsPadding(),
                contentAlignment = Alignment.Center
            )
            {Text("Titulo")}
        }


        items(names){
            Text(it)
        }
    }

}