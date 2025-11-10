package com.tiendaemprendedor.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.tiendaemprendedor.R
import com.tiendaemprendedor.controller.ClienteController
import com.tiendaemprendedor.controller.ControllerFactory

/**
 * Activity para gestionar clientes
 * Parte de la VISTA en la arquitectura MVC
 */
class ClientesActivity : AppCompatActivity() {
    
    private lateinit var controller: ClienteController
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clientes)
        
        // Inicializar Controller (Controlador en MVC)
        controller = ViewModelProvider(
            this,
            ControllerFactory(application)
        )[ClienteController::class.java]
    }
}

