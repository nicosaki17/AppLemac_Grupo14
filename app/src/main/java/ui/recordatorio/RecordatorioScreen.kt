package com.example.applemac_grupo14.ui.recordatorio

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.applemac_grupo14.model.Usuario
import com.example.applemac_grupo14.notificaciones.Recordatorios

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecordatorioScreen(
    usuario: Usuario? = null,
    onGuardarRecordatorio: (Boolean, String) -> Unit = { _, _ -> },
    onVolver: () -> Unit = {}
) {
    val contexto = LocalContext.current

    val partes = usuario?.horaRecordatorio?.split(":")
    val horaInicial = partes?.getOrNull(0)?.toIntOrNull() ?: 20
    val minutoInicial = partes?.getOrNull(1)?.toIntOrNull() ?: 0

    var activo by rememberSaveable { mutableStateOf(usuario?.recordatorioActivo ?: false) }
    val reloj = rememberTimePickerState(horaInicial, minutoInicial, is24Hour = true)
    var mensaje by remember { mutableStateOf<String?>(null) }

    fun aplicar() {
        val hora = "%02d:%02d".format(reloj.hour, reloj.minute)
        if (activo) {
            Recordatorios.crearCanal(contexto)
            Recordatorios.programar(contexto, reloj.hour, reloj.minute)
            onGuardarRecordatorio(true, hora)
            mensaje = "Recordatorio programado todos los días a las $hora"
        } else {
            Recordatorios.cancelar(contexto)
            onGuardarRecordatorio(false, hora)
            mensaje = "Recordatorio desactivado"
        }
    }

    val pedirPermiso = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        if (concedido) aplicar()
        else mensaje = "Sin permiso de notificaciones no podemos avisarte. " +
                "Puedes activarlo en Ajustes del teléfono."
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Recordatorio diario", style = MaterialTheme.typography.headlineSmall)
            TextButton(onClick = onVolver) { Text("Volver") }
        }

        Text(
            "Te enviaremos una notificación discreta con un texto genérico. " +
                    "No mostrará contenido sensible en la pantalla bloqueada.",
            style = MaterialTheme.typography.bodyMedium
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Activar recordatorio", style = MaterialTheme.typography.titleMedium)
            Switch(
                checked = activo,
                onCheckedChange = { activo = it; mensaje = null }
            )
        }

        if (activo) {
            Text("Hora del aviso", style = MaterialTheme.typography.titleMedium)
            TimePicker(state = reloj)
        }

        Button(
            onClick = {
                if (usuario == null) {
                    mensaje = "Debes iniciar sesión"
                } else if (activo && !Recordatorios.tienePermiso(contexto)) {
                    pedirPermiso.launch(Manifest.permission.POST_NOTIFICATIONS)
                } else {
                    aplicar()
                }
            },
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) {
            Text("Guardar")
        }

        OutlinedButton(
            onClick = {
                mensaje = if (Recordatorios.mostrar(contexto)) "Notificación de prueba enviada"
                else "Falta el permiso: pulsa Guardar con el recordatorio activado para concederlo"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Probar notificación ahora")
        }

        mensaje?.let {
            Text(it, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecordatorioScreenPreview() {
    RecordatorioScreen()
}