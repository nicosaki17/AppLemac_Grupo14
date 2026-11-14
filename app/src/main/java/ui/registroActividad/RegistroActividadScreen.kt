package com.example.applemac_grupo14.ui.registroActividad

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun RegistroScreen(){
    var nombre by rememberSaveable { mutableStateOf("") }
    var descripcion by rememberSaveable { mutableStateOf("")}
    var categoria by rememberSaveable { mutableStateOf("Estudio")}
    var prioridad by rememberSaveable { mutableStateOf("MEDIA") }
    var activa by rememberSaveable { mutableStateOf(true) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ){
        Text(
            "Registrar actividad",
            style = MaterialTheme.typography.headlineSmall
        )
        OutlinedTextField(
            value = nombre,
                onValueChange = {nombre = it},
            label = {Text("Nombre")},
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripcion")},
            minLines = 3,
            modifier = Modifier.fillMaxWidth()
        )
        SelectorCategoria(
            seleccion = categoria,
            opciones = listOf("Estudio", "Trabajo", "Personal"),
            onSeleccionar = { categoria = it}
        )

        PrioridadSelector(
            seleccion = prioridad,
            onSeleccionar = { prioridad = it}
        )

        Row(verticalAlignment = Alignment.CenterVertically){
            Checkbox(checked = activa, onCheckedChange = { activa = it })
            Text("Actividad activa")
        }
        Button(onClick = {}, modifier = Modifier.fillMaxWidth()){
            Text("Guardar actividad")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistroScreenPreview() {
    RegistroScreen()
}

@Composable
fun PrioridadSelector(
    seleccion: String,
    onSeleccionar: (String) -> Unit
) {
    var expandido by remember { mutableStateOf(false) }
    val opciones = listOf("ALTA", "MEDIA", "BAJA")

    Box {
        OutlinedButton(
            onClick = { expandido = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Prioridad: $seleccion")
        }
        DropdownMenu(
            expanded = expandido,
            onDismissRequest = { expandido = false }
        ) {
            opciones.forEach { opcion ->
                DropdownMenuItem(
                    text = { Text(opcion) },
                    onClick = {
                        onSeleccionar(opcion)
                        expandido = false
                    }
                )
            }
        }
    }
}

@Composable
fun SelectorCategoria(
    seleccion: String,
    opciones: List<String>,
    onSeleccionar: (String) -> Unit
) {
    var expandido by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(
            onClick = { expandido = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Categoria: $seleccion")
        }
        DropdownMenu(
            expanded = expandido,
            onDismissRequest = { expandido = false }
        ) {
            opciones.forEach { opcion ->
                DropdownMenuItem(
                    text = { Text(opcion) },
                    onClick = {
                        onSeleccionar(opcion)
                        expandido = false
                    }
                )
            }
        }
    }
}