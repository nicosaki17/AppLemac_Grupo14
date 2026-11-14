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
fun HomeScreenCompacta(
    onIngresar: () -> Unit = {},
    onCrearCuenta: () -> Unit = {}
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Lemac DataLab") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            HomeLogo(120.dp)
            HomeBienvenida()
            HomeFunciones()
            HomeBotones(onIngresar, onCrearCuenta)
        }
    }
}

@Preview(name = "Compact", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun PreviewCompact() {
    HomeScreenCompacta()
}