package com.tiendaemprendedor.model.dao

import androidx.room.*
import com.tiendaemprendedor.model.entities.Producto
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones de Producto
 * Parte del MODELO en la arquitectura MVC
 */
@Dao
interface ProductoDao {
    
    @Query("SELECT * FROM producto ORDER BY nombre ASC")
    fun getAllProductos(): Flow<List<Producto>>
    
    @Query("SELECT * FROM producto WHERE id = :id")
    suspend fun getProductoById(id: Int): Producto?
    
    @Query("SELECT * FROM producto WHERE categoriaId = :categoriaId")
    fun getProductosPorCategoria(categoriaId: Int): Flow<List<Producto>>
    
    @Query("SELECT * FROM producto WHERE nombre LIKE '%' || :nombre || '%'")
    fun buscarProductosPorNombre(nombre: String): Flow<List<Producto>>
    
    @Query("SELECT * FROM producto WHERE stock < 5")
    fun getProductosConStockBajo(): Flow<List<Producto>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProducto(producto: Producto): Long
    
    @Update
    suspend fun updateProducto(producto: Producto)
    
    @Delete
    suspend fun deleteProducto(producto: Producto)
    
    @Query("UPDATE producto SET stock = stock - :cantidad WHERE id = :productoId")
    suspend fun reducirStock(productoId: Int, cantidad: Int)
    
    @Query("UPDATE producto SET stock = stock + :cantidad WHERE id = :productoId")
    suspend fun aumentarStock(productoId: Int, cantidad: Int)
}

