package com.tiendaemprendedor.controller

import android.app.Application
import androidx.lifecycle.AndroidViewModel

/**
 * Clase base para todos los Controladores
 * En MVC, los Controladores intermedian entre la Vista y el Modelo
 * Extiende AndroidViewModel para mantener funcionalidades útiles como viewModelScope
 */
abstract class Controller(application: Application) : AndroidViewModel(application)

