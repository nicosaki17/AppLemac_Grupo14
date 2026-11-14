package com.example.applemac_grupo14.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreenExpandida(
    onIngresar: () -> Unit = {},
    onCrearCuenta: () -> Unit = {}
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Lemac DataLab") }) }
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(48.dp),
            horizontalArrangement = Arrangement.spacedBy(48.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                HomeLogo(200.dp)
                HomeBienvenida()
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                HomeFunciones()
                HomeBotones(onIngresar, onCrearCuenta)
            }
        }
    }
}

@Preview(name = "Expanded", showBackground = true, widthDp = 1000, heightDp = 700)
@Composable
fun PreviewExpanded() {
    HomeScreenExpandida()
}