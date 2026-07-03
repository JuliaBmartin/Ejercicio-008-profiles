# Block3-Profiles (Spring Boot)

Este proyecto es un ejercicio práctico para comprender cómo configurar y activar diferentes perfiles (Profiles) en una aplicación Spring Boot. Esto permite gestionar configuraciones específicas según el entorno de ejecución (por ejemplo, local, integración o producción).

---

## 📝 Descripción

El ejercicio demuestra cómo inyectar valores específicos de base de datos (`bd.url`) dependiendo del perfil activo configurado en la aplicación.

### Estructura y Configuración:

1. **`Main.java`**:
   - Implementa la interfaz `CommandLineRunner`.
   - Utiliza la anotación `@Value("${bd.url}")` para inyectar dinámicamente la propiedad `bd.url` según el perfil activo.
   - Imprime el valor en consola al arrancar la aplicación.

2. **Archivos de Configuración (`src/main/resources`)**:
   - **`application.properties`**: Define la configuración global y el perfil activo por defecto. Actualmente configurado como:
     ```properties
     spring.profiles.active=INT
     ```
   - **`application-local.yml`**: Configuración para el perfil `local`.
     ```yaml
     bd:
       url: localhost:5432
     ```
   - **`application-INT.yml`**: Configuración para el perfil de integración `INT`.
     ```yaml
     bd:
       url: int.nter.com:5432
     ```
   - **`application-PRO.yml`**: Configuración para el perfil de producción `PRO`.
     ```yaml
     bd:
       url: pro.nter.com:5432
     ```

---

## 🚀 Cómo Ejecutar y Probar Diferentes Perfiles

Puedes ejecutar la aplicación y cambiar el perfil activo desde tu IDE o desde la consola utilizando Maven:

### 1. Ejecutar con el perfil por defecto (`INT`):
```bash
mvn spring-boot:run
```
**Salida esperada en consola:**
```text
The following 1 profile is active: "INT"
...
Valor de bd.url: int.nter.com:5432
```

### 2. Ejecutar activando el perfil de Producción (`PRO`):
```bash
mvn spring-boot:run "-Dspring-boot.run.profiles=PRO"
```
**Salida esperada en consola:**
```text
The following 1 profile is active: "PRO"
...
Valor de bd.url: pro.nter.com:5432
```

### 3. Ejecutar activando el perfil Local (`local`):
```bash
mvn spring-boot:run "-Dspring-boot.run.profiles=local"
```
**Salida esperada en consola:**
```text
The following 1 profile is active: "local"
...
Valor de bd.url: localhost:5432
```

---

## 💡 Conceptos Clave Aprendidos

* **Perfiles (`Profiles`)**: Facilitan la segregación y organización de configuraciones por entorno (desarrollo, pruebas, producción), evitando modificar el código fuente entre despliegues.
* **Resolución automática de archivos**: Spring Boot busca y carga automáticamente ficheros con el patrón `application-{profile}.properties` o `application-{profile}.yml` si el perfil `{profile}` está activo.
* **Inyección con `@Value`**: Permite desacoplar el código Java de los valores de configuración externos de manera sencilla.

---

# Block3-Profiles (Spring Boot) - English

This project is a practical exercise to understand how to configure and activate different profiles (Profiles) in a Spring Boot application. This allows managing environment-specific configurations (e.g., local, integration, or production).

---

## 📝 Description

The exercise demonstrates how to dynamically inject database connection URLs (`bd.url`) based on the active profile configured in the application.

### Structure and Configuration:

1. **`Main.java`**:
   - Implements the `CommandLineRunner` interface.
   - Uses the `@Value("${bd.url}")` annotation to dynamically inject the property `bd.url` based on the active profile.
   - Prints the value to the console upon application startup.

2. **Configuration Files (`src/main/resources`)**:
   - **`application.properties`**: Defines global configurations and sets the default active profile. Currently set to:
     ```properties
     spring.profiles.active=INT
     ```
   - **`application-local.yml`**: Configuration for the `local` profile.
     ```yaml
     bd:
       url: localhost:5432
     ```
   - **`application-INT.yml`**: Configuration for the integration profile `INT`.
     ```yaml
     bd:
       url: int.nter.com:5432
     ```
   - **`application-PRO.yml`**: Configuration for the production profile `PRO`.
     ```yaml
     bd:
       url: pro.nter.com:5432
     ```

---

## 🚀 How to Run and Test Different Profiles

You can run the application and switch the active profile from your IDE or via the Maven command line:

### 1. Run with default profile (`INT`):
```bash
mvn spring-boot:run
```
**Expected console output:**
```text
The following 1 profile is active: "INT"
...
Valor de bd.url: int.nter.com:5432
```

### 2. Run with Production profile (`PRO`):
```bash
mvn spring-boot:run "-Dspring-boot.run.profiles=PRO"
```
**Expected console output:**
```text
The following 1 profile is active: "PRO"
...
Valor de bd.url: pro.nter.com:5432
```

### 3. Run with Local profile (`local`):
```bash
mvn spring-boot:run "-Dspring-boot.run.profiles=local"
```
**Expected console output:**
```text
The following 1 profile is active: "local"
...
Valor de bd.url: localhost:5432
```

---

## 💡 Key Concepts Learned

* **Profiles**: They allow segregating configuration options for different environments (local development, testing, staging, production) without altering the application code.
* **Auto-discovery**: Spring Boot automatically locates and loads files matching `application-{profile}.properties` or `application-{profile}.yml` when the corresponding profile is active.
* **Injection with `@Value`**: Decouples Java beans from external configurations in a clean and standard way.
