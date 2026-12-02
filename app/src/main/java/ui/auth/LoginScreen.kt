package com.example.applemac_grupo14.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.applemac_grupo14.model.Usuario
import com.example.applemac_grupo14.model.Validadores

@Composable
fun LoginScreen(
    onLogin: (String, String, (Usuario?) -> Unit) -> Unit = { _, _, r -> r(null) },
    onLoginExitoso: (Usuario) -> Unit = {},
    onIrACrearCuenta: () -> Unit = {}
) {
    var alias by rememberSaveable { mutableStateOf("") }
    var contrasena by rememberSaveable { mutableStateOf("") }
    var errorAlias by rememberSaveable { mutableStateOf<String?>(null) }
    var errorContrasena by rememberSaveable { mutableStateOf<String?>(null) }
    var errorGeneral by rememberSaveable { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Iniciar sesión",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(8.dp))
        Text(
            "Ingresa con tu alias de prueba para continuar",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = alias,
            onValueChange = {
                alias = it
                errorAlias = null
                errorGeneral = null
            },
            label = { Text("Alias") },
            singleLine = true,
            isError = errorAlias != null,
            supportingText = { errorAlias?.let { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(4.dp))
        OutlinedTextField(
            value = contrasena,
            onValueChange = {
                contrasena = it
                errorContrasena = null
                errorGeneral = null
            },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            isError = errorContrasena != null,
            supportingText = { errorContrasena?.let { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )

        errorGeneral?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                errorAlias = Validadores.alias(alias)
                errorContrasena = if (contrasena.isEmpty()) "Ingresa tu contraseña" else null
                if (errorAlias == null && errorContrasena == null) {
                    onLogin(alias, contrasena) { usuario ->
                        if (usuario != null) onLoginExitoso(usuario)
                        else errorGeneral = "Alias o contraseña incorrectos"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) {
            Text("Ingresar")
        }

        TextButton(onClick = onIrACrearCuenta) {
            Text("¿No tienes cuenta? Regístrate")
        }

        Spacer(Modifier.height(16.dp))
        Text(
            "Prueba: usuario_demo / 123456",
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen()
}