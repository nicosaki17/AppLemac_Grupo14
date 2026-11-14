package com.example.applemac_grupo14.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.applemac_grupo14.R

@Composable
fun HomeLogo(tamano: Dp = 120.dp) {
    Image(
        painter = painterResource(id = R.drawable.logo),
        contentDescription = "Logo de Lemac DataLab",
        modifier = Modifier.size(tamano),
        contentScale = ContentScale.Fit
    )
}

@Composable
fun HomeBienvenida() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Bienvenido a Lemac DataLab",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Registra, consulta y modifica tus actividades en un solo lugar.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun HomeFunciones() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TarjetaFuncion("Registrar", "Crea nuevas actividades con categoría y prioridad.")
        TarjetaFuncion("Consultar", "Revisa tus actividades registradas.")
        TarjetaFuncion("Modificar", "Edita o actualiza el estado de cada actividad.")
    }
}

@Composable
private fun TarjetaFuncion(titulo: String, descripcion: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(titulo, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(descripcion, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun HomeBotones(
    onIngresar: () -> Unit,
    onCrearCuenta: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(
            onClick = onIngresar,
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) {
            Text("Ingresar")
        }
        OutlinedButton(
            onClick = onCrearCuenta,
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) {
            Text("Crear cuenta")
        }
    }
}