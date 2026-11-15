package com.example.applemac_grupo14.ui.historial

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.applemac_grupo14.model.Catalogo
import com.example.applemac_grupo14.model.Registro
import com.example.applemac_grupo14.model.RegistroRepositorio
import com.example.applemac_grupo14.model.UsuarioRepositorio
import com.example.applemac_grupo14.model.Validadores

@Composable
fun HistorialScreen(onVolver: () -> Unit = {}) {
    val idUsuario = UsuarioRepositorio.usuarioActual?.id ?: -1


    var registros by remember { mutableStateOf(RegistroRepositorio.deUsuario(idUsuario)) }
    var filtroAmbito by remember { mutableStateOf<Int?>(null) }
    var editando by remember { mutableStateOf<Registro?>(null) }
    var porEliminar by remember { mutableStateOf<Registro?>(null) }

    fun refrescar() {
        registros = RegistroRepositorio.deUsuario(idUsuario)
    }

    val visibles = registros.filter {
        filtroAmbito == null || Catalogo.ambitoDeActividad(it.idActividad)?.id == filtroAmbito
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Historial", style = MaterialTheme.typography.headlineSmall)
            TextButton(onClick = onVolver) { Text("Nuevo registro") }
        }

        // Filtro por ámbito
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = filtroAmbito == null,
                onClick = { filtroAmbito = null },
                label = { Text("Todos") }
            )
            Catalogo.ambitos.forEach { ambito ->
                FilterChip(
                    selected = filtroAmbito == ambito.id,
                    onClick = { filtroAmbito = ambito.id },
                    label = { Text(ambito.nombre) }
                )
            }
        }

        if (visibles.isEmpty()) {
            Text(
                if (registros.isEmpty()) "Aún no tienes registros guardados."
                else "No hay registros en este ámbito.",
                style = MaterialTheme.typography.bodyLarge
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(visibles, key = { it.id }) { registro ->
                    TarjetaRegistro(
                        registro = registro,
                        onEditar = { editando = registro },
                        onEliminar = { porEliminar = registro }
                    )
                }
            }
        }
    }

  
    porEliminar?.let { registro ->
        AlertDialog(
            onDismissRequest = { porEliminar = null },
            title = { Text("Eliminar registro") },
            text = { Text("¿Seguro que quieres eliminar este registro? No se puede deshacer.") },
            confirmButton = {
                TextButton(onClick = {
                    RegistroRepositorio.eliminar(registro.id)
                    porEliminar = null
                    refrescar()
                }) { Text("Eliminar") }
            },
            dismissButton = {
                TextButton(onClick = { porEliminar = null }) { Text("Cancelar") }
            }
        )
    }

    // Edición
    editando?.let { registro ->
        EditarRegistroDialog(
            registro = registro,
            onGuardar = {
                RegistroRepositorio.actualizar(it)
                editando = null
                refrescar()
            },
            onCancelar = { editando = null }
        )
    }
}

@Composable
private fun TarjetaRegistro(
    registro: Registro,
    onEditar: () -> Unit,
    onEliminar: () -> Unit
) {
    val actividad = Catalogo.actividadPorId(registro.idActividad)
    val ambito = Catalogo.ambitoDeActividad(registro.idActividad)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                "${ambito?.nombre ?: "-"} · ${actividad?.nombre ?: "Actividad"}",
                style = MaterialTheme.typography.titleMedium
            )
            Text(registro.fechaHora, style = MaterialTheme.typography.bodySmall)
            Text("Intensidad: ${registro.intensidad}/10  ·  Estado: ${registro.estado}")
            if (registro.contexto.isNotBlank()) Text("Contexto: ${registro.contexto}")
            if (registro.nota.isNotBlank()) Text("Nota: ${registro.nota}")

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onEditar) { Text("Editar") }
                OutlinedButton(onClick = onEliminar) { Text("Eliminar") }
            }
        }
    }
}

@Composable
private fun EditarRegistroDialog(
    registro: Registro,
    onGuardar: (Registro) -> Unit,
    onCancelar: () -> Unit
) {
    var intensidad by remember(registro.id) { mutableStateOf(registro.intensidad.toFloat()) }
    var contexto by remember(registro.id) { mutableStateOf(registro.contexto) }
    var nota by remember(registro.id) { mutableStateOf(registro.nota) }
    var completado by remember(registro.id) { mutableStateOf(registro.estado == "Completado") }

    val errorContexto = Validadores.contexto(contexto)
    val errorNota = Validadores.nota(nota)

    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text("Editar registro") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Intensidad: ${intensidad.toInt()}")
                Slider(
                    value = intensidad,
                    onValueChange = { intensidad = it },
                    valueRange = 1f..10f,
                    steps = 8
                )
                OutlinedTextField(
                    value = contexto,
                    onValueChange = { contexto = it },
                    label = { Text("Contexto") },
                    isError = errorContexto != null,
                    supportingText = { Text(errorContexto ?: "${contexto.length}/100") }
                )
                OutlinedTextField(
                    value = nota,
                    onValueChange = { nota = it },
                    label = { Text("Nota") },
                    isError = errorNota != null,
                    supportingText = { Text(errorNota ?: "${nota.length}/200") }
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = completado, onCheckedChange = { completado = it })
                    Text("Completado")
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = errorContexto == null && errorNota == null,
                onClick = {
                    onGuardar(
                        registro.copy(
                            intensidad = intensidad.toInt(),
                            contexto = contexto.trim(),
                            nota = nota.trim(),
                            estado = if (completado) "Completado" else "Activo"
                        )
                    )
                }
            ) { Text("Guardar") }
        },
        dismissButton = { TextButton(onClick = onCancelar) { Text("Cancelar") } }
    )
}

@Preview(showBackground = true)
@Composable
fun HistorialScreenPreview() {
    HistorialScreen()
}