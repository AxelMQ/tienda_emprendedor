package com.tiendaemprendedor.model.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entidad que representa una venta
 * Parte del MODELO en la arquitectura MVC
 */
@Entity(
    tableName = "venta",
    foreignKeys = [
        ForeignKey(
            entity = Cliente::class,
            parentColumns = ["id"],
            childColumns = ["clienteId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index(value = ["clienteId"]), Index(value = ["fecha"])]
)
data class Venta(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val clienteId: Int? = null,
    val fecha: Long = System.currentTimeMillis(),
    val estado: EstadoVenta = EstadoVenta.COMPLETADA,
    val metodoPago: MetodoPago,
    val costoDelivery: Double = 0.0,
    val montoTotal: Double
) {
    enum class EstadoVenta {
        COMPLETADA, CANCELADA, PENDIENTE
    }
    
    enum class MetodoPago {
        EFECTIVO, TRANSFERENCIA, TARJETA
    }
}

