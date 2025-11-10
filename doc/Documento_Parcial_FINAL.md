# PARCIAL - ARQUITECTURA DE SOFTWARE
## Sistema de Gestión de Tienda para Emprendedores
### Patrón de Arquitectura: MVC (Model-View-Controller)
### Aplicación Móvil Android (Kotlin)

---

**Estudiante:** [Nombre del Estudiante]  
**Fecha:** Septiembre 2025  
**Asignatura:** Arquitectura de Software  
**Docente:** [Nombre del Docente]

---

## ÍNDICE

1. [Requerimientos](#1-requerimientos)
   - 1.1 Requerimientos Funcionales
   - 1.2 Requerimientos No Funcionales
2. [Análisis](#2-análisis)
   - 2.1 Descripción del Problema
   - 2.2 Objetivos
   - 2.3 Justificación
   - 2.4 Casos de Uso
   - 2.5 Diagrama de Casos de Uso
3. [Diseño](#3-diseño)
   - 3.1 Diseño de la Arquitectura de Software (MVC)
   - 3.2 Diseño de la Base de Datos
   - 3.3 Diseño de la Interfaz
   - 3.4 Diseño de Detalle Procedimental
4. [Codificación](#4-codificación)
   - 4.1 Estructura del Proyecto
   - 4.2 Consideraciones de Implementación
5. [Conclusiones](#5-conclusiones)

---

## 1. REQUERIMIENTOS

### 1.1 Requerimientos Funcionales

#### RF-01: Gestión de Productos
- **RF-01.1:** El sistema debe permitir registrar nuevos productos con los siguientes datos: nombre, descripción, precio de venta, precio de compra, cantidad en stock, categoría e imagen.
- **RF-01.2:** El sistema debe permitir modificar la información de productos existentes.
- **RF-01.3:** El sistema debe permitir eliminar productos del inventario.
- **RF-01.4:** El sistema debe permitir consultar la lista de productos disponibles.
- **RF-01.5:** El sistema debe permitir buscar productos por nombre o categoría.
- **RF-01.6:** El sistema debe mostrar alertas cuando el stock de un producto sea bajo (menor a 5 unidades).

#### RF-02: Gestión de Ventas
- **RF-02.1:** El sistema debe permitir registrar una nueva venta con los siguientes datos: fecha, cliente, productos vendidos, cantidades, precios unitarios y total.
- **RF-02.2:** El sistema debe calcular automáticamente el total de la venta.
- **RF-02.3:** El sistema debe generar un recibo de venta en formato imprimible o exportable.
- **RF-02.4:** El sistema debe actualizar automáticamente el stock de productos al registrar una venta.
- **RF-02.5:** El sistema debe permitir consultar el historial de ventas.
- **RF-02.6:** El sistema debe permitir filtrar ventas por fecha, cliente o producto.
- **RF-02.7:** El sistema debe permitir seleccionar el método de pago (Efectivo, Transferencia, Tarjeta).

#### RF-03: Gestión de Clientes
- **RF-03.1:** El sistema debe permitir registrar información de clientes: nombre completo, teléfono (celular), dirección y notas adicionales.
- **RF-03.2:** El sistema debe permitir modificar y eliminar información de clientes.
- **RF-03.3:** El sistema debe permitir consultar la lista de clientes.
- **RF-03.4:** El sistema debe permitir buscar clientes por nombre o teléfono.

#### RF-04: Gestión de Pedidos y Envíos
- **RF-04.1:** El sistema debe permitir crear un pedido asociado a una venta.
- **RF-04.2:** El sistema debe permitir asignar un repartidor a un pedido.
- **RF-04.3:** El sistema debe permitir actualizar el estado del pedido (Pendiente, En camino, Entregado, Cancelado).
- **RF-04.4:** El sistema debe permitir registrar información del repartidor: nombre, teléfono (celular) y placa del vehículo.
- **RF-04.5:** El sistema debe generar una nota de envío con la información del pedido para el repartidor.
- **RF-04.6:** El sistema debe permitir consultar el estado de todos los pedidos.
- **RF-04.7:** El sistema debe permitir registrar la dirección de entrega del pedido.

#### RF-05: Gestión de Categorías
- **RF-05.1:** El sistema debe permitir crear categorías de productos.
- **RF-05.2:** El sistema debe permitir modificar y eliminar categorías.
- **RF-05.3:** El sistema debe permitir consultar todas las categorías disponibles.

#### RF-06: Reportes y Consultas
- **RF-06.1:** El sistema debe generar un reporte de ventas por período (diario, semanal, mensual).
- **RF-06.2:** El sistema debe mostrar estadísticas de productos más vendidos.
- **RF-06.3:** El sistema debe mostrar el total de ingresos en un período determinado.
- **RF-06.4:** El sistema debe calcular ganancias (diferencia entre precio de venta y precio de compra).

### 1.2 Requerimientos No Funcionales

#### RNF-01: Usabilidad
- La aplicación debe ser fácil de usar sin necesidad de capacitación avanzada.
- La interfaz debe ser clara, intuitiva y adaptable a dispositivos móviles Android.
- El tiempo de aprendizaje para un usuario nuevo no debe exceder 30 minutos.
- La aplicación debe seguir las guías de Material Design de Android.

#### RNF-02: Rendimiento
- Las operaciones de registro, búsqueda y visualización deben ejecutarse en menos de 2 segundos.
- La aplicación debe poder manejar al menos 500 productos en inventario sin perder fluidez.
- La aplicación debe soportar al menos 1000 registros de ventas sin degradación del rendimiento.
- La aplicación debe optimizar el uso de memoria para dispositivos con recursos limitados.

#### RNF-03: Seguridad
- Los datos deben almacenarse de forma local y segura en el dispositivo usando SQLite con encriptación.
- Acceso protegido con autenticación básica (usuario/contraseña o PIN).
- Los datos sensibles deben estar encriptados localmente.
- La aplicación no debe requerir permisos de internet para funcionar.

#### RNF-04: Portabilidad
- La aplicación debe ser compatible con dispositivos Android (mínimo versión 8.0 Oreo - API 26).
- La aplicación debe funcionar en diferentes tamaños de pantalla (smartphones y tablets).
- La aplicación debe soportar orientación vertical y horizontal.

#### RNF-05: Mantenibilidad
- El uso de la arquitectura MVC debe permitir modificaciones futuras sin afectar el sistema completo.
- El código debe estar documentado y seguir buenas prácticas de desarrollo en Kotlin.
- El código debe seguir convenciones de nomenclatura consistentes.
- La estructura del proyecto debe ser modular y organizada.

#### RNF-06: Disponibilidad
- La aplicación debe funcionar de manera local, sin requerir conexión a internet para las funciones principales.
- La aplicación debe funcionar en modo offline completo.
- La aplicación debe manejar errores de manera elegante sin cerrarse inesperadamente.

#### RNF-07: Escalabilidad
- La arquitectura debe permitir agregar nuevas funcionalidades sin reestructurar el sistema completo.
- El diseño debe facilitar la integración futura con servicios externos si es necesario.
- La base de datos debe estar diseñada para soportar crecimiento de datos.

---

## 2. ANÁLISIS

### 2.1 Descripción del Problema

En Bolivia, en los últimos años, ha surgido un crecimiento significativo de los llamados emprendedores, personas que comercializan productos y servicios de manera independiente. La mayoría de ellos utilizan las redes sociales como principal canal de ventas, dejando de lado en gran medida el uso o alquiler de tiendas físicas, debido a los costos elevados que esto implica.

Sin embargo, este modelo de negocio en línea presenta un desafío recurrente: la gestión de los productos, ventas y envíos. Muchos emprendedores carecen de herramientas accesibles que les permitan llevar un control adecuado de su inventario, generar notas de venta para sus clientes y organizar la información necesaria para los repartidores o servicios de delivery.

Frente a esta realidad, surge la necesidad de desarrollar una aplicación móvil sencilla pero funcional, que ofrezca a los emprendedores un sistema práctico y de bajo costo para administrar sus productos, registrar ventas, generar recibos y organizar los envíos de manera eficiente. La aplicación está pensada para funcionar de manera local en el dispositivo móvil, evitando depender de servicios externos costosos, lo que la convierte en una solución asequible y útil para este sector creciente de la economía digital.

### 2.2 Objetivos

#### Objetivo General
Desarrollar una aplicación móvil Android que permita a los emprendedores gestionar de manera eficiente sus productos, ventas y envíos, utilizando una arquitectura de software basada en el patrón MVC implementada en Kotlin.

#### Objetivos Específicos
1. Diseñar e implementar una arquitectura de software basada en **MVC**, que garantice la separación entre lógica de negocio, interfaz de usuario y controladores en una aplicación Android.
2. Desarrollar un módulo de administración de productos, que permita registrar, modificar y eliminar artículos de forma intuitiva, incluyendo categorización.
3. Implementar un sistema de registro de ventas, que genere automáticamente recibos para clientes y actualice el inventario.
4. Incluir un módulo de gestión de envíos, que facilite el control de pedidos y la organización del delivery.
5. Diseñar una interfaz móvil amigable y accesible, adaptada a las necesidades de los emprendedores locales, siguiendo Material Design.
6. Garantizar que la aplicación funcione de forma local en el dispositivo móvil, reduciendo la dependencia de servicios externos y evitando costos elevados.

### 2.3 Justificación

La elección del patrón MVC se fundamenta en las siguientes ventajas:

1. **Separación de responsabilidades:** El emprendedor interactúa solo con la interfaz (Vista), mientras que la lógica de negocio (Modelo) y el flujo de interacción (Controlador) se mantienen aislados.

2. **Mantenibilidad:** Permite modificar una capa sin afectar directamente a las otras (ejemplo: cambiar la interfaz gráfica sin alterar la lógica de ventas).

3. **Reutilización de código:** La lógica de negocio puede ser reutilizada en diferentes vistas o versiones de la aplicación.

4. **Escalabilidad:** Facilita agregar nuevas funciones, como un sistema de reportes o integración con servicios externos, sin necesidad de reestructurar el sistema completo.

5. **Testabilidad:** La separación de capas facilita la realización de pruebas unitarias y de integración.

6. **Compatibilidad con Android:** El patrón MVC es ampliamente utilizado en desarrollo Android y se integra bien con el framework de Android y Kotlin.

### 2.4 Casos de Uso

#### Actores del Sistema
- **Emprendedor:** Usuario principal que gestiona productos, ventas y pedidos.
- **Cliente:** Persona que compra los productos (actor secundario).
- **Repartidor:** Persona encargada de llevar los pedidos (actor secundario).

#### Casos de Uso Principales

**CU-01: Registrar Producto**
- **Actor:** Emprendedor
- **Precondición:** El emprendedor debe estar autenticado en el sistema.
- **Flujo Principal:**
  1. El emprendedor selecciona la opción "Agregar Producto".
  2. El sistema muestra el formulario de registro de producto.
  3. El emprendedor ingresa los datos del producto (nombre, descripción, precio de venta, precio de compra, stock, categoría).
  4. El emprendedor confirma el registro.
  5. El sistema valida los datos.
  6. El sistema guarda el producto en la base de datos.
  7. El sistema muestra mensaje de confirmación.
- **Flujo Alternativo:**
  - 5a. Si los datos son inválidos, el sistema muestra mensaje de error y vuelve al paso 3.
- **Postcondición:** El producto queda registrado en el inventario.

**CU-02: Registrar Venta**
- **Actor:** Emprendedor
- **Precondición:** Debe existir al menos un producto en el inventario.
- **Flujo Principal:**
  1. El emprendedor selecciona "Nueva Venta".
  2. El sistema muestra la lista de productos disponibles.
  3. El emprendedor selecciona los productos y cantidades.
  4. El sistema calcula el total automáticamente.
  5. El emprendedor ingresa los datos del cliente (o selecciona uno existente).
  6. El emprendedor selecciona el método de pago.
  7. El emprendedor confirma la venta.
  8. El sistema registra la venta y actualiza el stock.
  9. El sistema genera el recibo.
  10. El sistema muestra el recibo generado.
- **Postcondición:** La venta queda registrada y el stock actualizado.

**CU-03: Generar Recibo de Venta**
- **Actor:** Emprendedor
- **Precondición:** Debe existir una venta registrada.
- **Flujo Principal:**
  1. El emprendedor selecciona una venta del historial.
  2. El sistema muestra los detalles de la venta.
  3. El emprendedor selecciona "Generar Recibo".
  4. El sistema genera el recibo en formato imprimible/exportable.
  5. El sistema muestra el recibo generado.
- **Postcondición:** El recibo está disponible para imprimir o compartir.

**CU-04: Crear Pedido de Envío**
- **Actor:** Emprendedor
- **Precondición:** Debe existir una venta registrada.
- **Flujo Principal:**
  1. El emprendedor selecciona una venta del historial.
  2. El sistema muestra los detalles de la venta.
  3. El emprendedor selecciona "Crear Pedido de Envío".
  4. El sistema muestra el formulario de pedido.
  5. El emprendedor ingresa la dirección de entrega.
  6. El emprendedor asigna un repartidor (o registra uno nuevo).
  7. El emprendedor confirma el pedido.
  8. El sistema crea el pedido con estado "Pendiente".
  9. El sistema genera la nota de envío.
- **Postcondición:** El pedido queda creado y la nota de envío está disponible.

**CU-05: Actualizar Estado de Pedido**
- **Actor:** Emprendedor
- **Precondición:** Debe existir un pedido creado.
- **Flujo Principal:**
  1. El emprendedor selecciona un pedido de la lista.
  2. El sistema muestra los detalles del pedido.
  3. El emprendedor selecciona el nuevo estado (En camino, Entregado, Cancelado).
  4. El sistema actualiza el estado del pedido.
  5. El sistema muestra mensaje de confirmación.
- **Postcondición:** El estado del pedido queda actualizado.

**CU-06: Consultar Reporte de Ventas**
- **Actor:** Emprendedor
- **Precondición:** Debe existir al menos una venta registrada.
- **Flujo Principal:**
  1. El emprendedor selecciona "Reportes".
  2. El sistema muestra las opciones de reporte.
  3. El emprendedor selecciona el período (diario, semanal, mensual).
  4. El sistema genera el reporte con las ventas del período.
  5. El sistema muestra el reporte con totales y estadísticas.
- **Postcondición:** El reporte está disponible para visualización.

### 2.5 Diagrama de Casos de Uso

```
┌─────────────────────────────────────────────────────────────┐
│                    SISTEMA DE GESTIÓN                       │
│                    TIENDA EMPRENDEDOR                        │
└─────────────────────────────────────────────────────────────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        │                     │                     │
        ▼                     ▼                     ▼
   ┌─────────┐          ┌─────────┐          ┌──────────┐
   │Emprendedor│        │ Cliente │        │Repartidor│
   └─────────┘          └─────────┘          └──────────┘
        │
        ├─── Registrar Producto
        ├─── Modificar Producto
        ├─── Eliminar Producto
        ├─── Consultar Productos
        ├─── Gestionar Categorías
        ├─── Registrar Venta
        ├─── Generar Recibo
        ├─── Registrar Cliente
        ├─── Crear Pedido de Envío
        ├─── Actualizar Estado Pedido
        ├─── Gestionar Repartidores
        └─── Consultar Reportes
```

---

## 3. DISEÑO

### 3.1 Diseño de la Arquitectura de Software (MVC)

#### 3.1.1 Descripción General del Patrón MVC

El patrón Model-View-Controller (MVC) separa la aplicación en tres componentes principales:

- **Modelo (M):** Representa la capa encargada de la gestión de datos y la lógica de negocio. Contiene las entidades principales del sistema (Producto, Cliente, Venta, DetalleVenta, Pedido, Repartidor, Categoria) y define las reglas de validación, persistencia y actualización de la información. En Android, el modelo interactúa con SQLite a través de clases DAO (Data Access Object).

- **Vista (V):** Corresponde a la interfaz de usuario, en este caso, las Activities y Fragments de la aplicación móvil Android. La vista muestra la información proveniente del modelo y ofrece mecanismos de interacción para que el usuario pueda registrar productos, consultar ventas, generar recibos o gestionar pedidos. Utiliza XML para layouts y Material Design para la interfaz.

- **Controlador (C):** Actúa como intermediario entre el modelo y la vista. En Android, los controladores pueden ser Activities, ViewModels o clases dedicadas. Reciben las acciones realizadas por el usuario en la interfaz (ejemplo: registrar una venta), procesan la solicitud, invocan la lógica de negocio correspondiente en el modelo y devuelven una respuesta actualizada a la vista.

#### 3.1.2 Diagrama de Arquitectura MVC para Android

```
┌─────────────────────────────────────────────────────────────┐
│                         VISTA (V)                           │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐     │
│  │Activity      │  │Activity      │  │Activity      │     │
│  │Productos     │  │Ventas        │  │Pedidos       │     │
│  │(Layout XML)   │  │(Layout XML)   │  │(Layout XML)   │     │
│  └──────────────┘  └──────────────┘  └──────────────┘     │
└─────────────────────────────────────────────────────────────┘
                          │                    ▲
                          │ eventos            │ actualización
                          │ del usuario        │ de la vista
                          ▼                    │
┌─────────────────────────────────────────────────────────────┐
│                     CONTROLADOR (C)                         │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐     │
│  │ViewModel     │  │ViewModel     │  │ViewModel     │     │
│  │Producto      │  │Venta         │  │Pedido        │     │
│  │Controller    │  │Controller    │  │Controller    │     │
│  └──────────────┘  └──────────────┘  └──────────────┘     │
└─────────────────────────────────────────────────────────────┘
                          │                    ▲
                          │ solicitudes       │ datos
                          │ de operaciones    │ y resultados
                          ▼                    │
┌─────────────────────────────────────────────────────────────┐
│                        MODELO (M)                            │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐   │
│  │ Producto │  │ Cliente  │  │  Venta   │  │  Pedido  │   │
│  │ Entity   │  │ Entity   │  │ Entity   │  │ Entity   │   │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘   │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐                │
│  │Detalle   │  │Repartidor│  │Categoria │                │
│  │Venta     │  │ Entity   │  │ Entity   │                │
│  └──────────┘  └──────────┘  └──────────┘                │
│                                                              │
│  ┌──────────────────────────────────────────────────────┐  │
│  │         CAPA DE PERSISTENCIA                         │  │
│  │  ┌────────────┐  ┌────────────┐  ┌────────────┐      │  │
│  │  │   DAO      │  │   DAO      │  │   DAO     │      │  │
│  │  │ Producto   │  │  Venta     │  │  Pedido   │      │  │
│  │  └────────────┘  └────────────┘  └────────────┘      │  │
│  │                                                         │  │
│  │         SQLite Database (Room)                         │  │
│  └──────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
```

#### 3.1.3 Flujo de Interacción MVC en Android

**Ejemplo: Registrar una Venta**

1. **Vista (Activity):** El usuario ingresa los datos de la venta en la pantalla y presiona el botón "Guardar".
2. **Controlador (ViewModel):** El ViewModel recibe el evento, valida los datos y prepara la información.
3. **Modelo (Repository/DAO):** El ViewModel invoca al repositorio para crear el registro.
4. **Modelo (Entity):** El modelo valida la lógica de negocio (verificar stock, calcular totales).
5. **Persistencia (Room/SQLite):** El modelo guarda los datos en la base de datos SQLite.
6. **Modelo:** El modelo actualiza el stock de productos relacionados.
7. **Controlador:** El ViewModel recibe la confirmación del modelo a través de LiveData o Flow.
8. **Vista:** El Activity observa los cambios y actualiza la UI mostrando el mensaje de éxito y el recibo generado.

#### 3.1.4 Clases Principales de la Arquitectura

**Capa Modelo (Entities y DAOs):**
- `Producto`: Entidad que representa un producto del inventario.
- `Categoria`: Entidad que representa una categoría de productos.
- `Cliente`: Entidad que representa un cliente (hereda de Persona).
- `Repartidor`: Entidad que representa un repartidor (hereda de Persona).
- `Persona`: Clase abstracta base para Cliente y Repartidor.
- `Venta`: Entidad que representa una transacción de venta.
- `DetalleVenta`: Entidad que representa un producto dentro de una venta.
- `Pedido`: Entidad que representa un pedido de envío.
- `ProductoDao`, `VentaDao`, `PedidoDao`, etc.: Interfaces para acceso a datos usando Room.

**Capa Vista (Activities y Fragments):**
- `ProductosActivity`: Pantalla para gestionar productos.
- `VentasActivity`: Pantalla para gestionar ventas.
- `PedidosActivity`: Pantalla para gestionar pedidos.
- `ClientesActivity`: Pantalla para gestionar clientes.
- `CategoriasActivity`: Pantalla para gestionar categorías.
- `ReportesActivity`: Pantalla para visualizar reportes.
- `ReciboDialog`: Diálogo para mostrar/exportar recibos.

**Capa Controlador (ViewModels y Controllers):**
- `ProductoViewModel`: ViewModel para operaciones de productos.
- `VentaViewModel`: ViewModel para operaciones de ventas.
- `PedidoViewModel`: ViewModel para operaciones de pedidos.
- `ClienteViewModel`: ViewModel para operaciones de clientes.

### 3.2 Diseño de la Base de Datos

#### 3.2.1 Modelo Entidad-Relación (Diagrama Corregido)

```
┌─────────────┐
│  CATEGORIA  │
├─────────────┤
│ id (PK)     │
│ nombre      │
│ descripcion │
└──────┬──────┘
       │
       │ pertenece (1)
       │
       │ (1..*)
┌──────▼──────┐
│  PRODUCTO   │
├─────────────┤
│ id (PK)     │
│ nombre      │
│ descripcion │
│ stock       │
│ precio_venta│
│ precio_compra│
│ categoria_id(FK)│
└──────┬──────┘
       │
       │ es_de (1)
       │
       │ (1..*)
┌──────▼──────────────┐
│  DETALLE_VENTA      │
├─────────────────────┤
│ id (PK)             │
│ venta_id (FK)       │
│ producto_id (FK)    │
│ cantidad            │
│ subtotal            │
└──────┬──────────────┘
       │
       │ contiene (1)
       │
       │ (1..*)
┌──────▼──────┐
│   VENTA     │
├─────────────┤
│ id (PK)     │
│ fecha       │
│ estado      │
│ metodoPago  │
│ costoDelivery│
│ montoTotal  │
│ cliente_id (FK)│
└──────┬──────┘
       │
       │ tiene (1)        Pertenece (0..1)
       │                   │
       │                   │
       ▼                   ▼
┌─────────────┐      ┌─────────────┐
│   CLIENTE   │      │   PEDIDO    │
├─────────────┤      ├─────────────┤
│ id (PK)     │      │ id (PK)     │
│ nombre      │      │ venta_id (FK)│
│ celular     │      │ estado      │
│ direccion   │      │ direccion_  │
│             │      │   entrega    │
│ (heredado   │      │ repartidor_ │
│  de Persona)│      │   id (FK)   │
└─────────────┘      └──────┬──────┘
                            │
                            │ asignado_a (0..1)
                            │
                            │
                            ▼
                    ┌─────────────┐
                    │ REPARTIDOR  │
                    ├─────────────┤
                    │ id (PK)     │
                    │ nombre      │
                    │ celular     │
                    │ placa       │
                    │             │
                    │ (heredado   │
                    │  de Persona)│
                    └─────────────┘
```

#### 3.2.2 Esquema de Base de Datos (SQLite con Room)

```sql
-- Tabla: CATEGORIA
CREATE TABLE categoria (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    descripcion TEXT,
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Tabla: PRODUCTO
CREATE TABLE producto (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    descripcion TEXT,
    precio_venta REAL NOT NULL,
    precio_compra REAL NOT NULL,
    stock INTEGER NOT NULL DEFAULT 0,
    categoria_id INTEGER,
    imagen TEXT,
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (categoria_id) REFERENCES categoria(id) ON DELETE SET NULL
);

-- Tabla: PERSONA (tabla base para herencia)
CREATE TABLE persona (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    celular TEXT,
    tipo TEXT NOT NULL CHECK(tipo IN ('Cliente', 'Repartidor'))
);

-- Tabla: CLIENTE
CREATE TABLE cliente (
    id INTEGER PRIMARY KEY,
    direccion TEXT,
    FOREIGN KEY (id) REFERENCES persona(id) ON DELETE CASCADE
);

-- Tabla: REPARTIDOR
CREATE TABLE repartidor (
    id INTEGER PRIMARY KEY,
    placa TEXT,
    FOREIGN KEY (id) REFERENCES persona(id) ON DELETE CASCADE
);

-- Tabla: VENTA
CREATE TABLE venta (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    cliente_id INTEGER,
    fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    estado TEXT NOT NULL DEFAULT 'Completada',
    metodoPago TEXT NOT NULL,
    costoDelivery REAL DEFAULT 0,
    montoTotal REAL NOT NULL,
    FOREIGN KEY (cliente_id) REFERENCES cliente(id) ON DELETE SET NULL
);

-- Tabla: DETALLE_VENTA
CREATE TABLE detalle_venta (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    venta_id INTEGER NOT NULL,
    producto_id INTEGER NOT NULL,
    cantidad INTEGER NOT NULL,
    precio_unitario REAL NOT NULL,
    subtotal REAL NOT NULL,
    FOREIGN KEY (venta_id) REFERENCES venta(id) ON DELETE CASCADE,
    FOREIGN KEY (producto_id) REFERENCES producto(id) ON DELETE CASCADE
);

-- Tabla: PEDIDO
CREATE TABLE pedido (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    venta_id INTEGER NOT NULL,
    repartidor_id INTEGER,
    direccion_entrega TEXT NOT NULL,
    estado TEXT NOT NULL DEFAULT 'Pendiente',
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP,
    fecha_entrega DATETIME,
    FOREIGN KEY (venta_id) REFERENCES venta(id) ON DELETE CASCADE,
    FOREIGN KEY (repartidor_id) REFERENCES repartidor(id) ON DELETE SET NULL
);

-- Índices para mejorar el rendimiento
CREATE INDEX idx_venta_fecha ON venta(fecha);
CREATE INDEX idx_venta_cliente ON venta(cliente_id);
CREATE INDEX idx_detalle_venta_producto ON detalle_venta(producto_id);
CREATE INDEX idx_pedido_estado ON pedido(estado);
CREATE INDEX idx_producto_categoria ON producto(categoria_id);
```

#### 3.2.3 Relaciones entre Tablas

- **PRODUCTO - CATEGORIA:** Relación muchos a uno (Muchos productos pueden pertenecer a una categoría).
- **VENTA - CLIENTE:** Relación muchos a uno (Muchas ventas pueden pertenecer a un cliente).
- **VENTA - DETALLE_VENTA:** Relación uno a muchos (Una venta tiene múltiples detalles).
- **DETALLE_VENTA - PRODUCTO:** Relación muchos a uno (Muchos detalles pueden referirse a un producto).
- **VENTA - PEDIDO:** Relación uno a uno (Una venta puede tener un pedido de envío).
- **PEDIDO - REPARTIDOR:** Relación muchos a uno (Muchos pedidos pueden ser asignados a un repartidor).
- **PERSONA - CLIENTE/REPARTIDOR:** Relación de herencia implementada mediante tabla base.

### 3.3 Diseño de la Interfaz

#### 3.3.1 Estructura de Navegación

La aplicación seguirá una estructura de navegación basada en **Bottom Navigation** (navegación inferior) con las siguientes secciones principales:

1. **Inicio/Dashboard:** Vista general con estadísticas rápidas y acceso rápido a funciones comunes.
2. **Productos:** Gestión de inventario y categorías.
3. **Ventas:** Registro y consulta de ventas.
4. **Pedidos:** Gestión de envíos y repartidores.
5. **Clientes:** Gestión de clientes.
6. **Reportes:** Visualización de estadísticas y reportes.

#### 3.3.2 Pantallas Principales (Mockups Conceptuales)

**Pantalla 1: Dashboard/Inicio**
```
┌─────────────────────────────────────┐
│  🏪 TIENDA EMPRENDEDOR              │
│  [Menú]                    [Config] │
├─────────────────────────────────────┤
│                                     │
│  📊 RESUMEN DEL DÍA                 │
│  ┌─────────┐  ┌─────────┐          │
│  │ Ventas  │  │ Pedidos │          │
│  │   15    │  │    8    │          │
│  └─────────┘  └─────────┘          │
│                                     │
│  💰 INGRESOS HOY: Bs. 1,250.00     │
│                                     │
│  ⚠️  PRODUCTOS CON STOCK BAJO: 3   │
│                                     │
│  [➕ Nueva Venta]                   │
│  [📦 Ver Productos]                 │
│                                     │
└─────────────────────────────────────┘
     [🏠] [📦] [💰] [📋] [👥] [📊]
```

**Pantalla 2: Gestión de Productos**
```
┌─────────────────────────────────────┐
│  ← Productos        [➕] Agregar   │
├─────────────────────────────────────┤
│  🔍 [Buscar producto...]            │
│  [Todas] [Categoría A] [Categoría B]│
├─────────────────────────────────────┤
│  ┌───────────────────────────────┐  │
│  │ 📦 Producto 1                 │  │
│  │    Precio: Bs. 50.00          │  │
│  │    Stock: 25 unidades         │  │
│  │    Categoría: Electrónica    │  │
│  │    [✏️] [🗑️]                   │  │
│  └───────────────────────────────┘  │
│  ┌───────────────────────────────┐  │
│  │ 📦 Producto 2                 │  │
│  │    Precio: Bs. 30.00          │  │
│  │    Stock: 3 unidades ⚠️       │  │
│  │    Categoría: Ropa            │  │
│  │    [✏️] [🗑️]                   │  │
│  └───────────────────────────────┘  │
└─────────────────────────────────────┘
```

**Pantalla 3: Registrar Venta**
```
┌─────────────────────────────────────┐
│  ← Nueva Venta                      │
├─────────────────────────────────────┤
│  CLIENTE:                            │
│  [Seleccionar cliente ▼]            │
│  o [➕ Nuevo cliente]                │
├─────────────────────────────────────┤
│  PRODUCTOS:                          │
│  ┌───────────────────────────────┐  │
│  │ Producto A    x2  Bs. 100.00 │  │
│  │ [🗑️]                          │  │
│  └───────────────────────────────┘  │
│  [➕ Agregar producto]                │
├─────────────────────────────────────┤
│  MÉTODO DE PAGO:                    │
│  ○ Efectivo  ○ Transferencia        │
│  ○ Tarjeta                          │
├─────────────────────────────────────┤
│  SUBTOTAL: Bs. 100.00              │
│  DELIVERY: Bs. 10.00                │
│  ────────────────────────────────   │
│  TOTAL: Bs. 110.00                  │
│  [💾 Generar Venta]                 │
└─────────────────────────────────────┘
```

**Pantalla 4: Gestión de Pedidos**
```
┌─────────────────────────────────────┐
│  ← Pedidos                          │
├─────────────────────────────────────┤
│  [Pendientes] [En camino] [Todos]   │
├─────────────────────────────────────┤
│  ┌───────────────────────────────┐  │
│  │ 📦 Pedido #001               │  │
│  │    Cliente: Juan Pérez        │  │
│  │    Repartidor: Carlos López   │  │
│  │    Estado: Pendiente          │  │
│  │    Dirección: Av. Principal   │  │
│  │    [👁️ Ver] [✏️ Actualizar]    │  │
│  └───────────────────────────────┘  │
└─────────────────────────────────────┘
```

#### 3.3.3 Principios de Diseño UI/UX

- **Material Design:** Seguir las guías de Material Design de Google para Android.
- **Simplicidad:** Interfaz limpia y sin elementos innecesarios.
- **Consistencia:** Uso de colores, tipografías y componentes consistentes en toda la aplicación.
- **Accesibilidad:** Tamaños de fuente legibles, contraste adecuado, soporte para lectores de pantalla.
- **Feedback Visual:** Mensajes claros de confirmación y error usando Snackbars y Toasts.
- **Navegación Intuitiva:** Iconos reconocibles y flujos lógicos.
- **Responsive:** Adaptación a diferentes tamaños de pantalla (smartphones y tablets).

### 3.4 Diseño de Detalle Procedimental

#### 3.4.1 Diagrama de Secuencia: Registrar Venta

```
Emprendedor    Activity        ViewModel      Repository      Entity/DAO      SQLite
    │            │                 │               │               │              │
    │──Tap──>│                 │               │               │              │
    │"Nueva  │                 │               │               │              │
    │ Venta" │                 │               │               │              │
    │            │                 │               │               │              │
    │            │<──Show───────│                 │               │              │
    │            │  form         │               │               │              │
    │            │                 │               │               │              │
    │──Input──>│                 │               │               │              │
    │  data     │                 │               │               │              │
    │            │                 │               │              │              │
    │──Tap──>│                 │               │               │              │
    │"Guardar"│                 │               │               │              │
    │            │──Validate────>│               │               │              │
    │            │  data          │               │               │              │
    │            │                 │               │               │              │
    │            │                 │──Check──────>│               │              │
    │            │                 │  stock        │               │              │
    │            │                 │               │──Query──────>│              │
    │            │                 │               │  stock        │              │
    │            │                 │               │               │──SELECT────>│
    │            │                 │               │               │              │
    │            │                 │               │<──Stock OK────│<──Result────│
    │            │                 │               │               │              │
    │            │                 │──Create─────>│               │              │
    │            │                 │  venta        │               │              │
    │            │                 │               │──Insert──────>│              │
    │            │                 │               │  venta        │              │
    │            │                 │               │               │──INSERT────>│
    │            │                 │               │               │              │
    │            │                 │               │<──ID venta────│<──ID────────│
    │            │                 │               │               │              │
    │            │                 │──Create─────>│               │              │
    │            │                 │  items        │               │              │
    │            │                 │               │──Insert──────>│              │
    │            │                 │               │  items        │              │
    │            │                 │               │               │──INSERT────>│
    │            │                 │               │               │              │
    │            │                 │──Update──────>│               │              │
    │            │                 │  stock        │               │              │
    │            │                 │               │──Update──────>│              │
    │            │                 │               │  stock        │              │
    │            │                 │               │               │──UPDATE────>│
    │            │                 │               │               │              │
    │            │                 │<──Success─────│               │<──OK────────│
    │            │                 │               │               │              │
    │            │<──Update───────│               │               │              │
    │            │  UI (LiveData)  │               │               │              │
    │<──Show─────│                 │               │               │              │
    │  recibo    │                 │               │               │              │
```

#### 3.4.2 Diagrama de Secuencia: Actualizar Stock al Registrar Venta

```
ViewModel      Repository      ProductoDAO    SQLite
    │               │               │              │
    │──Registrar───>│               │              │
    │  venta        │               │              │
    │               │               │              │
    │               │──Para cada───>│              │
    │               │  item         │              │
    │               │               │              │
    │               │               │──SELECT────>│
    │               │               │  stock       │
    │               │               │              │
    │               │               │<──Stock──────│
    │               │               │  actual      │
    │               │               │              │
    │               │               │──Calcular───>│
    │               │               │  nuevo stock│
    │               │               │              │
    │               │               │──UPDATE────>│
    │               │               │  stock       │
    │               │               │              │
    │               │               │<──Confirm───│
    │               │               │              │
    │<──Stock───────│               │              │
    │  actualizado  │               │              │
```

#### 3.4.3 Diagrama de Actividad: Proceso de Venta Completo

```
[Inicio]
   │
   ▼
[Seleccionar "Nueva Venta"]
   │
   ▼
[Seleccionar/Buscar Cliente]
   │
   ▼
[Agregar Productos al Carrito]
   │
   ▼
[¿Hay más productos?]───Sí───┐
   │                         │
   No                        │
   │                         │
   ▼                         │
[Seleccionar Método de Pago]  │
   │                         │
   ▼                         │
[Calcular Total]             │
   │                         │
   ▼                         │
[¿Confirmar venta?]          │
   │                         │
   No───[Cancelar]───[Fin]   │
   │                         │
   Sí                        │
   │                         │
   ▼                         │
[Validar Stock]              │
   │                         │
   ▼                         │
[¿Stock suficiente?]         │
   │                         │
   No───[Mostrar error]───┐  │
   │                      │  │
   Sí                     │  │
   │                      │  │
   ▼                      │  │
[Registrar Venta en BD]    │  │
   │                      │  │
   ▼                      │  │
[Actualizar Stock]         │  │
   │                      │  │
   ▼                      │  │
[Generar Recibo]           │  │
   │                      │  │
   ▼                      │  │
[Mostrar Recibo]           │  │
   │                      │  │
   ▼                      │  │
[¿Crear pedido envío?]     │  │
   │                      │  │
   No───[Fin]             │  │
   │                      │  │
   Sí                     │  │
   │                      │  │
   ▼                     │  │
[Crear Pedido]             │  │
   │                      │  │
   ▼                      │  │
[Asignar Repartidor]       │  │
   │                      │  │
   ▼                      │  │
[Generar Nota Envío]       │  │
   │                      │  │
   ▼                      │  │
[Fin]                      │  │
                           │  │
                           └──┘
```

---

## 4. CODIFICACIÓN

### 4.1 Estructura del Proyecto (Android - Kotlin)

```
TiendaEmprendedor/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/tiendaemprendedor/
│   │   │   │   ├── model/
│   │   │   │   │   ├── entities/
│   │   │   │   │   │   ├── Producto.kt
│   │   │   │   │   │   ├── Categoria.kt
│   │   │   │   │   │   ├── Cliente.kt
│   │   │   │   │   │   ├── Repartidor.kt
│   │   │   │   │   │   ├── Persona.kt
│   │   │   │   │   │   ├── Venta.kt
│   │   │   │   │   │   ├── DetalleVenta.kt
│   │   │   │   │   │   └── Pedido.kt
│   │   │   │   │   ├── dao/
│   │   │   │   │   │   ├── ProductoDao.kt
│   │   │   │   │   │   ├── VentaDao.kt
│   │   │   │   │   │   ├── PedidoDao.kt
│   │   │   │   │   │   └── ClienteDao.kt
│   │   │   │   │   ├── database/
│   │   │   │   │   │   ├── TiendaDatabase.kt
│   │   │   │   │   │   └── Converters.kt
│   │   │   │   │   └── repository/
│   │   │   │   │       ├── ProductoRepository.kt
│   │   │   │   │       ├── VentaRepository.kt
│   │   │   │   │       └── PedidoRepository.kt
│   │   │   │   ├── view/
│   │   │   │   │   ├── MainActivity.kt
│   │   │   │   │   ├── ProductosActivity.kt
│   │   │   │   │   ├── VentasActivity.kt
│   │   │   │   │   ├── PedidosActivity.kt
│   │   │   │   │   ├── ClientesActivity.kt
│   │   │   │   │   └── ReportesActivity.kt
│   │   │   │   ├── viewmodel/
│   │   │   │   │   ├── ProductoViewModel.kt
│   │   │   │   │   ├── VentaViewModel.kt
│   │   │   │   │   ├── PedidoViewModel.kt
│   │   │   │   │   └── ClienteViewModel.kt
│   │   │   │   └── adapter/
│   │   │   │       ├── ProductoAdapter.kt
│   │   │   │       ├── VentaAdapter.kt
│   │   │   │       └── PedidoAdapter.kt
│   │   │   └── res/
│   │   │       ├── layout/
│   │   │       ├── values/
│   │   │       └── drawable/
│   │   └── test/
│   └── build.gradle
├── build.gradle
└── README.md
```

### 4.2 Consideraciones de Implementación

#### 4.2.1 Tecnologías y Librerías

- **Lenguaje:** Kotlin
- **Base de Datos:** Room (abstracción sobre SQLite)
- **Arquitectura:** MVVM (Model-View-ViewModel) como variante de MVC
- **UI:** Material Design Components
- **Navegación:** Navigation Component
- **Inyección de Dependencias:** Hilt o Koin (opcional)
- **Corrutinas:** Para operaciones asíncronas
- **LiveData/Flow:** Para observación de datos

#### 4.2.2 Patrones de Diseño a Utilizar

- **Repository Pattern:** Para abstraer el acceso a datos
- **Observer Pattern:** Para actualizar la UI cuando cambian los datos
- **Singleton Pattern:** Para la instancia de la base de datos
- **Factory Pattern:** Para crear instancias de ViewModels

#### 4.2.3 Estructura de Datos

- **Entities:** Clases de datos con anotaciones de Room
- **DAOs:** Interfaces con métodos de acceso a datos
- **Database:** Clase abstracta que extiende RoomDatabase
- **ViewModels:** Clases que manejan la lógica de presentación
- **Activities/Fragments:** Componentes de UI

---

## 5. CONCLUSIONES

### 5.1 Logros Alcanzados

1. **Arquitectura MVC Diseñada:** Se logró diseñar una arquitectura de software basada en el patrón MVC, adaptada para desarrollo Android con Kotlin, garantizando la separación de responsabilidades entre las capas de Modelo, Vista y Controlador.

2. **Sistema Completo:** Se diseñó un sistema completo de gestión de tienda que permite a los emprendedores administrar productos, categorías, registrar ventas, gestionar clientes y organizar envíos de manera eficiente.

3. **Base de Datos Local:** Se diseñó una base de datos SQLite usando Room que permite el funcionamiento offline completo de la aplicación, cumpliendo con el requisito de no depender de servicios externos.

4. **Diagrama de Clases Corregido:** Se validó y corrigió el diagrama de clases conceptual, asegurando que todas las relaciones y multiplicidades sean correctas.

5. **Separación de Responsabilidades:** La arquitectura MVC permite que cada componente tenga una responsabilidad clara, facilitando el mantenimiento y la escalabilidad del sistema.

### 5.2 Ventajas del Patrón MVC en Android

- **Mantenibilidad:** Modificar una capa no afecta directamente a las otras.
- **Reutilización:** La lógica de negocio puede ser reutilizada en diferentes vistas.
- **Testabilidad:** Facilita la realización de pruebas unitarias y de integración.
- **Escalabilidad:** Permite agregar nuevas funcionalidades sin reestructurar el sistema completo.
- **Compatibilidad:** Se integra bien con el framework de Android y las mejores prácticas de desarrollo móvil.

### 5.3 Recomendaciones Futuras

1. **Mejoras en la Interfaz:** Implementar un diseño más moderno siguiendo Material Design 3.
2. **Funcionalidades Adicionales:** Agregar sistema de reportes avanzados, exportación de datos a PDF/Excel, y sincronización en la nube (opcional).
3. **Optimización:** Implementar paginación para listas grandes, caché de imágenes, y optimización de consultas a la base de datos.
4. **Seguridad:** Mejorar el sistema de autenticación, implementar encriptación de datos sensibles, y agregar backup automático.
5. **Testing:** Implementar pruebas unitarias, pruebas de integración, y pruebas de UI para garantizar la calidad del código.

### 5.4 Reflexión Final

El desarrollo de este sistema utilizando el patrón MVC ha demostrado la importancia de una arquitectura bien definida en el desarrollo de software móvil. La separación de responsabilidades no solo facilita el desarrollo inicial, sino que también garantiza que el sistema sea mantenible y escalable a largo plazo.

El sistema cumple con los objetivos planteados y proporciona una solución práctica y accesible para los emprendedores que necesitan gestionar su negocio de manera eficiente mediante una aplicación móvil Android desarrollada en Kotlin.

---

**FIN DEL DOCUMENTO**

