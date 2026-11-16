package com.example.applemac_grupo14.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.applemac_grupo14.ui.auth.LoginScreen
import com.example.applemac_grupo14.ui.auth.RegisterScreen
import com.example.applemac_grupo14.ui.registroActividad.RegistroActividadScreen
import com.example.applemac_grupo14.ui.screens.HomeScreenRouter
import com.example.applemac_grupo14.ui.historial.HistorialScreen
import com.example.applemac_grupo14.ui.recordatorio.RecordatorioScreen

enum class Pantalla { Home, Login, CrearCuenta, Registro, Historial, Recordatorio }

@Composable
fun AppNavegacion() {
    var pantalla by rememberSaveable { mutableStateOf(Pantalla.Home) }

    // El botón "atrás" del teléfono vuelve a la pantalla anterior
    BackHandler(enabled = pantalla != Pantalla.Home) {
        pantalla = when (pantalla) {
            Pantalla.CrearCuenta -> Pantalla.Login
            Pantalla.Historial, Pantalla.Recordatorio -> Pantalla.Registro
            else -> Pantalla.Home
        }
    }

    when (pantalla) {
        Pantalla.Home -> HomeScreenRouter(
            onIngresar = { pantalla = Pantalla.Login },
            onCrearCuenta = { pantalla = Pantalla.CrearCuenta }
        )

        Pantalla.Login -> LoginScreen(
            onLoginExitoso = { pantalla = Pantalla.Registro },
            onIrACrearCuenta = { pantalla = Pantalla.CrearCuenta }
        )

        Pantalla.CrearCuenta -> RegisterScreen(
            onCuentaCreada = { pantalla = Pantalla.Registro },
            onVolverALogin = { pantalla = Pantalla.Login }
        )

        Pantalla.Registro -> RegistroActividadScreen(
            onVerHistorial = { pantalla = Pantalla.Historial },
            onVerRecordatorios = { pantalla = Pantalla.Recordatorio }
        )

        Pantalla.Historial -> HistorialScreen(
            onVolver = { pantalla = Pantalla.Registro }
        )

        Pantalla.Recordatorio -> RecordatorioScreen(
            onVolver = { pantalla = Pantalla.Registro }
        )
    }
}