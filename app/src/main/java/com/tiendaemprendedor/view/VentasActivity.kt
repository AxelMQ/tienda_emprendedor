package com.tiendaemprendedor.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.tiendaemprendedor.R
import com.tiendaemprendedor.controller.VentaController
import com.tiendaemprendedor.controller.ControllerFactory

/**
 * Activity para gestionar ventas
 * Parte de la VISTA en la arquitectura MVC
 */
class VentasActivity : AppCompatActivity() {
    
    private lateinit var controller: VentaController
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ventas)
        
        // Inicializar Controller (Controlador en MVC)
        controller = ViewModelProvider(
            this,
            ControllerFactory(application)
        )[VentaController::class.java]
        
        // Observar ventas
        controller.ventas.observe(this) { _ ->
            // TODO: Actualizar UI con ventas
        }
    }
}

