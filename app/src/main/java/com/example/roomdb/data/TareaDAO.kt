package com.example.roomdb.data
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TareaDAO {
    //insertar una tarea
    @Insert
    suspend fun insertar(tarea: Tarea)
    //seleccionar
    @Query("SELECT * FROM tareas")
    suspend fun obtenerTodas(): List<Tarea>
    //seleccionar tarea por id
    @Query("SELECT * FROM tareas WHERE id = :id")
    suspend fun obtenerPorId(id: Int): Tarea?

    //eliminar una tarea por id

    //eliminar todas las tareas

    //

}
