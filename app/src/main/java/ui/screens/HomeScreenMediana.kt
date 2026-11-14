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
fun HomeScreenMediana(
    onIngresar: () -> Unit = {},
    onCrearCuenta: () -> Unit = {}
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Lemac DataLab") }) }
    ) { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding).fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(28.dp)
            ) {
                HomeLogo(160.dp)
                HomeBienvenida()
                HomeFunciones()
                HomeBotones(onIngresar, onCrearCuenta)
            }
        }
    }
}

@Preview(name = "Medium", showBackground = true, widthDp = 700, heightDp = 900)
@Composable
fun PreviewMedium() {
    HomeScreenMediana()
}