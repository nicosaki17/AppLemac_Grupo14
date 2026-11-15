package com.example.applemac_grupo14.model

object Validadores {

    // Cada función devuelve el mensaje de error, o null si el valor es válido.

    fun alias(valor: String): String? {
        val v = valor.trim()
        return when {
            v.isEmpty() -> "Ingresa un alias"
            v.length < 3 -> "Mínimo 3 caracteres"
            v.length > 20 -> "Máximo 20 caracteres"
            !v.all { it.isLetterOrDigit() || it == '_' } ->
                "Solo letras, números y guion bajo"
            else -> null
        }
    }

    fun contrasena(valor: String): String? = when {
        valor.isEmpty() -> "Ingresa una contraseña"
        valor.length < 6 -> "Mínimo 6 caracteres"
        valor.length > 20 -> "Máximo 20 caracteres"
        else -> null
    }

    fun confirmacion(contrasena: String, confirmar: String): String? = when {
        confirmar.isEmpty() -> "Repite la contraseña"
        contrasena != confirmar -> "Las contraseñas no coinciden"
        else -> null
    }

    fun intensidad(valor: Int?): String? = when {
        valor == null -> "Selecciona una intensidad"
        valor !in 1..10 -> "La intensidad debe estar entre 1 y 10"
        else -> null
    }

    fun contexto(valor: String): String? =
        if (valor.length > 100) "Máximo 100 caracteres" else null

    fun nota(valor: String): String? =
        if (valor.length > 200) "Máximo 200 caracteres" else null
}