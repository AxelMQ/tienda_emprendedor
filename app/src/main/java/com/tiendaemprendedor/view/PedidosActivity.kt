package com.tiendaemprendedor.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.tiendaemprendedor.R
import com.tiendaemprendedor.controller.PedidoController
import com.tiendaemprendedor.controller.ControllerFactory

/**
 * Activity para gestionar pedidos
 * Parte de la VISTA en la arquitectura MVC
 */
class PedidosActivity : AppCompatActivity() {
    
    private lateinit var controller: PedidoController
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pedidos)
        
        // Inicializar Controller (Controlador en MVC)
        controller = ViewModelProvider(
            this,
            ControllerFactory(application)
        )[PedidoController::class.java]
    }
}

