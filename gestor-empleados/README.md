# Gestor de Empleados

Este proyecto es una aplicación de gestión de empleados construida con Spring Boot. Proporciona una API RESTful para realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre los empleados.

## Estructura del Proyecto

El proyecto sigue la siguiente estructura de directorios:

```
gestor-empleados
├── pom.xml                     # Configuración del proyecto Maven
├── .gitignore                  # Archivos y directorios a ignorar por Git
├── README.md                   # Documentación del proyecto
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── uam
│   │   │           └── gestorempleados
│   │   │               ├── GestorEmpleadosApplication.java  # Punto de entrada de la aplicación
│   │   │               ├── controller
│   │   │               │   └── EmpleadoController.java      # Controlador para manejar solicitudes de empleados
│   │   │               ├── dto
│   │   │               │   └── EmpleadoDto.java             # DTO para transferir datos de empleados
│   │   │               ├── service
│   │   │               │   └── DepartamentoService.java      # Lógica de negocio para empleados y departamentos
│   │   │               ├── repository
│   │   │               │   └── EmpleadoRepository.java       # Repositorio para acceso a datos de empleados
│   │   │               └── dal
│   │   │                   └── entity
│   │   │                       └── Empleado.java             # Entidad de empleado en la base de datos
│   │   └── resources
│   │       ├── application.properties  # Configuración de la aplicación
│   │       └── data.sql                # Scripts SQL para inicializar la base de datos
│   └── test
│       └── java
│           └── com
│               └── uam
│                   └── gestorempleados
│                       └── EmpleadoControllerTest.java  # Pruebas unitarias para el controlador de empleados
```

## Requisitos

- Java 11 o superior
- Maven
- Spring Boot

## Instalación

1. Clona el repositorio:
   ```
   git clone <url-del-repositorio>
   ```

2. Navega al directorio del proyecto:
   ```
   cd gestor-empleados
   ```

3. Compila el proyecto:
   ```
   mvn clean install
   ```

4. Ejecuta la aplicación:
   ```
   mvn spring-boot:run
   ```

## Uso

La API RESTful expone los siguientes endpoints:

- `GET /empleados/{id}`: Obtiene un empleado por su ID.
- `POST /empleados`: Crea un nuevo empleado.
- `PUT /empleados/{id}`: Actualiza un empleado existente.
- `DELETE /empleados/{id}`: Elimina un empleado por su ID.

## Contribuciones

Las contribuciones son bienvenidas. Por favor, abre un issue o envía un pull request para discutir cambios.

## Licencia

Este proyecto está bajo la Licencia MIT.