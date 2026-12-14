package com.example.practicaandroid.features

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicaandroid.ui.theme.Appbackground
import com.example.practicaandroid.ui.theme.BackgroundComponent


@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")

@Preview
@Composable
fun MenuScreen(onImcSelected: () -> Unit = {}) {

    Scaffold(
        containerColor = Appbackground,
        topBar = {
        TopAppBar(title = {Text("JoseApi", color = Color.White)},
            colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Appbackground,
            titleContentColor = Color.White))
    }

    ) { paddingValues ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(paddingValues), horizontalAlignment = Alignment.CenterHorizontally) {

            Spacer(modifier = Modifier.weight(1f))
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(40.dp)
                    .height(100.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BackgroundComponent,
                    contentColor = Color.White
                ),
                onClick = {onImcSelected()}){
                Text("IMC Calculator", fontSize = 30.sp)
            }

            Button(modifier = Modifier
                .fillMaxWidth()
                .padding(40.dp)
                .height(100.dp),
                colors = ButtonDefaults.buttonColors(
              containerColor = BackgroundComponent,
              contentColor = Color.White
            ),
                onClick = {}){
                Text("Hola Hola")
            }

            Spacer(Modifier.height(100.dp))
        }
    }
}