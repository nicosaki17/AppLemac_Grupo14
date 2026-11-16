package com.example.applemac_grupo14.ui.registroActividad

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.applemac_grupo14.model.Catalogo
import com.example.applemac_grupo14.model.Registro
import com.example.applemac_grupo14.model.RegistroRepositorio
import com.example.applemac_grupo14.model.UsuarioRepositorio
import com.example.applemac_grupo14.model.Validadores
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroActividadScreen(
    onVerHistorial: () -> Unit = {},
    onVerRecordatorios: () -> Unit = {}
) {
    var idAmbito by rememberSaveable { mutableStateOf<Int?>(null) }
    var idCategoria by rememberSaveable { mutableStateOf<Int?>(null) }
    var idActividad by rememberSaveable { mutableStateOf<Int?>(null) }
    var intensidad by rememberSaveable { mutableStateOf(5f) }
    var contexto by rememberSaveable { mutableStateOf("") }
    var nota by rememberSaveable { mutableStateOf("") }

    var errorAmbito by rememberSaveable { mutableStateOf<String?>(null) }
    var errorCategoria by rememberSaveable { mutableStateOf<String?>(null) }
    var errorActividad by rememberSaveable { mutableStateOf<String?>(null) }
    var mensajeGuardado by rememberSaveable { mutableStateOf<String?>(null) }

    val categorias = idAmbito?.let { Catalogo.categoriasDe(it) } ?: emptyList()
    val actividades = idCategoria?.let { Catalogo.actividadesDe(it) } ?: emptyList()

    val errorContexto = Validadores.contexto(contexto)
    val errorNota = Validadores.nota(nota)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Registrar actividad", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Esta app no entrega diagnóstico ni reemplaza atención profesional.",
            style = MaterialTheme.typography.bodySmall
        )

        // Ámbito
        SelectorDesplegable(
            etiqueta = "Ámbito",
            opciones = Catalogo.ambitos.map { it.id to it.nombre },
            seleccionId = idAmbito,
            error = errorAmbito,
            onSeleccionar = {
                idAmbito = it
                idCategoria = null   // al cambiar el ámbito se reinician los siguientes
                idActividad = null
                errorAmbito = null
                mensajeGuardado = null
            }
        )

        // Categoría (depende del ámbito)
        SelectorDesplegable(
            etiqueta = "Categoría",
            opciones = categorias.map { it.id to it.nombre },
            seleccionId = idCategoria,
            habilitado = idAmbito != null,
            error = errorCategoria,
            onSeleccionar = {
                idCategoria = it
                idActividad = null
                errorCategoria = null
                mensajeGuardado = null
            }
        )

        // Actividad (depende de la categoría)
        SelectorDesplegable(
            etiqueta = "Actividad",
            opciones = actividades.map { it.id to it.nombre },
            seleccionId = idActividad,
            habilitado = idCategoria != null,
            error = errorActividad,
            onSeleccionar = {
                idActividad = it
                errorActividad = null
                mensajeGuardado = null
            }
        )

        // Intensidad 1 a 10
        Text("Intensidad: ${intensidad.toInt()}", style = MaterialTheme.typography.titleMedium)
        Slider(
            value = intensidad,
            onValueChange = { intensidad = it; mensajeGuardado = null },
            valueRange = 1f..10f,
            steps = 8
        )

        OutlinedTextField(
            value = contexto,
            onValueChange = { contexto = it; mensajeGuardado = null },
            label = { Text("Contexto (opcional)") },
            isError = errorContexto != null,
            supportingText = { Text(errorContexto ?: "${contexto.length}/100") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = nota,
            onValueChange = { nota = it; mensajeGuardado = null },
            label = { Text("Nota (opcional)") },
            minLines = 3,
            isError = errorNota != null,
            supportingText = { Text(errorNota ?: "${nota.length}/200") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                errorAmbito = if (idAmbito == null) "Selecciona un ámbito" else null
                errorCategoria = if (idCategoria == null) "Selecciona una categoría" else null
                errorActividad = if (idActividad == null) "Selecciona una actividad" else null

                val usuario = UsuarioRepositorio.usuarioActual
                val hayErrores = errorAmbito != null || errorCategoria != null ||
                        errorActividad != null || errorContexto != null ||
                        errorNota != null ||
                        Validadores.intensidad(intensidad.toInt()) != null

                if (!hayErrores && usuario != null) {
                    val fecha = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                        .format(Date())
                    RegistroRepositorio.agregar(
                        Registro(
                            id = RegistroRepositorio.siguienteId(),
                            idUsuario = usuario.id,
                            idActividad = idActividad!!,
                            fechaHora = fecha,
                            intensidad = intensidad.toInt(),
                            contexto = contexto.trim(),
                            nota = nota.trim()
                        )
                    )
                    mensajeGuardado = "Registro guardado correctamente"
                    // Limpia el formulario para un nuevo registro
                    idAmbito = null
                    idCategoria = null
                    idActividad = null
                    intensidad = 5f
                    contexto = ""
                    nota = ""
                } else if (usuario == null) {
                    mensajeGuardado = "Debes iniciar sesión para guardar"
                }
            },
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) {
            Text("Guardar registro")
        }

        mensajeGuardado?.let {
            Text(
                it,
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleSmall
            )
        }
        OutlinedButton(
            onClick = onVerHistorial,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver historial")
        }
        OutlinedButton(
            onClick = onVerRecordatorios,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Recordatorios")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SelectorDesplegable(
    etiqueta: String,
    opciones: List<Pair<Int, String>>,
    seleccionId: Int?,
    onSeleccionar: (Int) -> Unit,
    habilitado: Boolean = true,
    error: String? = null
) {
    var expandido by remember { mutableStateOf(false) }
    val textoActual = opciones.firstOrNull { it.first == seleccionId }?.second ?: ""

    ExposedDropdownMenuBox(
        expanded = expandido,
        onExpandedChange = { if (habilitado) expandido = it }
    ) {
        OutlinedTextField(
            value = textoActual,
            onValueChange = {},
            readOnly = true,
            enabled = habilitado,
            label = { Text(etiqueta) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido) },
            isError = error != null,
            supportingText = { error?.let { Text(it) } },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expandido,
            onDismissRequest = { expandido = false }
        ) {
            opciones.forEach { (id, nombre) ->
                DropdownMenuItem(
                    text = { Text(nombre) },
                    onClick = {
                        onSeleccionar(id)
                        expandido = false
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistroActividadScreenPreview() {
    RegistroActividadScreen()
}