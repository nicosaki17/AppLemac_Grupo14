package com.example.applemac_grupo14.model

data class Usuario(
    val nombre: String,
    val correo: String,
    val contrasena: String
)

object UsuarioRepositorio {
    private val usuarios = mutableListOf(
        Usuario("John Doe", "johndoe@lemac.cl", "123456"),
        Usuario("Andres Olguin", "olguinandres@lemac.cl", "12345678")
    )

    fun login(correo: String, contrasena: String): Usuario? =
        usuarios.firstOrNull {
            it.correo.equals(correo.trim(), ignoreCase = true) &&
                    it.contrasena == contrasena
        }

    fun existeCorreo(correo: String): Boolean =
        usuarios.any { it.correo.equals(correo.trim(), ignoreCase = true)}

    fun registrar(usuario: Usuario){
        usuarios.add(usuario.copy(correo = usuario.correo.trim()))
    }
}