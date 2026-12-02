package com.example.applemac_grupo14.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "usuario",
    indices = [Index(value = ["alias"], unique = true)]
)
data class Usuario(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val alias: String,
    val contrasena: String,
    val recordatorioActivo: Boolean = false,
    val horaRecordatorio: String? = null
)