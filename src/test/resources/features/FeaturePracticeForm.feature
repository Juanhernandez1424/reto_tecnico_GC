@PracticeForm
Feature: Casos automatizados para demoqa - Practice Form
  1. Completar el formulario con todos los campos
  2. Validar que no permita enviar el formulario con campos obligatorios vacíos
  3. Validar el límite de caracteres del campo Mobile
  4. Realizar validación de correo del campo Email
  5. Realizar combinación de selección de opciones
  6. Seleccionar varias opciones en el campo Subjects

Background: Abrir página de demoqa - practice form
  Given Abrir pagina demo qa

#1
@CompleteAllFieldsForm
Scenario: Realizar envío del formulario con todos los campos
  When Completar todos los campos del formulario
  Then Verificar informacion de envio del formulario

#2
@SentFormNoRequiredFields
Scenario: Realizar envío de formulario sin campos obligatorios
  When  Enviar formulario y verificar que no permita enviar
  And Completar campos obligatorios
  Then Validar envio de formulario con campo obligatorios

#3
@ValidateMobileFieldLimit
Scenario: Validar límite del campo mobile
  When Enviar cantidad de caracteres menor al limite del campo
  Then Enviar cantidad de caracteres mayores al limite del campo
  And Enviar cantidad exacta de caracteres del limite del campo

#4
@ValidateEmailField
Scenario: Validar correo incorrecto en el campo de email
  When Enviar correo incorrecto
  Then Enviar correo correcto

#5
@CombinationOfOptions
Scenario: Combinar opciones de seleccion
  When Seleccionar dos hobbies con un genero
  Then Seleccionar tres hobbies con un genero
  And Intentar hacer selección de dos generos

#6
@MultipleSelectionOfSubjects
Scenario: Seleccionar varias opciones en el campo Subjects
  When Seleccionar varias opciones en campo subjects
  Then Eliminar algunas opciones del campo Subjects
