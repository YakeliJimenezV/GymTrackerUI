package com.example.gymtrackerpro.data.dao

import androidx.room.*
import com.example.gymtrackerpro.data.model.Rutina

@Dao
interface RutinaDao {

    @Insert
    suspend fun insertar(rutina: Rutina)

    @Update
    suspend fun actualizar(rutina: Rutina)

    @Delete
    suspend fun eliminar(rutina: Rutina)

    @Query("SELECT * FROM rutina WHERE usuario_id = :usuarioId ORDER BY fecha DESC")
    suspend fun listarPorUsuario(usuarioId: Int): List<Rutina>

    @Query("SELECT * FROM rutina WHERE id = :id LIMIT 1")
    suspend fun buscarPorId(id: Int): Rutina?

    @Query("SELECT COUNT(*) FROM rutina WHERE usuario_id = :id")
    suspend fun contarRutinas(id: Int): Int

    @Query("SELECT SUM(peso_kg * series * repeticiones) FROM rutina WHERE usuario_id = :id")
    suspend fun sumarKgTotales(id: Int): Double?
}