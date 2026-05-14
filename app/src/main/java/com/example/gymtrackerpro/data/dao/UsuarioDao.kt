package com.example.gymtrackerpro.data.dao

import androidx.room.*
import com.example.gymtrackerpro.data.model.Usuario

@Dao
interface UsuarioDao {

    @Insert
    suspend fun insertar(usuario: Usuario)

    @Query("SELECT * FROM usuario WHERE nombre_usuario = :user AND password = :pass LIMIT 1")
    suspend fun buscarPorCredenciales(user: String, pass: String): Usuario?

    @Query("SELECT * FROM usuario WHERE id = :id LIMIT 1")
    suspend fun buscarPorId(id: Int): Usuario?

    @Query("SELECT * FROM usuario WHERE nombre_usuario = :user LIMIT 1")
    suspend fun buscarPorNombreUsuario(user: String): Usuario?
}