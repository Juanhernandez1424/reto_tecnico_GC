# Formulario de Pruebas Automatizadas - DemoQA

Este proyecto automatiza el llenado y validación del formulario en el sitio [DemoQA - Practice Form](https://demoqa.com/automation-practice-form) usando **Selenium WebDriver** con Java.

## 📦 Arquitectura del Proyecto
Este proyecto sigue el patrón de diseño **Page Object Model (POM)** para garantizar una estructura modular, reutilizable y mantenible. La lógica de automatización se organiza en:

```
automatizacion/
├── main/
│   ├── locators/
│   │   └── LocatorsPracticeForm.java        # Localizadores de la página
│   ├── pages/
│   │   ├── BasePage.java                    # Clase base para definir patrón de diseño POM
│   │   └── practice_form/
│   │       └── PracticeForm.java            # Page de Formulario para indicar acciones
│   ├── steps/
│   │   ├── Hooks.java                       # Configuración previa y post ejecución (@Before, @After)
│   │   └── StepsPracticeForm.java           # Definición de Steps del feature
├── test/
│   ├── java/
│   │   └── runner/
│   │       └── TestRunner.java              # Clase para correr las pruebas (Cucumber/JUnit)
│   └── resources/
│       └── assets/
│           └── seguros_bolivar_logo.png     # Imagen para cargar en el formulario
│       └── features/
│           └── FeaturePracticeForm.feature  # Diseño y creación de casos de prueba en lenguaje Gherkin
```

## 🚀 Características implementadas

- Llenado de todos los campos del formulario.
- Envío del formulario con campos requeridos únicamente.
- Validación de colores de bordes para campos válidos/erróneos.
- Validación del modal de confirmación post-envío.
- Pruebas con email inválido, móvil fuera de límites y selección múltiple de hobbies/género y subjects.

## 🔧 Tecnologías usadas

- Java 11+
- Gradle
- Selenium WebDriver
- JUnit
- Page Object Model (POM)
- Cucumber
- Gherkin

## 📝 Cómo ejecutar

1. Clona el repositorio:

   ```bash
   git clone https://github.com/Juanhernandez1424/challenge-formulario-demoqa.git
   ```

2. Navega al proyecto y compílalo:

   ```bash
   cd automatizacion-formulario-demoqa
   ./gradle clean build
   ```

3. Ejecuta las pruebas:

   ```bash
   gradle test
   ```
   También puedes ejecutar las pruebas desde el directorio src/test/java/runner/Testrunner, haciendo clic en el ícono de “play” que aparece a la izquierda de la clase.

## ✅ Casos de prueba destacados

| Método                               | Descripción                                    |
|--------------------------------------|------------------------------------------------|
| `completeFormAllFields()`            | Llena y envía todos los campos del formulario. |
| `completeRequiredFields()`           | Envía solo los campos requeridos.              |
| `checkSentFields()`                  | Revisión de campos enviados en el formulario.  |
| `sendInvalidEmail()`                 | Intenta enviar un email con formato inválido.  |
| `sendLimitLessField()`               | Prueba un número móvil muy corto.              |
| `sendLimitGreaterField()`            | Prueba un número móvil muy largo.              |
| `selectThreeHobbiesOneGender()`      | Selección múltiple de hobbies y género.        |
| `multipleSelectionOptionsSubjects()` | Selección múltiple de subjects.                |


## 📸 Evidencias

Se capturan screenshots en cada validación importante para facilitar el análisis de resultados.

## 📊 Reportería de Cucumber
Los reportes se generan automáticamente al ejecutar las pruebas en dos formatos: HTML en target/cucumber-reports.html y JSON en reports/cucumber-report.json.

## 📕 Documentación
En la carpeta [documentation](../demoqa/documentation) se encuentran la documentación de los casos de pruebas, estrategía de pruebas y resultados esperados vs reales.

## 🧪 Requisitos

- Java 11 o superior
- Gradle
- Navegador Chrome
- WebDriver compatible con el navegador instalado
- Cucumber instalado como extensión o plugin en el entorno de desarrollo

## 📄 Licencia

Este proyecto es de libre uso con fines educativos y de prueba.
