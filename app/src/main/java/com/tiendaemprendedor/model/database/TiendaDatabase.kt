package com.tiendaemprendedor.model.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.tiendaemprendedor.model.dao.*
import com.tiendaemprendedor.model.entities.*

/**
 * Base de datos Room para la aplicación
 * Parte del MODELO en la arquitectura MVC
 */
@Database(
    entities = [
        Categoria::class,
        Producto::class,
        Persona::class,
        Cliente::class,
        Repartidor::class,
        Venta::class,
        DetalleVenta::class,
        Pedido::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class TiendaDatabase : RoomDatabase() {
    
    abstract fun categoriaDao(): CategoriaDao
    abstract fun productoDao(): ProductoDao
    abstract fun clienteDao(): ClienteDao
    abstract fun ventaDao(): VentaDao
    abstract fun pedidoDao(): PedidoDao
    
    companion object {
        const val DATABASE_NAME = "tienda_database"
    }
}

