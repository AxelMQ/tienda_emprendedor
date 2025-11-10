package com.tiendaemprendedor.controller

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.tiendaemprendedor.model.entities.Pedido
import com.tiendaemprendedor.model.repository.PedidoRepository
import kotlinx.coroutines.launch

/**
 * Controlador para Pedido
 * Parte del CONTROLADOR en la arquitectura MVC
 */
class PedidoController(
    application: android.app.Application,
    private val repository: PedidoRepository
) : Controller(application) {
    
    val pedidos: LiveData<List<Pedido>> = repository.getAllPedidos().asLiveData()
    
    private val _mensaje = MutableLiveData<String>()
    val mensaje: LiveData<String> = _mensaje
    
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error
    
    fun getPedidosPorEstado(estado: Pedido.EstadoPedido): LiveData<List<Pedido>> = 
        repository.getPedidosPorEstado(estado).asLiveData()
    
    fun getPedidosPorRepartidor(repartidorId: Int): LiveData<List<Pedido>> = 
        repository.getPedidosPorRepartidor(repartidorId).asLiveData()
    
    fun insertPedido(pedido: Pedido) {
        viewModelScope.launch {
            try {
                repository.insertPedido(pedido)
                _mensaje.value = "Pedido creado exitosamente"
            } catch (e: Exception) {
                _error.value = "Error al crear pedido: ${e.message}"
            }
        }
    }
    
    fun actualizarEstadoPedido(pedidoId: Int, nuevoEstado: Pedido.EstadoPedido) {
        viewModelScope.launch {
            try {
                repository.actualizarEstadoPedido(pedidoId, nuevoEstado)
                _mensaje.value = "Estado del pedido actualizado"
            } catch (e: Exception) {
                _error.value = "Error al actualizar pedido: ${e.message}"
            }
        }
    }
    
    fun deletePedido(pedido: Pedido) {
        viewModelScope.launch {
            try {
                repository.deletePedido(pedido)
                _mensaje.value = "Pedido eliminado exitosamente"
            } catch (e: Exception) {
                _error.value = "Error al eliminar pedido: ${e.message}"
            }
        }
    }
}

