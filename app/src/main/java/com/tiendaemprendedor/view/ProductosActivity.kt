package com.tiendaemprendedor.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tiendaemprendedor.R
import com.tiendaemprendedor.controller.ProductoController
import com.tiendaemprendedor.controller.ControllerFactory

/**
 * Activity para gestionar productos
 * Parte de la VISTA en la arquitectura MVC
 */
class ProductosActivity : AppCompatActivity() {
    
    private lateinit var controller: ProductoController
    private lateinit var recyclerView: RecyclerView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_productos)
        
        // Inicializar Controller (Controlador en MVC)
        controller = ViewModelProvider(
            this,
            ControllerFactory(application)
        )[ProductoController::class.java]
        
        // Configurar RecyclerView
        recyclerView = findViewById(R.id.recycler_productos)
        recyclerView.layoutManager = LinearLayoutManager(this)
        
        // Observar productos desde el Controller
        controller.productos.observe(this) { _ ->
            // TODO: Actualizar adapter con productos
        }
        
        // Observar mensajes
        controller.mensaje.observe(this) { _ ->
            // TODO: Mostrar mensaje de éxito
        }
        
        controller.error.observe(this) { _ ->
            // TODO: Mostrar mensaje de error
        }
    }
}

