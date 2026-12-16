@signup
Feature: Servicio de registro (signup) de Demoblaze
  POST https://api.demoblaze.com/signup
  Entrada: JSON { "username": <texto>, "password": <password en Base64> }

  Background:
    * url baseUrl
    * def usuario = nuevoUsuario()
    * def password = toBase64('Clave123*')
    * def entrada = { username: '#(usuario)', password: '#(password)' }

  @signup-nuevo
  Scenario: Crear un nuevo usuario
    Given path 'signup'
    And request entrada
    When method post
    Then status 200
    * def cuerpo = response.trim()
    And match cuerpo == '""'
    * karate.write({ caso: 'Signup - usuario nuevo', endpoint: 'POST /signup', entrada: entrada, status: responseStatus, salida: response }, 'evidencias/01-signup-usuario-nuevo.json')

  @signup-existente
  Scenario: Intentar crear un usuario ya existente
    # Precondición: el usuario se registra una primera vez
    Given path 'signup'
    And request entrada
    When method post
    Then status 200
    * def cuerpo = response.trim()
    And match cuerpo == '""'

    # Segundo registro con el mismo username
    Given path 'signup'
    And request entrada
    When method post
    Then status 200
    And match response == { errorMessage: 'This user already exist.' }
    * karate.write({ caso: 'Signup - usuario existente', endpoint: 'POST /signup', entrada: entrada, status: responseStatus, salida: response }, 'evidencias/02-signup-usuario-existente.json')
