package com.example.practicaandroid.composables.curso

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview


@Preview(showSystemUi = true)
@Composable
fun ejercicio1 (){

    Column(modifier = Modifier.fillMaxSize( )

    ) {
        Box(contentAlignment = Alignment.Center,modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
            .background(Color(0xFFD2C9C9)
            )
        ){
            Text("ejemplo1")
        }

        Row(modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
            .background(Color(0xFF90AB86))
            ) {

                Box(contentAlignment = Alignment.Center,modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f)
                ){
                Text("ejemplo2")

                }
                Box(contentAlignment = Alignment.Center,   modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f)
                    .background(Color(0xFF9323B0))
                ){
                Text("ejemplo3")
                 }
        }

        Box(contentAlignment = Alignment.BottomCenter,modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
            .background(Color(0xFF943C3C))
            ){
            Text("Ejemplo4")
            }
    }
}


