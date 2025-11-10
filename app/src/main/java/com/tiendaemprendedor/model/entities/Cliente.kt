package com.tiendaemprendedor.model.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

/**
 * Entidad que representa un cliente
 * Hereda de Persona mediante relación en base de datos
 * Parte del MODELO en la arquitectura MVC
 */
@Entity(
    tableName = "cliente",
    foreignKeys = [
        ForeignKey(
            entity = Persona::class,
            parentColumns = ["id"],
            childColumns = ["id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Cliente(
    @PrimaryKey
    val id: Int,
    val direccion: String? = null,
    val notas: String? = null
)

