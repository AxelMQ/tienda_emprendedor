package com.tiendaemprendedor.model.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entidad que representa un pedido de envío
 * Parte del MODELO en la arquitectura MVC
 */
@Entity(
    tableName = "pedido",
    foreignKeys = [
        ForeignKey(
            entity = Venta::class,
            parentColumns = ["id"],
            childColumns = ["ventaId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Repartidor::class,
            parentColumns = ["id"],
            childColumns = ["repartidorId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index(value = ["ventaId"]), Index(value = ["repartidorId"]), Index(value = ["estado"])]
)
data class Pedido(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val ventaId: Int,
    val repartidorId: Int? = null,
    val direccionEntrega: String,
    val estado: EstadoPedido = EstadoPedido.PENDIENTE,
    val fechaCreacion: Long = System.currentTimeMillis(),
    val fechaEntrega: Long? = null
) {
    enum class EstadoPedido {
        PENDIENTE, EN_CAMINO, ENTREGADO, CANCELADO
    }
}

