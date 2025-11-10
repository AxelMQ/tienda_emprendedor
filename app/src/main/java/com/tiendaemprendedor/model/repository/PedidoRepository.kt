package com.tiendaemprendedor.model.repository

import com.tiendaemprendedor.model.dao.PedidoDao
import com.tiendaemprendedor.model.entities.Pedido
import kotlinx.coroutines.flow.Flow

/**
 * Repository para Pedido
 * Parte del MODELO en la arquitectura MVC
 */
class PedidoRepository(private val pedidoDao: PedidoDao) {
    
    fun getAllPedidos(): Flow<List<Pedido>> = pedidoDao.getAllPedidos()
    
    suspend fun getPedidoById(id: Int): Pedido? = pedidoDao.getPedidoById(id)
    
    suspend fun getPedidoPorVenta(ventaId: Int): Pedido? = pedidoDao.getPedidoPorVenta(ventaId)
    
    fun getPedidosPorEstado(estado: Pedido.EstadoPedido): Flow<List<Pedido>> = 
        pedidoDao.getPedidosPorEstado(estado)
    
    fun getPedidosPorRepartidor(repartidorId: Int): Flow<List<Pedido>> = 
        pedidoDao.getPedidosPorRepartidor(repartidorId)
    
    suspend fun insertPedido(pedido: Pedido): Long = pedidoDao.insertPedido(pedido)
    
    suspend fun updatePedido(pedido: Pedido) = pedidoDao.updatePedido(pedido)
    
    suspend fun actualizarEstadoPedido(pedidoId: Int, nuevoEstado: Pedido.EstadoPedido) {
        val pedido = pedidoDao.getPedidoById(pedidoId)
        if (pedido != null) {
            val pedidoActualizado = pedido.copy(
                estado = nuevoEstado,
                fechaEntrega = if (nuevoEstado == Pedido.EstadoPedido.ENTREGADO) 
                    System.currentTimeMillis() else pedido.fechaEntrega
            )
            pedidoDao.updatePedido(pedidoActualizado)
        }
    }
    
    suspend fun deletePedido(pedido: Pedido) = pedidoDao.deletePedido(pedido)
}

