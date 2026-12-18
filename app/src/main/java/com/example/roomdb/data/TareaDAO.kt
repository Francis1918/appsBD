package com.example.roomdb.data
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface TareaDAO {
    //insertar una tarea
    @Insert
    suspend fun insertar(tarea: Tarea)
    //seleccionar
    @Query("SELECT * FROM tarea")
    suspend fun obtenerTodas(): List<Tarea>
    //seleccionar tarea por id
    @Query("SELECT * FROM tarea WHERE id = :id")
    suspend fun obtenerPorId(id: Int): Tarea?

    //eliminar una tarea por id
    @Delete
    suspend fun eliminar(tarea: Tarea)

    //eliminar todas las tareas
    @Query("DELETE FROM tarea")
    suspend fun eliminartodas()
    //actualizar una tarea
    @Update
    suspend fun actualizar(tarea: Tarea)

}
