# Sistema de Gestión de Tareas

## 📝 Descripción

Esta es una aplicación de consola desarrollada con Spring Boot que permite gestionar una lista de tareas (To-Do List). La aplicación demuestra el uso de conceptos clave de Spring Framework como la inyección de dependencias, la configuración externa con perfiles (profiles) y el manejo de la lógica de negocio en capas de servicio.

## ⚙️ Tecnologías Utilizadas

*   **Java 17**
*   **Spring Boot 3**
*   **Maven**

## 🚀 Instrucciones de Ejecución

### Prerrequisitos

*   Tener instalado Java 17 o superior.
*   Tener instalado Maven.

### Clonar el Repositorio

```bash
git clone https://github.com/sudogringo/FundamentosSpingBoot.git
cd tareas
```

### Ejecutar la Aplicación

Puedes ejecutar la aplicación desde la línea de comandos utilizando el Maven Wrapper incluido en el proyecto.

```bash
./mvnw spring-boot:run
```

## 🔧 Cambiar entre Perfiles (Profiles)

La aplicación utiliza perfiles de Spring para configurar diferentes comportamientos para los entornos de desarrollo (`dev`) y producción (`prod`).

### Perfil de Desarrollo (`dev`)

Para activar el perfil de desarrollo, ejecuta la aplicación con el siguiente argumento:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

Este perfil está configurado con un límite de 10 tareas y muestra estadísticas detalladas.

### Perfil de Producción (`prod`)

Para activar el perfil de producción, ejecuta la aplicación con el siguiente argumento:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```

Este perfil está configurado con un límite de 1000 tareas y deshabilita la visualización de estadísticas.

## 📸 Capturas de Pantalla

### Ejecución con Perfil `dev`

![Imagen de Dev](./Screenshot_dev.png)
### Ejecución con Perfil `prod`

![Imagen de prod](./Screenshot_prod.png)

## 💭 Conclusiones Personales

Este proyecto ha sido una excelente práctica para consolidar los fundamentos de Spring Boot. La configuración de perfiles (`profiles`) es una característica particularmente poderosa, ya que permite que la misma base de código se comporte de manera diferente en entornos de desarrollo y producción, lo cual es fundamental en aplicaciones reales. La transición de `javax` a `jakarta` también fue un aprendizaje importante sobre la evolución del ecosistema de Java.

## 👤 Autor

*   **Nombre:** Tiago Cunto Boberg
*   **Legajo:** 52629
