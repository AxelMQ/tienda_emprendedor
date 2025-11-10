package com.tiendaemprendedor.model.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Clase base para Persona (Cliente y Repartidor)
 * Implementa herencia mediante tabla base en SQLite
 * Parte del MODELO en la arquitectura MVC
 */
@Entity(tableName = "persona")
data class Persona(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val celular: String? = null,
    val tipo: TipoPersona
) {
    enum class TipoPersona {
        CLIENTE, REPARTIDOR
    }
}

