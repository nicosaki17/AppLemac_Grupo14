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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.applemac_grupo14.model.Usuario
import com.example.applemac_grupo14.model.Validadores

@Composable
fun RegisterScreen(
    onRegistrar: (String, String, (Usuario?) -> Unit) -> Unit = { _, _, r -> r(null) },
    onCuentaCreada: (Usuario) -> Unit = {},
    onVolverALogin: () -> Unit = {}
) {
    var alias by rememberSaveable { mutableStateOf("") }
    var contrasena by rememberSaveable { mutableStateOf("") }
    var confirmar by rememberSaveable { mutableStateOf("") }
    var errorAlias by rememberSaveable { mutableStateOf<String?>(null) }
    var errorContrasena by rememberSaveable { mutableStateOf<String?>(null) }
    var errorConfirmar by rememberSaveable { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Crear cuenta",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(8.dp))
        Text(
            "Usa un alias ficticio. No ingreses datos personales reales.",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = alias,
            onValueChange = { alias = it; errorAlias = null },
            label = { Text("Alias") },
            singleLine = true,
            isError = errorAlias != null,
            supportingText = { errorAlias?.let { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(4.dp))
        OutlinedTextField(
            value = contrasena,
            onValueChange = { contrasena = it; errorContrasena = null },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            isError = errorContrasena != null,
            supportingText = { errorContrasena?.let { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(4.dp))
        OutlinedTextField(
            value = confirmar,
            onValueChange = { confirmar = it; errorConfirmar = null },
            label = { Text("Confirmar contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            isError = errorConfirmar != null,
            supportingText = { errorConfirmar?.let { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = {
                errorAlias = Validadores.alias(alias)
                errorContrasena = Validadores.contrasena(contrasena)
                errorConfirmar = Validadores.confirmacion(contrasena, confirmar)

                if (errorAlias == null && errorContrasena == null && errorConfirmar == null) {
                    onRegistrar(alias, contrasena) { nuevo ->
                        if (nuevo != null) onCuentaCreada(nuevo)
                        else errorAlias = "Ese alias ya existe"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) {
            Text("Crear cuenta")
        }

        TextButton(onClick = onVolverALogin) {
            Text("¿Ya tienes cuenta? Inicia sesión")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
    RegisterScreen()
}