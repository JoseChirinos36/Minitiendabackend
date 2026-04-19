## Reserva de Inventario API
Este módulo gestiona la lógica de negocio, persistencia y reglas de integridad para el sistema de reservas.

## Stack Tecnologico

* **Java 21**
* **Quarkus 3.x**: Aprovechando las capacidades de Native Compilation y bajo consumo de memoria.
* **Maven 3.9.9**
* **Base de datos**: H2

## Instruccion de ejecucion
### 1. Levantar el Backend (Quarkus)
Asegúrese de tener Java 21 o superior instalado.

Asegúrese de tener maven 3.x.x instalado.

```bash
cd backend-folder

# Para ejecutar las pruebas 
 mvn clean test 
 
# Ejecutar Quarkus en modo desarrollo
./mvn quarkus:dev
```

El backend estará disponible en el puerto 8080

## Base de datos
Para la base de datos se utilizó H2, y como se tiene la libreria de hibernate, las tablas se crean automaticamente a partir de las nomenclatura de @Table agregado en la entidad.

Lo que se dejó fueron algunos scripts de inserts para las pruebas locales.

## Estrategia de Pruebas (Casos Críticos)
Se implementaron pruebas de integración con REST Assured cubriendo el flujo crítico del negocio. Se verifican directamente sobre el `Resource`:
* Creación exitosa de una reserva (afectación de stock).
* Cancelación de una reserva (liberación de stock).
* Validaciones de reglas de negocio frente a peticiones incorrectas.

---

## Decisiones Técnicas y Arquitectura

El diseño del sistema se basó en los requerimientos de robustez, manejo de casos borde y escalabilidad detallados en la prueba:


1. **Arquitectura por Dominios:** El backend está estructurado en módulos separados por dominio (`productos`, `reservas`, `commons`, `exceptions`). Los servicios de reservas no acceden directamente a los repositorios de productos, sino que se comunican a través del servicio correspondiente, garantizando el bajo acoplamiento.
2. **Concurrencia Pesimista (Prevención de Sobreventa):** Dado que se especifica que son "productos de alto movimiento", se implementó concurrencia pesimista (`LockModeType.PESSIMISTIC_WRITE`). En escenarios de alta contención, esto bloquea la fila a nivel transaccional y previene lecturas sucias, asegurando que dos usuarios no puedan reservar el último stock simultáneamente, sin delegar lógicas complejas de reintento al cliente.
3. **Auditoría y Borrado Lógico (Soft Delete):** Las cancelaciones y expiraciones de reservas no eliminan el registro de la base de datos. Se actualiza el estado (`CANCELADA` / `EXPIRADA`) para mantener el historial auditable sin romper el cálculo dinámico del stock.
4. **Seguridad y Enmascaramiento:** El nombre real del cliente se persiste íntegro en la base de datos para fines de auditoría. El enmascaramiento (ej. `J***n`) se aplica exclusivamente en tiempo de lectura (DTO/Mapper) durante la consulta del historial, protegiendo los datos sensibles en la UI.
5. **Manejo Estructurado de Errores:** Se implementó una comunicación resiliente entre el Front y el Back. El Frontend es capaz de interceptar excepciones de negocio (409 Conflict) y validaciones de Hibernate (400 Bad Request), transformándolas en mensajes amigables para el usuario sin que la aplicación colapse.
6. **Job de Expiración (Bonus):** Se implementó un servicio programado (`@Scheduled`) que corre periódicamente para identificar reservas en estado `ACTIVA` que superen los 30 minutos, cambiándolas a `EXPIRADA` y liberando el stock automáticamente.

## Supuestos y Casos Borde Contemplados

Durante el desarrollo, se tomaron las siguientes decisiones sobre casos no especificados explícitamente:

* **Cantidades Inválidas:** Se bloquean desde el origen (Frontend) y se validan en el Backend (`@Min(1)`) reservas con cantidad 0, negativas o decimales.
* **Timezone:** Para el cálculo de la expiración de 30 minutos, el sistema utiliza **UTC** de manera estándar en el servidor para evitar inconsistencias por zonas horarias del cliente.
* **Cálculo de Stock Seguro:** Al cancelar o expirar una reserva, el sistema verifica que la reserva estuviera previamente `ACTIVA` (Idempotencia) para evitar que una doble cancelación devuelva stock inexistente al producto.
* **Filtros en el Historial:** El frontend utiliza `URLSearchParams` para enviar únicamente los filtros activos al backend. Esto permite combinar libremente búsquedas por texto, rangos de fecha y estados sin romper la paginación dinámica.
