package com.tiendaemprendedor.model.repository

import com.tiendaemprendedor.model.dao.VentaDao
import com.tiendaemprendedor.model.dao.ProductoDao
import com.tiendaemprendedor.model.entities.DetalleVenta
import com.tiendaemprendedor.model.entities.Venta
import kotlinx.coroutines.flow.Flow

/**
 * Repository para Venta
 * Contiene la lógica de negocio para ventas
 * Parte del MODELO en la arquitectura MVC
 */
class VentaRepository(
    private val ventaDao: VentaDao,
    private val productoDao: ProductoDao
) {
    
    fun getAllVentas(): Flow<List<Venta>> = ventaDao.getAllVentas()
    
    suspend fun getVentaById(id: Int): Venta? = ventaDao.getVentaById(id)
    
    fun getVentasPorPeriodo(fechaInicio: Long, fechaFin: Long): Flow<List<Venta>> = 
        ventaDao.getVentasPorPeriodo(fechaInicio, fechaFin)
    
    fun getVentasPorCliente(clienteId: Int): Flow<List<Venta>> = 
        ventaDao.getVentasPorCliente(clienteId)
    
    suspend fun getDetallesPorVenta(ventaId: Int): List<DetalleVenta> = 
        ventaDao.getDetallesPorVenta(ventaId)
    
    /**
     * Registra una venta completa con sus detalles y actualiza el stock
     */
    suspend fun registrarVenta(
        venta: Venta,
        detalles: List<DetalleVenta>
    ): Long {
        // Validar stock antes de registrar
        detalles.forEach { detalle ->
            val producto = productoDao.getProductoById(detalle.productoId)
            if (producto == null || !producto.tieneStockSuficiente(detalle.cantidad)) {
                throw IllegalStateException("Stock insuficiente para el producto: ${producto?.nombre}")
            }
        }
        
        // Insertar venta
        val ventaId = ventaDao.insertVenta(venta)
        
        // Insertar detalles
        val detallesConVentaId = detalles.map { it.copy(ventaId = ventaId.toInt()) }
        ventaDao.insertDetallesVenta(detallesConVentaId)
        
        // Actualizar stock
        detalles.forEach { detalle ->
            productoDao.reducirStock(detalle.productoId, detalle.cantidad)
        }
        
        return ventaId
    }
    
    suspend fun updateVenta(venta: Venta) = ventaDao.updateVenta(venta)
    
    suspend fun deleteVenta(venta: Venta) = ventaDao.deleteVenta(venta)
    
    suspend fun getTotalVentasPorPeriodo(fechaInicio: Long, fechaFin: Long): Double = 
        ventaDao.getTotalVentasPorPeriodo(fechaInicio, fechaFin) ?: 0.0
}

