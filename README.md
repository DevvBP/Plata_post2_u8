# Sistema Bancario: Arquitectura CQRS y Event Sourcing

Este repositorio contiene la implementación de un sistema bancario utilizando un enfoque avanzado basado en **CQRS (Command Query Responsibility Segregation)** y **Event Sourcing**, construido con **Spring Boot 3.x** y **Java 17**.

## Arquitectura del Proyecto

El desarrollo está estructurado bajo los siguientes patrones:

### 1. CQRS (Segregación de Responsabilidades)
Hemos separado las operaciones que modifican el estado (Commands) de aquellas que lo consultan (Queries). Esto permite optimizar, escalar y asegurar cada lado de forma independiente.

- **Command Side (Escritura):** Se encarga de validar reglas de negocio y procesar las intenciones de cambio a través de comandos (`CrearCuentaCommand`, `DepositarDineroCommand`, `RetirarDineroCommand`).
- **Query Side (Lectura):** Mantiene modelos de datos desnormalizados (`CuentaView`, `MovimientoView`) optimizados para consultas rápidas.

### 2. Event Sourcing
El estado actual de las entidades (como una `Cuenta`) no se almacena como una última foto en una base de datos tradicional. En su lugar, el **estado se deriva enteramente de una secuencia inmutable de eventos** que representan todo lo que ha ocurrido en el sistema (ej. `CuentaCreadaEvent`, `DineroDepositadoEvent`, `DineroRetiradoEvent`).

- **Event Store:** Cada operación aprobada por el modelo de escritura se graba permanentemente en el `Event Store`.
- **Reconstrucción del Estado:** Para ejecutar nuevas validaciones (ej. retirar dinero), el servicio de comandos carga el historial completo de eventos de la cuenta y los re-aplica (reduce) en memoria para calcular el saldo exacto en tiempo real.
- **Proyecciones (Projectors):** Un listener asíncrono reacciona a los nuevos eventos emitidos, actualizando las entidades del Query Side (`CuentaView` y `MovimientoView`) para que las búsquedas futuras sean inmediatas.

## Pruebas y Evidencias
El proyecto incluye un conjunto de pruebas realizadas sobre los endpoints REST para garantizar el correcto flujo de eventos y las actualizaciones en el Read Model.

Las evidencias de las pruebas (logs de consola, peticiones y respuestas HTTP) se encuentran documentadas en la carpeta `/docs`.

## Tecnologías Utilizadas
- Java 17
- Spring Boot 3.4
- Spring Data JPA
- Base de datos en memoria H2
- Lombok
- Jackson (para serialización/deserialización del Event Store)
