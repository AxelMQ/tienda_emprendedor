package com.tiendaemprendedor.model.dao

import androidx.room.*
import com.tiendaemprendedor.model.entities.DetalleVenta
import com.tiendaemprendedor.model.entities.Venta
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones de Venta y DetalleVenta
 * Parte del MODELO en la arquitectura MVC
 */
@Dao
interface VentaDao {
    
    @Query("SELECT * FROM venta ORDER BY fecha DESC")
    fun getAllVentas(): Flow<List<Venta>>
    
    @Query("SELECT * FROM venta WHERE id = :id")
    suspend fun getVentaById(id: Int): Venta?
    
    @Query("SELECT * FROM venta WHERE fecha BETWEEN :fechaInicio AND :fechaFin")
    fun getVentasPorPeriodo(fechaInicio: Long, fechaFin: Long): Flow<List<Venta>>
    
    @Query("SELECT * FROM venta WHERE clienteId = :clienteId")
    fun getVentasPorCliente(clienteId: Int): Flow<List<Venta>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVenta(venta: Venta): Long
    
    @Update
    suspend fun updateVenta(venta: Venta)
    
    @Delete
    suspend fun deleteVenta(venta: Venta)
    
    // DetalleVenta
    @Query("SELECT * FROM detalle_venta WHERE ventaId = :ventaId")
    suspend fun getDetallesPorVenta(ventaId: Int): List<DetalleVenta>
    
    @Insert
    suspend fun insertDetalleVenta(detalle: DetalleVenta)
    
    @Insert
    suspend fun insertDetallesVenta(detalles: List<DetalleVenta>)
    
    @Query("SELECT SUM(montoTotal) FROM venta WHERE fecha BETWEEN :fechaInicio AND :fechaFin")
    suspend fun getTotalVentasPorPeriodo(fechaInicio: Long, fechaFin: Long): Double?
}

