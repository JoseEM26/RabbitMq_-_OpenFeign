# Proyecto Spring Boot: RabbitMQ y OpenFeign

Este repositorio contiene un conjunto de microservicios desarrollados en Java con **Spring Boot** para demostrar el uso y configuración de dos tecnologías clave en la comunicación y sincronización de microservicios: **RabbitMQ (comunicación asíncrona)** y **OpenFeign (comunicación síncrona)**.

El proyecto está estructurado en dos secciones principales:

---

## 1. Comunicación Asíncrona con RabbitMQ

Esta sección gestiona la comunicación asíncrona mediante colas de mensajería (RabbitMQ) entre un publicador de reclamos y un consumidor de atenciones. Se compone de dos versiones organizadas en módulos independientes:

### Versión Original (`ms-reclamos` & `ms-atencion`)
* **ms-reclamos (Puerto: 8081):** Publicador que guarda un reclamo en su base de datos (`ms_reclamos`) y publica el mensaje en la cola de RabbitMQ (`pedido_queue`). Utiliza la convención de nombres con mayúscula inicial (`DetalleReclamo`).
* **ms-atencion (Puerto: 8082):** Consumidor que escucha la cola y guarda la atención en su base de datos (`ms_atencion`).

### Versión Refactorizada (`ms-reclamos_02` & `ms-atencion_02`)
* **ms-reclamos_02 (Puerto: 8081):** Publicador refactorizado con la convención estándar camelCase (`detalleReclamo`).
* **ms-atencion_02 (Puerto: 8082):** Consumidor refactorizado que consume y procesa los reclamos guardando las atenciones en la base de datos local mediante la cola de RabbitMQ.

---

## 2. Comunicación Síncrona con OpenFeign

Esta sección simula un sistema académico universitario que realiza llamadas síncronas HTTP de forma declarativa entre microservicios utilizando **Spring Cloud OpenFeign**:

* **Materia (Puerto: 8081):** Microservicio que gestiona y expone las materias (o asignaturas) disponibles mediante base de datos (`ms_materia`).
* **Curso (Puerto: 8082):** Microservicio que gestiona los cursos (`ms_curso`). Al crear un curso, realiza una consulta HTTP síncrona mediante OpenFeign al microservicio **Materia** para validar la existencia de la materia antes de guardar el curso en base de datos.

### Tecnologías Clave Utilizadas
* **Java 17 / Spring Boot 3.x / 4.x**
* **Spring Cloud OpenFeign**
* **Spring Boot AMQP (RabbitMQ)**
* **Spring Data JPA & Hibernate**
* **MySQL Database**
* **Lombok**

---

## Instrucciones para Ejecutar y Probar

### Requisitos Previos
1. **RabbitMQ:** Asegúrate de tener RabbitMQ ejecutándose localmente en el puerto predeterminado `5672` con el usuario/contraseña predeterminados `guest/guest`.
2. **Base de Datos MySQL:** MySQL activo en el puerto `3306` con el usuario `root` y contraseña `mysql`. Las bases de datos se crearán automáticamente gracias al parámetro `createDatabaseIfNotExist=true`.

### Ejecutar los Microservicios de OpenFeign
1. Inicia el servicio **Materia** (`MateriaApplication.java`).
2. Inicia el servicio **Curso** (`CursoApplication.java`).

#### Probar Creación de Curso con Validación Feign
Envía una petición POST para crear un curso:
* **Endpoint:** `POST http://localhost:8082/curso`
* **Cuerpo JSON:**
```json
{
  "detalleCurso": "Curso de Programación Avanzada",
  "idMateria": 1,
  "fechaCurso": "2026-05-24"
}
```
*Si la materia con ID `1` existe en el microservicio Materia, el curso se guardará correctamente. De lo contrario, retornará un error `404 Not Found`.*
