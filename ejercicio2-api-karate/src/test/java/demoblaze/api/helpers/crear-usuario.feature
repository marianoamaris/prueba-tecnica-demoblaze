@ignore
Feature: Helper - crea un usuario nuevo y lo devuelve

  Scenario:
    * url baseUrl
    * def usuarioCreado = nuevoUsuario()
    * def passwordPlano = 'Clave123*'
    * def passwordCreado = toBase64(passwordPlano)
    Given path 'signup'
    And request { username: '#(usuarioCreado)', password: '#(passwordCreado)' }
    When method post
    Then status 200
    * def cuerpo = response.trim()
    And match cuerpo == '""'
