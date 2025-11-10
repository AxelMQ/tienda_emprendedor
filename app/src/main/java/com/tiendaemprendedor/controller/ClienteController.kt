package com.tiendaemprendedor.controller

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.tiendaemprendedor.model.dao.ClienteDao
import com.tiendaemprendedor.model.entities.Cliente
import com.tiendaemprendedor.model.entities.Persona
import com.tiendaemprendedor.model.repository.ClienteRepository
import kotlinx.coroutines.launch

/**
 * Controlador para Cliente
 * Parte del CONTROLADOR en la arquitectura MVC
 */
class ClienteController(
    application: android.app.Application,
    private val repository: ClienteRepository
) : Controller(application) {
    
    val clientes: LiveData<List<ClienteDao.ClienteConPersona>> = repository.getAllClientes().asLiveData()
    
    private val _mensaje = MutableLiveData<String>()
    val mensaje: LiveData<String> = _mensaje
    
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error
    
    suspend fun buscarClientes(busqueda: String) = repository.buscarClientes(busqueda)
    
    fun insertCliente(persona: Persona, cliente: Cliente) {
        viewModelScope.launch {
            try {
                repository.insertCliente(persona, cliente)
                _mensaje.value = "Cliente guardado exitosamente"
            } catch (e: Exception) {
                _error.value = "Error al guardar cliente: ${e.message}"
            }
        }
    }
    
    fun updateCliente(persona: Persona, cliente: Cliente) {
        viewModelScope.launch {
            try {
                repository.updateCliente(persona, cliente)
                _mensaje.value = "Cliente actualizado exitosamente"
            } catch (e: Exception) {
                _error.value = "Error al actualizar cliente: ${e.message}"
            }
        }
    }
    
    fun deleteCliente(persona: Persona, cliente: Cliente) {
        viewModelScope.launch {
            try {
                repository.deleteCliente(persona, cliente)
                _mensaje.value = "Cliente eliminado exitosamente"
            } catch (e: Exception) {
                _error.value = "Error al eliminar cliente: ${e.message}"
            }
        }
    }
}

