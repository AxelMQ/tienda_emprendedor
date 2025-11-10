package com.tiendaemprendedor.model.repository

import com.tiendaemprendedor.model.dao.ClienteDao
import com.tiendaemprendedor.model.entities.Cliente
import com.tiendaemprendedor.model.entities.Persona
import kotlinx.coroutines.flow.Flow

/**
 * Repository para Cliente
 * Parte del MODELO en la arquitectura MVC
 */
class ClienteRepository(private val clienteDao: ClienteDao) {
    
    fun getAllClientes(): Flow<List<ClienteDao.ClienteConPersona>> = clienteDao.getAllClientes()
    
    suspend fun getClienteById(id: Int): Persona? = clienteDao.getPersonaClienteById(id)
    
    suspend fun buscarClientes(busqueda: String): List<ClienteDao.ClienteConPersona> = 
        clienteDao.buscarClientes(busqueda, busqueda)
    
    suspend fun insertCliente(persona: Persona, cliente: Cliente): Long {
        val personaId = clienteDao.insertPersona(persona)
        clienteDao.insertCliente(cliente.copy(id = personaId.toInt()))
        return personaId
    }
    
    suspend fun updateCliente(persona: Persona, cliente: Cliente) {
        clienteDao.updatePersona(persona)
        clienteDao.updateCliente(cliente)
    }
    
    suspend fun deleteCliente(persona: Persona, cliente: Cliente) {
        clienteDao.deleteCliente(cliente)
        clienteDao.deletePersona(persona)
    }
}

