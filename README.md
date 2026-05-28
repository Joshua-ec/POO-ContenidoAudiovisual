# Sistema de Gestión de Contenido Audiovisual

Este proyecto consiste en el desarrollo y refactorización de un sistema orientado a objetos para la gestión de inventario audiovisual (películas, series y documentales)
 Se ha estructurado siguiendo las mejoras prácticas de diseño de software

##  Estructura del Proyecto

El código fuente se encuentra organizado de forma limpia dentro del directorio `src` en los siguientes paquetes:

* **modelo**: Contiene las clases principales del dominio y la definición de los objetos de datos.
* **logica**: Alberga los controladores del sistema y el manejador encargado de la lectura y escritura del archivo `inventario.csv`.
* **principal**: Contiene la clase `Main` que da inicio y ejecuta la aplicación.
* **test**: Suite de pruebas unitarias automatizadas para asegurar el correcto funcionamiento de cada componente.

##  Tecnologías y Herramientas

* **Java** (Versión 21)
* **Maven** (Gestor de dependencias del proyecto)
* **JUnit 5** (Framework utilizado para las pruebas unitarias)

## 🧪 Pruebas Unitarias

El sistema cuenta con una suite de pruebas para validar la estabilidad de la lógica.

Para ejecutar las pruebas de manera local desde la terminal, se puede utilizar el siguiente comando de Maven:

mvn test