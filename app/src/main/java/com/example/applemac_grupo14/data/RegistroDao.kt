package com.example.applemac_grupo14.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.applemac_grupo14.model.Registro
import kotlinx.coroutines.flow.Flow

@Dao
interface RegistroDao {
    @Insert                                   // Create
    suspend fun insertar(registro: Registro): Long

    @Query("SELECT * FROM registro WHERE idUsuario = :idUsuario ORDER BY fechaHora DESC")
    fun observarDeUsuario(idUsuario: Int): Flow<List<Registro>>   // Read

    @Update                                   // Update
    suspend fun actualizar(registro: Registro)

    @Delete                                   // Delete
    suspend fun eliminar(registro: Registro)
}