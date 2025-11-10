package com.tiendaemprendedor.model.dao

import androidx.room.*
import com.tiendaemprendedor.model.entities.Categoria
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones de Categoría
 * Parte del MODELO en la arquitectura MVC
 */
@Dao
interface CategoriaDao {
    
    @Query("SELECT * FROM categoria ORDER BY nombre ASC")
    fun getAllCategorias(): Flow<List<Categoria>>
    
    @Query("SELECT * FROM categoria WHERE id = :id")
    suspend fun getCategoriaById(id: Int): Categoria?
    
    @Query("SELECT * FROM categoria WHERE nombre LIKE :nombre")
    suspend fun buscarCategoriaPorNombre(nombre: String): List<Categoria>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategoria(categoria: Categoria): Long
    
    @Update
    suspend fun updateCategoria(categoria: Categoria)
    
    @Delete
    suspend fun deleteCategoria(categoria: Categoria)
    
    @Query("DELETE FROM categoria WHERE id = :id")
    suspend fun deleteCategoriaById(id: Int)
}

