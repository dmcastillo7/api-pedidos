# API Reactiva de Pedidos

## Descripción del proyecto

API REST desarrollada con Java y Spring Boot WebFlux como parte del taller individual de la Unidad 2 de la asignatura de Programación Avanzada.

El proyecto permite consultar pedidos almacenados temporalmente en memoria, aplicar reglas de negocio mediante programación funcional y gestionar flujos de datos reactivos utilizando Mono y Flux.

Además, incorpora pruebas unitarias y de integración para verificar la lógica del servicio y el comportamiento de las respuestas HTTP.

## Información académica

| Campo | Información |
|---|---|
| Universidad | Universidad de las Fuerzas Armadas ESPE |
| Carrera | Ingeniería en Tecnologías de la Información |
| Asignatura | Programación Avanzada |
| Nivel | Séptimo semestre |
| NRC | 36759 |
| Unidad | 2 |
| Práctica | 2.1 |
| Docente | Dra. Eleana Jerez Villota |
| Estudiante | Darío Miguel Castillo Salazar |
| Período académico | Septiembre 2026 – Febrero 2027 |

## Tecnologías utilizadas

- Java
- Spring Boot
- Spring WebFlux
- Project Reactor
- Streams API
- Apache Maven
- JUnit 5
- StepVerifier
- WebTestClient
- IntelliJ IDEA
- Postman
- Git y GitHub

## Funcionalidades

- Consulta de todos los pedidos registrados en memoria.
- Filtrado de pedidos aprobados con un total mayor o igual a $100.
- Consulta individual de pedidos mediante su identificador.
- Manejo de pedidos inexistentes mediante HTTP 404.
- Transformación de nombres de clientes a mayúsculas.
- Eliminación de nombres duplicados y ordenamiento alfabético.
- Implementación de interfaces funcionales Predicate, Function, Consumer y Supplier.
- Transmisión progresiva de cinco eventos mediante Server-Sent Events (SSE).
- Pruebas unitarias y de integración automatizadas.

## Arquitectura del proyecto

La aplicación mantiene una separación de responsabilidades mediante tres componentes:

| Componente | Responsabilidad |
|---|---|
| Pedido | Representación del modelo de datos. |
| PedidoService | Procesamiento funcional, reactivo y reglas de negocio. |
| PedidoController | Gestión de solicitudes y respuestas HTTP. |
| PedidoServiceTest | Pruebas unitarias del servicio. |
| PedidoControllerTest | Pruebas de integración HTTP. |

El proyecto no utiliza una base de datos. Los pedidos se almacenan en una colección en memoria.

## Datos de prueba

| ID | Cliente | Total | Estado |
|---|---|---:|---|
| 1 | Carlos | 150.00 | APROBADO |
| 2 | Ana | 100.00 | APROBADO |
| 3 | Carlos | 200.00 | APROBADO |
| 4 | Luis | 80.00 | PENDIENTE |
| 5 | Ana | 180.00 | PENDIENTE |
| 6 | Maria | 90.00 | PENDIENTE |

## Endpoints disponibles

URL base: http://localhost:8081

| Método | Endpoint | Descripción |
|---|---|---|
| GET | /api/pedidos | Consulta todos los pedidos. |
| GET | /api/pedidos/aprobados | Consulta pedidos aprobados con total mayor o igual a 100. |
| GET | /api/pedidos/{id} | Consulta un pedido por su identificador. |
| GET | /api/pedidos/eventos | Transmite cinco eventos SSE progresivos. |

### Ejemplos de consultas

Consultar todos los pedidos:

    GET http://localhost:8081/api/pedidos

Consultar pedidos aprobados:

    GET http://localhost:8081/api/pedidos/aprobados

Consultar un pedido existente:

    GET http://localhost:8081/api/pedidos/2

Consultar un pedido inexistente:

    GET http://localhost:8081/api/pedidos/999

La última consulta genera una respuesta HTTP 404 Not Found.

## Requisitos previos

- JDK compatible con la versión configurada en pom.xml.
- Git.
- IntelliJ IDEA (opcional).
- Conexión a Internet para descargar las dependencias.

## Instalación y ejecución

### 1. Clonar el repositorio

    git clone https://github.com/dmcastillo7/api-pedidos.git

### 2. Ingresar al directorio del proyecto

    cd api-pedidos

### 3. Compilar el proyecto

En Windows:

    .\mvnw.cmd clean package

En Linux o macOS:

    ./mvnw clean package

### 4. Ejecutar la aplicación

En Windows:

    .\mvnw.cmd spring-boot:run

En Linux o macOS:

    ./mvnw spring-boot:run

La aplicación estará disponible en:

http://localhost:8081/api/pedidos

## Verificación de eventos SSE

Para visualizar la transmisión progresiva de los pedidos desde Windows, ejecutar:

    curl.exe -N http://localhost:8081/api/pedidos/eventos

El servidor transmite cinco eventos con intervalos de un segundo mediante delayElements(), sin utilizar Thread.sleep().

## Pruebas automatizadas

El proyecto incluye cuatro pruebas unitarias y dos pruebas de integración.

### Pruebas unitarias

- Filtrado de pedidos aprobados.
- Exclusión de pedidos pendientes.
- Ordenamiento y eliminación de clientes duplicados.
- Consulta de un identificador inexistente.

### Pruebas de integración

- Consulta de pedidos aprobados con respuesta HTTP 200.
- Consulta de un pedido inexistente con respuesta HTTP 404.

Las pruebas se encuentran organizadas mediante el patrón AAA (Arrange, Act, Assert).

Para ejecutar todas las pruebas en Windows:

    .\mvnw.cmd clean test

En Linux o macOS:

    ./mvnw clean test

## Autor

**DARIO MIGUEL CASTILLO SALAZAR**