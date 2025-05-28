# Formulario de Pruebas Automatizadas - DemoQA

Este proyecto automatiza el llenado y validación del formulario en el sitio [DemoQA - Practice Form](https://demoqa.com/automation-practice-form) usando **Selenium WebDriver** con Java.

## 📦 Estructura del Proyecto

```
automatizacion/
├── locators/
│   └── LocatorsPracticeForm.java       # Localizadores de la página
├── pages/
│   ├── BasePage.java                   # Clase base común con funciones reutilizables
│   └── practice_form/
│       └── PracticeForm.java           # Clase principal para interactuar con el formulario
└── resources/
    └── assets/
        └── seguros_bolivar_logo.png   # Imagen utilizada en la prueba
```

## 🚀 Características implementadas

- Llenado de todos los campos del formulario.
- Envío del formulario con campos requeridos únicamente.
- Validación de colores de bordes para campos válidos/erróneos.
- Validación del modal de confirmación post-envío.
- Pruebas con email inválido, móvil fuera de límites y selección múltiple de hobbies/género.

## 🔧 Tecnologías usadas

- Java 11+
- Gradle
- Selenium WebDriver
- JUnit
- Page Object Model (POM)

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

## ✅ Casos de prueba destacados

| Método                          | Descripción                                    |
| ------------------------------- | ---------------------------------------------- |
| `completeFormAllFields()`       | Llena y envía todos los campos del formulario. |
| `completeRequiredFields()`      | Envía solo los campos requeridos.              |
| `sendInvalidEmail()`            | Intenta enviar un email con formato inválido.  |
| `sendLimitLessField()`          | Prueba un número móvil muy corto.              |
| `sendLimitGreaterField()`       | Prueba un número móvil muy largo.              |
| `selectThreeHobbiesOneGender()` | Selección múltiple de hobbies y género.        |

## 📸 Evidencias

Se capturan screenshots en cada validación importante para facilitar el análisis de resultados.

## 📊 Reportería de Cucumber
Los reportes se generan automáticamente al ejecutar las pruebas en dos formatos: HTML en target/cucumber-reports.html y JSON en reports/cucumber-report.json.
## 🧪 Requisitos

- Java 11 o superior
- Gradle
- Navegador Chrome
- WebDriver compatible con el navegador instalado

## 📄 Licencia

Este proyecto es de libre uso con fines educativos y de prueba.
