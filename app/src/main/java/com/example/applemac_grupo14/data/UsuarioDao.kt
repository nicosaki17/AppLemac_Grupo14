package com.example.applemac_grupo14.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.applemac_grupo14.model.Usuario

@Dao
interface UsuarioDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertar(usuario: Usuario): Long

    @Update
    suspend fun actualizar(usuario: Usuario)

    @Query("SELECT * FROM usuario WHERE LOWER(alias) = LOWER(:alias) AND contrasena = :contrasena LIMIT 1")
    suspend fun login(alias: String, contrasena: String): Usuario?

    @Query("SELECT COUNT(*) FROM usuario WHERE LOWER(alias) = LOWER(:alias)")
    suspend fun contarAlias(alias: String): Int
}