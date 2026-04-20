# Sistema de Gestión de Pedidos — Clean Architecture

## Descripción

Este proyecto implementa un sistema de gestión de pedidos utilizando Clean Architecture, aplicando una separación estricta de responsabilidades en cuatro capas (círculos concéntricos).
El objetivo es construir un sistema mantenible, escalable y desacoplado, donde las reglas de negocio (dominio) no dependan de frameworks externos como Spring o JPA.

---

## Arquitectura Implementada

Se implementa Clean Architecture, dividida en 4 capas principales:

```
┌──────────────────────────────┐
│ Frameworks & Drivers         │  → Spring Boot, JPA, H2
├──────────────────────────────┤
│ Interface Adapters           │  → Controllers, DTOs, Repositorios
├──────────────────────────────┤
│ Use Cases                    │  → Casos de uso + puertos
├──────────────────────────────┤
│ Entities (Domain)            │  → Lógica de negocio pura
└──────────────────────────────┘
```

### Regla de Dependencia

Todas las dependencias apuntan hacia adentro:

* adapter → usecase → domain
* El dominio NO depende de nada externo

---

## Estructura del Proyecto

```
com.example.cleanpedidos/
├── domain/
│   ├── entity/
│   │   └── Pedido.java
│   └── valueobject/
│       ├── PedidoId.java
│       ├── LineaPedido.java
│       ├── Dinero.java
│       └── EstadoPedido.java
│
├── usecase/
│   ├── CrearPedidoUseCase.java
│   ├── ConsultarPedidoUseCase.java
│   ├── port/
│   │   └── PedidoRepositoryPort.java
│   └── impl/
│       ├── CrearPedidoService.java
│       └── ConsultarPedidoService.java
│
├── adapter/
│   ├── in/web/
│   │   ├── PedidoController.java
│   │   └── dto/
│   └── out/persistence/
│       ├── PedidoJpaEntity.java
│       ├── PedidoJpaRepository.java
│       └── PedidoRepositoryAdapter.java
│
├── config/
│   └── PedidoConfiguration.java
│
└── CleanPedidosApplication.java
```

---

## Explicacion por capas

### Domain (Entities)

Contiene la lógica de negocio pura:

* Pedido → Aggregate Root
* LineaPedido, Dinero, PedidoId → Value Objects
* EstadoPedido → Enum

No usa Spring , no usa JPA, es totalmente testeable sin framework

### Use Cases

Define la lógica de aplicación:

* Interfaces: CrearPedidoUseCase, ConsultarPedidoUseCase
* Implementaciones: CrearPedidoService
* Puerto: PedidoRepositoryPort

Aplica DIP (Dependency Inversion Principle) y no depende de infraestructura

### Interface Adapters

Actúan como puente entre el exterior y el sistema:

* PedidoController → expone endpoints REST
* DTOs → request/response
* PedidoRepositoryAdapter → traduce dominio ↔ JPA

### Frameworks & Drivers

Tecnologías externas:

* Spring Boot
* Spring Data JPA
* Base de datos H2

---

## Instrucciones de Ejecución

1. Clonar el repositorio:

```bash
git clone https://github.com/JorgeRicoP/Rico-Post1-U8.git
```

2. Abrir en IntelliJ IDEA

3. Ejecutar la aplicación:

```bash
mvn spring-boot:run
```

4. El servidor iniciará en:

```
http://localhost:8080
```

---

## Capturas de pantalla

* Crear pedido (POST)

![POST201Created.jpg](captures/POST201Created.jpg)

* Consultar pedido

![GET200OK.jpg](captures/GET200OK.jpg)

* Listar pedidos

![GET200OK_ListarTodos.jpg](captures/GET200OK_ListarTodos.jpg)

* Validacion (Cliente vacio)

![POST400BR_Vacio.jpg](captures/POST400BR_Vacio.jpg)

* Validacion (Cantidad invalida)

![POST400BR_Cant.jpg](captures/POST400BR_Cant.jpg)

---
