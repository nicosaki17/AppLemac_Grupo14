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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.applemac_grupo14.viewmodel.AuthViewModel
import com.example.applemac_grupo14.viewmodel.RegistroViewModel
import com.example.applemac_grupo14.ui.catalogo.CatalogoScreen

enum class Pantalla { Home, Login, CrearCuenta, Registro, Historial, Recordatorio, Catalogo }

@Composable
fun AppNavegacion() {
    val authVm: AuthViewModel = viewModel()
    val registroVm: RegistroViewModel = viewModel()
    val usuario by authVm.usuarioActual.collectAsStateWithLifecycle()
    val registros by registroVm.registros.collectAsStateWithLifecycle()
    var pantalla by rememberSaveable { mutableStateOf(Pantalla.Home) }

    // El botón "atrás" del teléfono vuelve a la pantalla anterior
    BackHandler(enabled = pantalla != Pantalla.Home) {
        pantalla = when (pantalla) {
            Pantalla.CrearCuenta -> Pantalla.Login
            Pantalla.Historial, Pantalla.Recordatorio, Pantalla.Catalogo -> Pantalla.Registro
            else -> Pantalla.Home
        }
    }

    when (pantalla) {
        Pantalla.Home -> HomeScreenRouter(
            onIngresar = { pantalla = Pantalla.Login },
            onCrearCuenta = { pantalla = Pantalla.CrearCuenta }
        )

        Pantalla.Login -> LoginScreen(
            onLogin = { alias, clave, resultado -> authVm.login(alias, clave, resultado) },
            onLoginExitoso = { u -> registroVm.setUsuario(u.id); pantalla = Pantalla.Registro },
            onIrACrearCuenta = { pantalla = Pantalla.CrearCuenta }
        )

        Pantalla.CrearCuenta -> RegisterScreen(
            onRegistrar = { alias, clave, resultado -> authVm.registrar(alias, clave, resultado) },
            onCuentaCreada = { u -> registroVm.setUsuario(u.id); pantalla = Pantalla.Registro },
            onVolverALogin = { pantalla = Pantalla.Login }
        )

        Pantalla.Registro -> RegistroActividadScreen(
            idUsuario = usuario?.id,
            onGuardar = { registroVm.guardar(it) },
            onVerHistorial = { pantalla = Pantalla.Historial },
            onVerRecordatorios = { pantalla = Pantalla.Recordatorio },
            onVerCatalogo = { pantalla = Pantalla.Catalogo }
        )

        Pantalla.Catalogo -> CatalogoScreen(
            onVolver = { pantalla = Pantalla.Registro }
        )

        Pantalla.Historial -> HistorialScreen(
            registros = registros,
            onActualizar = { registroVm.actualizar(it) },
            onEliminar = { registroVm.eliminar(it) },
            onVolver = { pantalla = Pantalla.Registro }
        )

        Pantalla.Recordatorio -> RecordatorioScreen(
            usuario = usuario,
            onGuardarRecordatorio = { activo, hora -> authVm.guardarRecordatorio(activo, hora) },
            onVolver = { pantalla = Pantalla.Registro }
        )
    }
}