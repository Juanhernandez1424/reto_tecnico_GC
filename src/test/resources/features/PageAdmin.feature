@EjecucionCompleta
@CasosAutomatizadosGodoyCordobaADMIN
Feature: Casos automatizados para GodoyCordoba ADMIN
  1. Crear sectores
  2. Crear temas
  3. Crear Subtemas
  4. Crear Preguntas

  Background: Abrir página testqa@godoycordoba.com ADMIN
    Given Abrir pagina GodoyCordoba Admin

#1
@CrearSectores
Scenario: Crear 3 sectores
  When El usuario ingresa el usuario administrador
  And El usuario ingresa el módulo de Sector
  Then El usuario crear 3 diferentes sectores

@CrearTemas
Scenario: Crear 3 temas
  When El usuario ingresa el usuario administrador
  And El usuario ingresa el módulo de Temas
  Then El usuario crear 3 diferentes temas

@CrearSubtemas
Scenario: Crear 3 subtemas
  When El usuario ingresa el usuario administrador
  And El usuario ingresa el módulo de Subtemas
  Then El usuario crear 3 diferentes subtemas

@CrearPreguntas
Scenario: Crear 3 preguntas
  When El usuario ingresa el usuario administrador
  And El usuario ingresa el módulo de Preguntas
  Then El usuario crear 3 diferentes preguntas