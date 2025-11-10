package com.tiendaemprendedor.model.dao

import androidx.room.*
import com.tiendaemprendedor.model.entities.Cliente
import com.tiendaemprendedor.model.entities.Persona
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones de Cliente y Persona
 * Parte del MODELO en la arquitectura MVC
 */
@Dao
interface ClienteDao {
    
    @Query("""
        SELECT c.*, p.nombre, p.celular 
        FROM cliente c
        INNER JOIN persona p ON c.id = p.id
        WHERE p.tipo = 'CLIENTE'
        ORDER BY p.nombre ASC
    """)
    fun getAllClientes(): Flow<List<ClienteConPersona>>
    
    @Query("SELECT * FROM persona WHERE id = :id AND tipo = 'CLIENTE'")
    suspend fun getPersonaClienteById(id: Int): Persona?
    
    @Query("""
        SELECT c.*, p.nombre, p.celular 
        FROM cliente c
        INNER JOIN persona p ON c.id = p.id
        WHERE p.nombre LIKE '%' || :nombre || '%' OR p.celular LIKE '%' || :busqueda || '%'
    """)
    suspend fun buscarClientes(nombre: String, busqueda: String): List<ClienteConPersona>
    
    @Insert
    suspend fun insertPersona(persona: Persona): Long
    
    @Insert
    suspend fun insertCliente(cliente: Cliente)
    
    @Update
    suspend fun updatePersona(persona: Persona)
    
    @Update
    suspend fun updateCliente(cliente: Cliente)
    
    @Delete
    suspend fun deletePersona(persona: Persona)
    
    @Delete
    suspend fun deleteCliente(cliente: Cliente)
    
    // Clase de datos para resultados combinados
    data class ClienteConPersona(
        val id: Int,
        val nombre: String,
        val celular: String?,
        val direccion: String?,
        val notas: String?
    )
}

