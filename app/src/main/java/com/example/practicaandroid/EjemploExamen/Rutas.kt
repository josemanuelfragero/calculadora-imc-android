/*
 * ============================================================================
 * GUÍA RÁPIDA DE ESTE ARCHIVO (RUTAS DE NAVIGATION 3)
 * ============================================================================
 * ¿PARA QUÉ SIRVE ESTE ARCHIVO?
 * Es el "mapa" de pantallas de tu app. Aquí defines a qué pantallas puede viajar
 * el usuario. En Navigation 3 las rutas no son textos ("home"), son clases/objetos.
 *
 * ¿CUÁNDO TENGO QUE VENIR AQUÍ?
 * Cuando el enunciado te diga: "Al pulsar un elemento se abrirá una pantalla de
 * detalle" o "Habrá un botón para ir a una pantalla de crear/editar/ajustes".
 *
 * ¿QUÉ TENGO QUE CAMBIAR SEGÚN EL ENUNCIADO?
 * 1. Si una pantalla NO necesita recibir ningún dato para abrirse (como la lista
 *    principal o un formulario vacío de creación), usa:
 *    `@Serializable data object NombreRuta : NavKey`
 * 2. Si una pantalla SÍ necesita saber qué elemento mostrar (como el detalle o editar),
 *    pásale su ID como parámetro usando `data class`:
 *    `@Serializable data class RutaDetalle(val elementoId: Int) : NavKey`
 * 3. ¡OJO! Nunca te olvides de poner `@Serializable` arriba y `: NavKey` al final,
 *    si no, `rememberNavBackStack` dará error de compilación.
 * ============================================================================
 */
package com.example.examen.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

// Pantalla 1: Listado principal (no necesita recibir parámetros)
@Serializable
data object RutaLista : NavKey

// Pantalla 2: Detalle de un elemento concreto (recibe el ID del elemento pulsado)
@Serializable
data class RutaDetalle(val elementoId: Int) : NavKey

// Pantalla 3: Formulario para añadir un nuevo elemento (no necesita recibir parámetros)
@Serializable
data object RutaCrear : NavKey

