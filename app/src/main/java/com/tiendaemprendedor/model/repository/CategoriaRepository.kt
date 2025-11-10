package com.tiendaemprendedor.model.repository

import com.tiendaemprendedor.model.dao.CategoriaDao
import com.tiendaemprendedor.model.entities.Categoria
import kotlinx.coroutines.flow.Flow

/**
 * Repository para Categoria
 * Parte del MODELO en la arquitectura MVC
 */
class CategoriaRepository(private val categoriaDao: CategoriaDao) {
    
    fun getAllCategorias(): Flow<List<Categoria>> = categoriaDao.getAllCategorias()
    
    suspend fun getCategoriaById(id: Int): Categoria? = categoriaDao.getCategoriaById(id)
    
    suspend fun buscarCategoriaPorNombre(nombre: String): List<Categoria> = 
        categoriaDao.buscarCategoriaPorNombre(nombre)
    
    suspend fun insertCategoria(categoria: Categoria): Long = categoriaDao.insertCategoria(categoria)
    
    suspend fun updateCategoria(categoria: Categoria) = categoriaDao.updateCategoria(categoria)
    
    suspend fun deleteCategoria(categoria: Categoria) = categoriaDao.deleteCategoria(categoria)
}

