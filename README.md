# Gestión RRHH

Aplicación Java orientada a la gestión de clientes, empleados, proyectos y gastos de proyecto, desarrollada con Jakarta Persistence (JPA) y MySQL. El proyecto muestra un ejemplo práctico de acceso a datos mediante DAO y mapeo de entidades JPA.

## ¿Qué incluye?

- Gestión de clientes mediante un menú interactivo.
- Gestión de proyectos, empleados, departamentos, productos y asignaciones a proyectos.
- Cálculo de costes reales de proyectos y generación de un informe de gastos.
- Ejemplos de pruebas y uso de los DAOs en el paquete de pruebas.

## Estructura del proyecto

- [src/main/java/modelo/entities](src/main/java/modelo/entities): entidades JPA del dominio.
- [src/main/java/modelo/dao](src/main/java/modelo/dao): implementaciones de acceso a datos.
- [src/main/java/principales](src/main/java/principales): clases principales para ejecutar la aplicación.
- [src/main/java/test](src/main/java/test): clases de prueba y validación.
- [src/main/resources/META-INF/persistence.xml](src/main/resources/META-INF/persistence.xml): configuración de persistencia.

## Tecnologías utilizadas

- Java
- Jakarta Persistence (JPA)
- MySQL
- Hibernate / EntityManager

## Requisitos previos

- Java JDK compatible con el proyecto.
- Servidor MySQL en ejecución.
- Base de datos creada en MySQL.
- Driver JDBC para MySQL y un proveedor JPA (por ejemplo, Hibernate) disponibles en el classpath del proyecto.

## Configuración

1. Asegúrate de tener una base de datos MySQL disponible.
2. Ajusta los datos de conexión en [src/main/resources/META-INF/persistence.xml](src/main/resources/META-INF/persistence.xml) si es necesario:
   - URL de la base de datos
   - usuario
   - contraseña
3. Verifica que las tablas requeridas existan en la base de datos.

## Ejecución

Puedes ejecutar las clases principales desde tu IDE preferido:

- [src/main/java/principales/GestionClientes.java](src/main/java/principales/GestionClientes.java): menú interactivo para gestionar clientes.
- [src/main/java/principales/ImprimirGastos.java](src/main/java/principales/ImprimirGastos.java): genera un informe de gastos para un proyecto y actualiza su coste real.

## Ejemplo de uso

- Inicia la aplicación de gestión de clientes para insertar, buscar, actualizar o eliminar clientes.
- Ejecuta la clase de informe de gastos para obtener un resumen financiero de un proyecto terminado o crear datos de prueba si no existe ninguno.

## Notas

Este proyecto está pensado como una muestra académica de integración entre Java, JPA y bases de datos relacionales. Puede servir como base para ampliarlo con más funcionalidades de RRHH o de gestión empresarial.
