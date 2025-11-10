package com.tiendaemprendedor.model.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad que representa una categoría de productos
 * Parte del MODELO en la arquitectura MVC
 */
@Entity(tableName = "categoria")
data class Categoria(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val descripcion: String? = null,
    val fechaCreacion: Long = System.currentTimeMillis()
)

