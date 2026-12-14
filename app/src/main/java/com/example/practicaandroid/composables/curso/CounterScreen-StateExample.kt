package com.example.practicaandroid.composables.curso

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier


@Composable
fun CounterScreen2(modifier: Modifier){
    var counter by rememberSaveable() { mutableStateOf(23) }
    var counter2 by rememberSaveable() { mutableStateOf(23) }
    var name by rememberSaveable() {mutableStateOf("") }

    Column(modifier) {
        Counter(counter=counter, onIncrement = {counter++})
        Counter(counter=counter2,onIncrement = {counter2++})
        TextFieldCounter(name = name, onValueChange ={myText -> name = myText} )
    }
}


@Composable
fun Counter(
    modifier: Modifier = Modifier,
    counter: Int,
    onIncrement:() -> Unit
){


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ){
        Text("Pulsaciones:$counter")

        Button(onClick = {onIncrement()}) {
            Text("Sumar")
        }
    }
}

@Composable
fun TextFieldCounter(modifier: Modifier= Modifier,
                     name: String,
                     onValueChange:(String) -> Unit){

    TextField(
        value = name,
        onValueChange = { onValueChange(it) },
        label = {Text("Example")})
}