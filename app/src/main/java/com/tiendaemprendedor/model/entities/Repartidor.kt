package com.tiendaemprendedor.model.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

/**
 * Entidad que representa un repartidor
 * Hereda de Persona mediante relación en base de datos
 * Parte del MODELO en la arquitectura MVC
 */
@Entity(
    tableName = "repartidor",
    foreignKeys = [
        ForeignKey(
            entity = Persona::class,
            parentColumns = ["id"],
            childColumns = ["id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Repartidor(
    @PrimaryKey
    val id: Int,
    val placa: String? = null
)

