package com.tiendaemprendedor.model.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entidad que representa un detalle de venta (producto dentro de una venta)
 * Parte del MODELO en la arquitectura MVC
 */
@Entity(
    tableName = "detalle_venta",
    foreignKeys = [
        ForeignKey(
            entity = Venta::class,
            parentColumns = ["id"],
            childColumns = ["ventaId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Producto::class,
            parentColumns = ["id"],
            childColumns = ["productoId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["ventaId"]), Index(value = ["productoId"])]
)
data class DetalleVenta(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val ventaId: Int,
    val productoId: Int,
    val cantidad: Int,
    val precioUnitario: Double,
    val subtotal: Double
) {
    /**
     * Calcula el subtotal basado en cantidad y precio unitario
     */
    fun calcularSubtotal(): Double = cantidad * precioUnitario
}

