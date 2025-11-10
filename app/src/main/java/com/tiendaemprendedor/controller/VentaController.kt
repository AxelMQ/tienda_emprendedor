package com.tiendaemprendedor.controller

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.tiendaemprendedor.model.entities.DetalleVenta
import com.tiendaemprendedor.model.entities.Venta
import com.tiendaemprendedor.model.repository.VentaRepository
import kotlinx.coroutines.launch

/**
 * Controlador para Venta
 * Parte del CONTROLADOR en la arquitectura MVC
 */
class VentaController(
    application: android.app.Application,
    private val repository: VentaRepository
) : Controller(application) {
    
    val ventas: LiveData<List<Venta>> = repository.getAllVentas().asLiveData()
    
    private val _mensaje = MutableLiveData<String>()
    val mensaje: LiveData<String> = _mensaje
    
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error
    
    private val _ventaRegistrada = MutableLiveData<Long>()
    val ventaRegistrada: LiveData<Long> = _ventaRegistrada
    
    fun getVentasPorPeriodo(fechaInicio: Long, fechaFin: Long): LiveData<List<Venta>> = 
        repository.getVentasPorPeriodo(fechaInicio, fechaFin).asLiveData()
    
    fun getVentasPorCliente(clienteId: Int): LiveData<List<Venta>> = 
        repository.getVentasPorCliente(clienteId).asLiveData()
    
    fun registrarVenta(venta: Venta, detalles: List<DetalleVenta>) {
        viewModelScope.launch {
            try {
                val ventaId = repository.registrarVenta(venta, detalles)
                _ventaRegistrada.value = ventaId
                _mensaje.value = "Venta registrada exitosamente"
            } catch (e: Exception) {
                _error.value = "Error al registrar venta: ${e.message}"
            }
        }
    }
    
    suspend fun getDetallesPorVenta(ventaId: Int) = repository.getDetallesPorVenta(ventaId)
    
    suspend fun getTotalVentasPorPeriodo(fechaInicio: Long, fechaFin: Long): Double = 
        repository.getTotalVentasPorPeriodo(fechaInicio, fechaFin)
}

