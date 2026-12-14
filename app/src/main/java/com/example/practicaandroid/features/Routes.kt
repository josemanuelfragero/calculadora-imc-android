package com.example.practicaandroid.features

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable


@Serializable
data object Menu : NavKey

@Serializable
data object IMC : NavKey

@Serializable
data class ImcResult(val result: Float): NavKey