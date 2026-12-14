package com.example.practicaandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.examen.AppPrincipal
import com.example.practicaandroid.features.AppNavigation
import com.example.practicaandroid.ui.theme.PracticaAndroidTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticaAndroidTheme {
                //AppNavigation()
                AppPrincipal()
                }
            }

    }
}


@Preview(showBackground = true)
@Composable
fun ExempleTest() {
    Text(
        text = "Jose",
        fontSize = 40.sp,
        color = Color(0xFF862525),
        fontWeight = FontWeight.Thin
    )
}
