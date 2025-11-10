package com.tiendaemprendedor.model.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entidad que representa un producto del inventario
 * Parte del MODELO en la arquitectura MVC
 */
@Entity(
    tableName = "producto",
    foreignKeys = [
        ForeignKey(
            entity = Categoria::class,
            parentColumns = ["id"],
            childColumns = ["categoriaId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index(value = ["categoriaId"])]
)
data class Producto(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val descripcion: String? = null,
    val precioVenta: Double,
    val precioCompra: Double,
    val stock: Int = 0,
    val categoriaId: Int? = null,
    val imagen: String? = null,
    val fechaCreacion: Long = System.currentTimeMillis(),
    val fechaActualizacion: Long = System.currentTimeMillis()
) {
    /**
     * Calcula la ganancia por unidad
     */
    fun calcularGanancia(): Double = precioVenta - precioCompra
    
    /**
     * Verifica si el stock está bajo (menor a 5 unidades)
     */
    fun tieneStockBajo(): Boolean = stock < 5
    
    /**
     * Verifica si hay stock suficiente para una cantidad
     */
    fun tieneStockSuficiente(cantidad: Int): Boolean = stock >= cantidad
}

