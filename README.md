# Quiz Application - Spring Boot 🧠

Aplicación web para la gestión y resolución de cuestionarios, construida con **Spring Boot 3** y **Thymeleaf**. Construida para el curso [Spring Framework para desarrollo Java] (https://www.coursera.org/learn/spring-framework-for-java-development/).

## 🚀 Características

- **Gestión de Roles:**
  - **ADMIN:** CRUD completo de preguntas (Crear, Leer, Editar, Eliminar).
  - **USER:** Acceso a la resolución del cuestionario y visualización de resultados.
- **Validación de Datos:** Procesamiento de cadenas de texto para convertirlas en listas de opciones dinámicas.
- **Sistema de Calificación Inteligente:** El motor de evaluación normaliza las respuestas (elimina acentos y diferencia de mayúsculas) para evitar errores injustos.
- **Persistencia en Memoria:** Uso de estructuras de datos optimizadas (`HashMap`) para una respuesta rápida del sistema.

## 🛠️ Tecnologías utilizadas

- **Java 21**
- **Spring Boot 3.x**
- **Spring Security** (Autenticación y Autorización basada en roles)
- **Thymeleaf** (Motor de plantillas)
- **Maven** (Gestión de dependencias)

## 🔧 Configuración necesaria

Para que las funciones de **Edición (PUT)** y **Eliminación (DELETE)**  asegúrate de tener activado el siguiente filtro en tu `application.properties`:

```properties
spring.mvc.hiddenmethod.filter.enabled=true