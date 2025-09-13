@EjecucionCompleta
@CasosAutomatizadosGodoyCordoba
Feature: Casos automatizados para GodoyCordoba
  1. Ingresar con usuario inexistente, si falla crear usuario nuevo
  2. Crear evaluaciones con diferentes respuestas
  3. Descargar resultados PDF de cada evaluación

Background: Abrir página testqa@godoycordoba.com
  Given Abrir pagina GodoyCordoba

#1
@IngresarConUsuarioInexistente
Scenario: Ingresar con usuario inexistente y crear usuario nuevo
  When El usuario ingresa un usuario inexistente
  Then El usuario registra un nuevo usuario
  And El usuario ingresa un usuario nuevo