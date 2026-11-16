package com.example.applemac_grupo14.model

data class Usuario(
    val id: Int,
    val alias: String,
    val contrasena: String,
    val recordatorioActivo: Boolean = false,
    val horaRecordatorio: String? = null
)

object UsuarioRepositorio {
    private val usuarios = mutableListOf(
        Usuario(1, "usuario_demo", "123456"),
        Usuario(2, "usuario_prueba", "abc12345")
    )

    var usuarioActual: Usuario? = null
        private set

    fun login(alias: String, contrasena: String): Usuario? {
        val usuario = usuarios.firstOrNull {
            it.alias.equals(alias.trim(), ignoreCase = true) &&
                    it.contrasena == contrasena
        }
        usuarioActual = usuario
        return usuario
    }

    fun existeAlias(alias: String): Boolean =
        usuarios.any { it.alias.equals(alias.trim(), ignoreCase = true) }

    fun registrar(alias: String, contrasena: String): Usuario {
        val nuevo = Usuario(
            id = (usuarios.maxOfOrNull { it.id } ?: 0) + 1,
            alias = alias.trim(),
            contrasena = contrasena
        )
        usuarios.add(nuevo)
        usuarioActual = nuevo
        return nuevo
    }

    fun cerrarSesion() {
        usuarioActual = null
    }
    fun guardarRecordatorio(activo: Boolean, hora: String?) {
        val actual = usuarioActual ?: return
        val actualizado = actual.copy(recordatorioActivo = activo, horaRecordatorio = hora)
        val i = usuarios.indexOfFirst { it.id == actual.id }
        if (i >= 0) usuarios[i] = actualizado
        usuarioActual = actualizado
    }
}