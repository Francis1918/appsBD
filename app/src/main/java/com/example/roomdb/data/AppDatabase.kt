package com.example.roomdb.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Tarea::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun tareaDao(): TareaDAO

    companion object {
        @Volatile
        private var INSTANCIA: AppDatabase? = null

        fun obtenerBaseDatos(context: Context): AppDatabase {
            return INSTANCIA ?: synchronized(this) {
                INSTANCIA ?: run {
                    val instancia = Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
                        "base_tareas"
                    ).build()
                    INSTANCIA = instancia
                    instancia
                }
            }
        }
    }
}
