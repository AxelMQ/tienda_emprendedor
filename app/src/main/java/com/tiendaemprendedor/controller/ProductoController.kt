package com.tiendaemprendedor.controller

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.tiendaemprendedor.model.entities.Producto
import com.tiendaemprendedor.model.repository.ProductoRepository
import kotlinx.coroutines.launch

/**
 * Controlador para Producto
 * Parte del CONTROLADOR en la arquitectura MVC
 * Intermedia entre la Vista (Activity) y el Modelo (Repository)
 */
class ProductoController(
    application: android.app.Application,
    private val repository: ProductoRepository
) : Controller(application) {
    
    val productos: LiveData<List<Producto>> = repository.getAllProductos().asLiveData()
    val productosStockBajo: LiveData<List<Producto>> = repository.getProductosConStockBajo().asLiveData()
    
    private val _mensaje = MutableLiveData<String>()
    val mensaje: LiveData<String> = _mensaje
    
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error
    
    fun buscarProductos(nombre: String): LiveData<List<Producto>> = 
        repository.buscarProductosPorNombre(nombre).asLiveData()
    
    fun getProductosPorCategoria(categoriaId: Int): LiveData<List<Producto>> = 
        repository.getProductosPorCategoria(categoriaId).asLiveData()
    
    fun insertProducto(producto: Producto) {
        viewModelScope.launch {
            try {
                repository.insertProducto(producto)
                _mensaje.value = "Producto guardado exitosamente"
            } catch (e: Exception) {
                _error.value = "Error al guardar producto: ${e.message}"
            }
        }
    }
    
    fun updateProducto(producto: Producto) {
        viewModelScope.launch {
            try {
                repository.updateProducto(producto)
                _mensaje.value = "Producto actualizado exitosamente"
            } catch (e: Exception) {
                _error.value = "Error al actualizar producto: ${e.message}"
            }
        }
    }
    
    fun deleteProducto(producto: Producto) {
        viewModelScope.launch {
            try {
                repository.deleteProducto(producto)
                _mensaje.value = "Producto eliminado exitosamente"
            } catch (e: Exception) {
                _error.value = "Error al eliminar producto: ${e.message}"
            }
        }
    }
}

