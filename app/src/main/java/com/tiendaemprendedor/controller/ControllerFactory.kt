package com.tiendaemprendedor.controller

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.tiendaemprendedor.TiendaApplication

/**
 * Factory para crear Controladores con dependencias
 * En MVC, los Controladores necesitan acceso a los Repositories (Modelo)
 */
class ControllerFactory(private val application: Application) : ViewModelProvider.Factory {
    
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val app = application as TiendaApplication
        
        return when {
            modelClass.isAssignableFrom(ProductoController::class.java) -> {
                ProductoController(application, app.productoRepository) as T
            }
            modelClass.isAssignableFrom(VentaController::class.java) -> {
                VentaController(application, app.ventaRepository) as T
            }
            modelClass.isAssignableFrom(PedidoController::class.java) -> {
                PedidoController(application, app.pedidoRepository) as T
            }
            modelClass.isAssignableFrom(ClienteController::class.java) -> {
                ClienteController(application, app.clienteRepository) as T
            }
            else -> throw IllegalArgumentException("Unknown Controller class: ${modelClass.name}")
        }
    }
}

