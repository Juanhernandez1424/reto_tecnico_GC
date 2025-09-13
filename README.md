# 📝 Automatización – GodoyCordoba

Este proyecto automatiza la creación y validación de **Creación de Usuarios, Sectores, Temas, Subtemas y Preguntas** en la plataforma **GodoyCordoba** usando **Selenium WebDriver con Java**.

## 📦 Arquitectura del Proyecto
Este proyecto sigue el patrón de diseño **Page Object Model (POM)** para garantizar una estructura modular, reutilizable y mantenible. La lógica de automatización se organiza en:

```
src/
├── main/
│ ├── java/com/automatizacion
│ │ ├── locators/
│ │ │ ├── admin/
│ │ │ │ ├── LocatorsHome.java
│ │ │ │ ├── LocatorsModuloPreguntas.java
│ │ │ │ ├── LocatorsModuloSector.java
│ │ │ │ ├── LocatorsModuloSubtemas.java
│ │ │ │ ├── LocatorsModuloTemas.java
│ │ │ │ └── LocatorsPageAdmin.java
│ │ │ ├── evaluaciones/
│ │ │ │ └── LocatorsPage.java
│ │ ├── model/
│ │ │ └── Credenciales.java
│ │ ├── pages/page/
│ │ │ ├── admin_page/
│ │ │ │ ├── HomeAdmin.java
│ │ │ │ ├── LoginAdmin.java
│ │ │ │ ├── SectoresAdmin.java
│ │ │ │ ├── TemasAdmin.java
│ │ │ │ ├── SubtemasAdmin.java
│ │ │ │ └── PreguntasAdmin.java
│ │ │ ├── evaluaciones_page/
│ │ │ │ └── Page.java
│ │ │ ├── VariablesCompartidas.java
│ │ │ └── BasePage.java
│ │ ├── steps/
│ │ │ ├── Hooks.java
│ │ │ ├── StepsAdmin.java
│ │ │ └── StepsEvaluaciones.java
├── test/
│ ├── java/runner/
│ │ └── TestRunner.java
│ ├── resources/features/
│ │ ├── PageAdmin.feature
│ │ └── PageEvaluaciones.feature
├── screenshots/ # Capturas generadas por BasePage.screenShot()
└── config.properties # Configuración y credenciales del Admin
```

## 🚀 Características implementadas

- Creación automática de usuario inexistente.
- Login automático con credenciales de administrador.
- Navegación por módulos **Sectores, Temas, Subtemas y Preguntas**.
- Creación de 3 entidades para cada módulo.
- Uso de `VariablesCompartidas` para compartir datos entre steps.
- Captura de evidencias (screenshots) en cada paso importante.

## 🔧 Tecnologías usadas

- Java 11+
- Gradle
- Selenium WebDriver
- JUnit
- Page Object Model (POM)
- Cucumber
- Gherkin
- Faker

## 📝 Cómo ejecutar

1. Clona el repositorio:

   ```bash
   git clone 
   ```

2. Navega al proyecto y compílalo:

   ```bash
   cd automatizacion-godoycordoba-admin
   ./gradlew clean build
   ```

3. Ejecuta las pruebas:

   ```bash
   ./gradlew test
   ```
   También puedes ejecutar las pruebas desde el directorio src/test/java/runner/Testrunner, haciendo clic en el ícono de “play” que aparece a la izquierda de la clase.

## ✅ Casos de prueba destacados

| Caso                        | Descripción                                     |
|-----------------------------|-------------------------------------------------|
| `Crear usuario inexistente` | Se crea un usuario inexitsente e inicia sesión. |
| `Crear 3 Sectores`          | Inicia sesión y crea 3 sectores.                |
| `Crear 3 temas`             | Inicia sesión y crea 3 temas.                   |
| `Crear 3 subtemas`          | Inicia sesión y crea 3 subtemas.                |
| `Crear 3 preguntas`         | Inicia sesión y crea 3 preguntas.               |


## 📸 Evidencias

Se capturan screenshots en cada validación importante para facilitar el análisis de resultados.
Las capturas se almacenan en screenshots/ con nombre: Screenshot-yyyyMMdd-HHmmss.png

## 📊 Reportería de Cucumber
Los reportes se generan automáticamente al ejecutar las pruebas en dos formatos: HTML en target/cucumber-reports.html y JSON en reports/cucumber-report.json. Este último, por si se necesita hacer integración continua CI/CD

## 🧪 Requisitos

- Java 11 o superior
- Gradle
- Navegador Chrome
- WebDriver compatible con el navegador instalado
- Cucumber instalado como extensión o plugin en el entorno de desarrollo

## 📄 Licencia

Este proyecto es de libre uso con fines educativos y de prueba.
