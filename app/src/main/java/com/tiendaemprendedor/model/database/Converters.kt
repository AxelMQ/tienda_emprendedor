package com.tiendaemprendedor.model.database

import androidx.room.TypeConverter
import com.tiendaemprendedor.model.entities.Pedido
import com.tiendaemprendedor.model.entities.Persona
import com.tiendaemprendedor.model.entities.Venta

/**
 * Convertidores de tipos para Room Database
 */
class Converters {
    
    @TypeConverter
    fun fromEstadoVenta(estado: Venta.EstadoVenta): String {
        return estado.name
    }
    
    @TypeConverter
    fun toEstadoVenta(estado: String): Venta.EstadoVenta {
        return Venta.EstadoVenta.valueOf(estado)
    }
    
    @TypeConverter
    fun fromMetodoPago(metodo: Venta.MetodoPago): String {
        return metodo.name
    }
    
    @TypeConverter
    fun toMetodoPago(metodo: String): Venta.MetodoPago {
        return Venta.MetodoPago.valueOf(metodo)
    }
    
    @TypeConverter
    fun fromEstadoPedido(estado: Pedido.EstadoPedido): String {
        return estado.name
    }
    
    @TypeConverter
    fun toEstadoPedido(estado: String): Pedido.EstadoPedido {
        return Pedido.EstadoPedido.valueOf(estado)
    }
    
    @TypeConverter
    fun fromTipoPersona(tipo: Persona.TipoPersona): String {
        return tipo.name
    }
    
    @TypeConverter
    fun toTipoPersona(tipo: String): Persona.TipoPersona {
        return Persona.TipoPersona.valueOf(tipo)
    }
}

