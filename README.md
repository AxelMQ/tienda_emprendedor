# Tienda Emprendedor - Aplicación Android con Arquitectura MVC

Sistema de gestión de tienda para emprendedores desarrollado en **Kotlin** para Android, implementando el patrón de arquitectura **MVC (Model-View-Controller)**.

## 📋 Descripción

Aplicación móvil Android que permite a los emprendedores gestionar de manera eficiente:
- **Productos**: Inventario, categorías, stock
- **Ventas**: Registro de ventas, recibos, cálculo automático
- **Pedidos**: Gestión de envíos y repartidores
- **Clientes**: Base de datos de clientes
- **Reportes**: Estadísticas y reportes de ventas

## 🏗️ Arquitectura MVC

### Modelo (Model)
- **Entities**: `Producto`, `Categoria`, `Cliente`, `Venta`, `Pedido`, etc.
- **DAOs**: Interfaces de acceso a datos con Room
- **Repositories**: Lógica de negocio y abstracción de datos
- **Database**: Base de datos SQLite con Room

### Vista (View)
- **Activities**: `MainActivity`, `ProductosActivity`, `VentasActivity`, etc.
- **Layouts**: Interfaces XML con Material Design
- **Adapters**: Para RecyclerViews (pendiente de implementar)

### Controlador (Controller)
- **Controllers**: Intermedian entre Vista y Modelo (renombrados de ViewModels para claridad MVC)
- **ControllerFactory**: Crea Controllers con dependencias

## 🛠️ Tecnologías

- **Lenguaje**: Kotlin
- **Base de Datos**: Room (SQLite)
- **Arquitectura**: MVC (Model-View-Controller)
- **UI**: Material Design Components
- **Corrutinas**: Para operaciones asíncronas
- **LiveData/Flow**: Para observación de datos

## 📁 Estructura del Proyecto

```
app/src/main/java/com/tiendaemprendedor/
├── model/
│   ├── entities/          # Entidades del modelo
│   ├── dao/               # Data Access Objects
│   ├── database/          # Configuración de Room
│   └── repository/        # Repositories con lógica de negocio
├── view/                  # Activities (Vista)
├── controller/            # Controllers (Controlador en MVC)
└── Application.kt         # Clase Application
```

## 🚀 Configuración

### Requisitos
- Android Studio Hedgehog o superior
- Android SDK 26 (Android 8.0 Oreo) mínimo
- Kotlin 1.9.22+

### Instalación
1. Clonar o descargar el proyecto
2. Abrir en Android Studio
3. Sincronizar Gradle
4. Ejecutar en emulador o dispositivo físico

## 📝 Estado del Proyecto

✅ **Completado:**
- Estructura base del proyecto
- Entidades del modelo
- DAOs y base de datos Room
- Repositories
- ViewModels básicos
- Activities principales
- Layouts básicos

⏳ **Pendiente:**
- Adapters para RecyclerViews
- Formularios de creación/edición
- Diálogos y navegación completa
- Generación de recibos
- Reportes y estadísticas
- Pruebas unitarias

## 📚 Documentación

Ver `doc/Documento_Parcial_FINAL.md` para documentación completa del proyecto, incluyendo:
- Requerimientos funcionales y no funcionales
- Casos de uso
- Diagramas de arquitectura
- Diseño de base de datos

## 👨‍💻 Desarrollo

Este proyecto fue desarrollado como parte de un curso de Arquitectura de Software, implementando el patrón MVC en una aplicación Android nativa con Kotlin.

## 📄 Licencia

Este proyecto es educativo y está destinado para fines académicos.

