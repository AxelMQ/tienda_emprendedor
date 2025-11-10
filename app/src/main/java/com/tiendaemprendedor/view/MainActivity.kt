package com.tiendaemprendedor.view

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.tiendaemprendedor.R

/**
 * Activity principal con navegación
 * Parte de la VISTA en la arquitectura MVC
 */
class MainActivity : AppCompatActivity() {
    
    private lateinit var bottomNavigation: BottomNavigationView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        bottomNavigation = findViewById(R.id.bottom_navigation)
        
        // Configurar navegación del bottom navigation
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_productos -> {
                    startActivity(Intent(this, ProductosActivity::class.java))
                    true
                }
                R.id.nav_ventas -> {
                    startActivity(Intent(this, VentasActivity::class.java))
                    true
                }
                R.id.nav_pedidos -> {
                    startActivity(Intent(this, PedidosActivity::class.java))
                    true
                }
                R.id.nav_clientes -> {
                    startActivity(Intent(this, ClientesActivity::class.java))
                    true
                }
                R.id.nav_reportes -> {
                    startActivity(Intent(this, ReportesActivity::class.java))
                    true
                }
                else -> false
            }
        }
        
        // Configurar clicks en las tarjetas del dashboard
        setupCardClicks()
    }
    
    /**
     * Configura los listeners de click para las tarjetas del dashboard
     */
    private fun setupCardClicks() {
        findViewById<View>(R.id.card_productos).setOnClickListener {
            startActivity(Intent(this, ProductosActivity::class.java))
        }
        
        findViewById<View>(R.id.card_ventas).setOnClickListener {
            startActivity(Intent(this, VentasActivity::class.java))
        }
        
        findViewById<View>(R.id.card_pedidos).setOnClickListener {
            startActivity(Intent(this, PedidosActivity::class.java))
        }
        
        findViewById<View>(R.id.card_clientes).setOnClickListener {
            startActivity(Intent(this, ClientesActivity::class.java))
        }
        
        findViewById<View>(R.id.card_reportes).setOnClickListener {
            startActivity(Intent(this, ReportesActivity::class.java))
        }
    }
}

