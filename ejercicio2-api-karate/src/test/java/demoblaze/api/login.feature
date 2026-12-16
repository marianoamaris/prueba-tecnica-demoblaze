@login
Feature: Servicio de autenticación (login) de Demoblaze
  POST https://api.demoblaze.com/login
  Entrada: JSON { "username": <texto>, "password": <password en Base64> }

  Background:
    * url baseUrl
    # Se crea (una sola vez por feature) un usuario válido para las pruebas de login
    * def creado = callonce read('classpath:demoblaze/api/helpers/crear-usuario.feature')
    * def usuarioCreado = creado.usuarioCreado
    * def passwordCreado = creado.passwordCreado

  @login-correcto
  Scenario: Usuario y password correctos
    * def entrada = { username: '#(usuarioCreado)', password: '#(passwordCreado)' }
    Given path 'login'
    And request entrada
    When method post
    Then status 200
    * def cuerpo = response.trim()
    And match cuerpo == '#regex "Auth_token: \\S+"'
    * def token = cuerpo.replace(/"/g, '').replace('Auth_token: ', '')
    * karate.log('Token recibido:', token)
    * karate.write({ caso: 'Login - credenciales correctas', endpoint: 'POST /login', entrada: entrada, status: responseStatus, salida: response }, 'evidencias/03-login-correcto.json')

  @login-incorrecto
  Scenario Outline: Usuario y password incorrectos - <caso>
    * def user = tipoUsuario == 'existente' ? usuarioCreado : 'no_existe_' + usuarioCreado
    * def pass = tipoPassword == 'correcto' ? passwordCreado : tipoPassword == 'plano' ? 'Clave123*' : toBase64('OtraClave999')
    * def entrada = { username: '#(user)', password: '#(pass)' }
    Given path 'login'
    And request entrada
    When method post
    Then status 200
    And match response == { errorMessage: '<mensaje>' }
    * karate.write({ caso: 'Login - <caso>', endpoint: 'POST /login', entrada: entrada, status: responseStatus, salida: response }, 'evidencias/<archivo>.json')

    Examples:
      | caso                              | tipoUsuario | tipoPassword | mensaje              | archivo                               |
      | password incorrecto               | existente   | incorrecto   | Wrong password.      | 04-login-password-incorrecto          |
      | usuario inexistente               | inexistente | correcto     | User does not exist. | 05-login-usuario-inexistente          |
      | usuario y password incorrectos    | inexistente | incorrecto   | User does not exist. | 06-login-usuario-y-password-incorrectos |
      | password correcto sin Base64      | existente   | plano        | Wrong password.      | 07-login-password-sin-base64          |
