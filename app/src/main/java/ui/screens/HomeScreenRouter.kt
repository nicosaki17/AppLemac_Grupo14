package com.example.applemac_grupo14.ui.screens

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import com.example.applemac_grupo14.ui.utils.obtenerWindowSizeClass

@Composable
fun HomeScreenRouter(
    onIngresar: () -> Unit = {},
    onCrearCuenta: () -> Unit = {}
) {
    val windowSizeClass = obtenerWindowSizeClass()
    when (windowSizeClass.widthSizeClass) {
        WindowWidthSizeClass.Compact -> HomeScreenCompacta(onIngresar, onCrearCuenta)
        WindowWidthSizeClass.Medium -> HomeScreenMediana(onIngresar, onCrearCuenta)
        WindowWidthSizeClass.Expanded -> HomeScreenExpandida(onIngresar, onCrearCuenta)
    }
}