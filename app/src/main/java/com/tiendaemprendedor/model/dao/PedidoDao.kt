package com.tiendaemprendedor.model.dao

import androidx.room.*
import com.tiendaemprendedor.model.entities.Pedido
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones de Pedido
 * Parte del MODELO en la arquitectura MVC
 */
@Dao
interface PedidoDao {
    
    @Query("SELECT * FROM pedido ORDER BY fechaCreacion DESC")
    fun getAllPedidos(): Flow<List<Pedido>>
    
    @Query("SELECT * FROM pedido WHERE id = :id")
    suspend fun getPedidoById(id: Int): Pedido?
    
    @Query("SELECT * FROM pedido WHERE ventaId = :ventaId")
    suspend fun getPedidoPorVenta(ventaId: Int): Pedido?
    
    @Query("SELECT * FROM pedido WHERE estado = :estado")
    fun getPedidosPorEstado(estado: Pedido.EstadoPedido): Flow<List<Pedido>>
    
    @Query("SELECT * FROM pedido WHERE repartidorId = :repartidorId")
    fun getPedidosPorRepartidor(repartidorId: Int): Flow<List<Pedido>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPedido(pedido: Pedido): Long
    
    @Update
    suspend fun updatePedido(pedido: Pedido)
    
    @Delete
    suspend fun deletePedido(pedido: Pedido)
}

