package com.tiendaemprendedor

import android.app.Application
import androidx.room.Room
import com.tiendaemprendedor.model.dao.*
import com.tiendaemprendedor.model.database.TiendaDatabase
import com.tiendaemprendedor.model.repository.*

/**
 * Application class para inicializar la base de datos y repositories
 */
class TiendaApplication : Application() {
    
    // Base de datos
    val database: TiendaDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            TiendaDatabase::class.java,
            TiendaDatabase.DATABASE_NAME
        ).build()
    }
    
    // DAOs
    private val categoriaDao: CategoriaDao get() = database.categoriaDao()
    private val productoDao: ProductoDao get() = database.productoDao()
    private val clienteDao: ClienteDao get() = database.clienteDao()
    private val ventaDao: VentaDao get() = database.ventaDao()
    private val pedidoDao: PedidoDao get() = database.pedidoDao()
    
    // Repositories
    val categoriaRepository: CategoriaRepository by lazy {
        CategoriaRepository(categoriaDao)
    }
    
    val productoRepository: ProductoRepository by lazy {
        ProductoRepository(productoDao)
    }
    
    val clienteRepository: ClienteRepository by lazy {
        ClienteRepository(clienteDao)
    }
    
    val ventaRepository: VentaRepository by lazy {
        VentaRepository(ventaDao, productoDao)
    }
    
    val pedidoRepository: PedidoRepository by lazy {
        PedidoRepository(pedidoDao)
    }
}

