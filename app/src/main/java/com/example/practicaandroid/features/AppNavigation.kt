package com.example.practicaandroid.features

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.practicaandroid.features.imc.ImcResultScreen
import com.example.practicaandroid.features.imc.ImcScreen


@Composable
fun AppNavigation(){

    val backStack = rememberNavBackStack(Menu)

    NavDisplay(backStack = backStack, entryProvider = entryProvider {

        entry<Menu>{
            MenuScreen(onImcSelected={backStack.add(IMC)})
        }

        entry <IMC>{

            ImcScreen(onResultSelected = {backStack.add(ImcResult(it))},
                 onBackSelected = {backStack.removeLastOrNull()}
            )
        }

        entry <ImcResult>{ data ->

            ImcResultScreen( data.result,onBackSelect={backStack.removeLastOrNull()})
        }

    })


}