package com.tiendaemprendedor.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.tiendaemprendedor.R

/**
 * Activity para visualizar reportes
 * Parte de la VISTA en la arquitectura MVC
 */
class ReportesActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reportes)
    }
}

