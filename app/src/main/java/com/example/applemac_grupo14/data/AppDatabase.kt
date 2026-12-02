package com.example.applemac_grupo14.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.applemac_grupo14.model.Registro
import com.example.applemac_grupo14.model.Usuario

@Database(entities = [Usuario::class, Registro::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao
    abstract fun registroDao(): RegistroDao

    companion object {
        @Volatile private var instancia: AppDatabase? = null

        fun obtener(contexto: Context): AppDatabase =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    contexto.applicationContext,
                    AppDatabase::class.java,
                    "lemac_datalab.db"
                )
                    .addCallback(object : Callback() {
                        // Usuario de prueba (dato ficticio) al crear la base por primera vez
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            db.execSQL(
                                "INSERT INTO usuario (alias, contrasena, recordatorioActivo, horaRecordatorio) " +
                                        "VALUES ('usuario_demo', '123456', 0, NULL)"
                            )
                        }
                    })
                    .build()
                    .also { instancia = it }
            }
    }
}