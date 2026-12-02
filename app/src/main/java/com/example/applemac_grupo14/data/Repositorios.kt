package com.example.applemac_grupo14.data

import com.example.applemac_grupo14.model.Registro
import com.example.applemac_grupo14.model.Usuario
import kotlinx.coroutines.flow.Flow

class UsuarioRepository(private val dao: UsuarioDao) {
    suspend fun login(alias: String, contrasena: String): Usuario? =
        dao.login(alias.trim(), contrasena)

    /** Devuelve el usuario creado, o null si el alias ya existe. */
    suspend fun registrar(alias: String, contrasena: String): Usuario? {
        val limpio = alias.trim()
        if (dao.contarAlias(limpio) > 0) return null
        val id = dao.insertar(Usuario(alias = limpio, contrasena = contrasena)).toInt()
        return Usuario(id = id, alias = limpio, contrasena = contrasena)
    }

    suspend fun actualizar(usuario: Usuario) = dao.actualizar(usuario)
}

class RegistroRepository(private val dao: RegistroDao) {
    fun observar(idUsuario: Int): Flow<List<Registro>> = dao.observarDeUsuario(idUsuario)
    suspend fun insertar(registro: Registro) = dao.insertar(registro)
    suspend fun actualizar(registro: Registro) = dao.actualizar(registro)
    suspend fun eliminar(registro: Registro) = dao.eliminar(registro)
}