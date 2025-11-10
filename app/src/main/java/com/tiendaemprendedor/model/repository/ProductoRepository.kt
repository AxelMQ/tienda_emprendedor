package com.tiendaemprendedor.model.repository

import com.tiendaemprendedor.model.dao.ProductoDao
import com.tiendaemprendedor.model.entities.Producto
import kotlinx.coroutines.flow.Flow

/**
 * Repository para Producto
 * Abstrae el acceso a datos y contiene lógica de negocio
 * Parte del MODELO en la arquitectura MVC
 */
class ProductoRepository(private val productoDao: ProductoDao) {
    
    fun getAllProductos(): Flow<List<Producto>> = productoDao.getAllProductos()
    
    suspend fun getProductoById(id: Int): Producto? = productoDao.getProductoById(id)
    
    fun getProductosPorCategoria(categoriaId: Int): Flow<List<Producto>> = 
        productoDao.getProductosPorCategoria(categoriaId)
    
    fun buscarProductosPorNombre(nombre: String): Flow<List<Producto>> = 
        productoDao.buscarProductosPorNombre(nombre)
    
    fun getProductosConStockBajo(): Flow<List<Producto>> = 
        productoDao.getProductosConStockBajo()
    
    suspend fun insertProducto(producto: Producto): Long = productoDao.insertProducto(producto)
    
    suspend fun updateProducto(producto: Producto) = productoDao.updateProducto(
        producto.copy(fechaActualizacion = System.currentTimeMillis())
    )
    
    suspend fun deleteProducto(producto: Producto) = productoDao.deleteProducto(producto)
    
    suspend fun reducirStock(productoId: Int, cantidad: Int) {
        val producto = productoDao.getProductoById(productoId)
        if (producto != null && producto.tieneStockSuficiente(cantidad)) {
            productoDao.reducirStock(productoId, cantidad)
        } else {
            throw IllegalStateException("Stock insuficiente para el producto")
        }
    }
    
    suspend fun aumentarStock(productoId: Int, cantidad: Int) = 
        productoDao.aumentarStock(productoId, cantidad)
}

