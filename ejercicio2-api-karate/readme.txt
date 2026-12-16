EJERCICIO 2 - PRUEBAS DE LOS SERVICIOS REST SIGNUP Y LOGIN DE DEMOBLAZE
=======================================================================

Herramientas: Java 17, Maven, Karate 1.5.2 (karate-junit5).

Servicios probados:
  - Signup:  POST https://api.demoblaze.com/signup
  - Login:   POST https://api.demoblaze.com/login

Entrada de ambos servicios (Content-Type: application/json):
  { "username": "<usuario>", "password": "<password codificado en Base64>" }

Casos automatizados:
  signup.feature
    1. Crear un nuevo usuario                        (@signup-nuevo)
    2. Intentar crear un usuario ya existente        (@signup-existente)
  login.feature
    3. Usuario y password correctos                  (@login-correcto)
    4. Usuario y password incorrectos                (@login-incorrecto), 4 variantes:
         - password incorrecto
         - usuario inexistente
         - usuario y password incorrectos
         - password correcto pero enviado sin codificar en Base64


1. REQUISITOS PREVIOS
---------------------
  - Java JDK 17 o superior          ->  java -version
  - Maven 3.8 o superior            ->  mvn -v
  - Conexión a internet


2. EJECUCIÓN
------------
  a) Clonar el repositorio y entrar a la carpeta del ejercicio:
       git clone https://github.com/marianoamaris/prueba-tecnica-demoblaze.git
       cd prueba-tecnica-demoblaze/ejercicio2-api-karate

  b) OPCIÓN RÁPIDA - con el script incluido:
       macOS / Linux:   ./ejecutar.sh             (todos los casos)
                        ./ejecutar.sh @signup     (solo un tag)
       Windows:         ejecutar.bat
                        ejecutar.bat @login

     O directamente con Maven, todos los casos:
       mvn clean test

  c) Ejecutar solo un grupo de casos por tag:
       mvn clean test -Dkarate.options="--tags @signup"
       mvn clean test -Dkarate.options="--tags @login"

  d) (Opcional) Apuntar a otro ambiente:
       mvn clean test -DbaseUrl=https://otro-host

  Cada ejecución crea un usuario nuevo (qa_karate_<timestamp>_<aleatorio>), así que las pruebas
  se pueden repetir las veces que se quiera sin limpiar datos.


  e) Integración continua: el workflow .github/workflows/pruebas.yml ejecuta estos casos en
     GitHub Actions en cada push. El reporte y las evidencias quedan como artefacto
     "reporte-karate".


3. REPORTES Y EVIDENCIAS
------------------------
  - Reporte HTML de Karate (request/response de cada paso):
        target/karate-reports/karate-summary.html
  - Entradas y salidas capturadas de cada caso (un JSON por caso):
        target/evidencias/*.json
  - Copia del reporte y de las evidencias de la ejecución entregada:
        ../reportes/ejercicio2-karate/


4. ESTRUCTURA DEL PROYECTO
--------------------------
  src/test/java/
    karate-config.js                         URL base, función Base64 y generador de usuarios
    demoblaze/api/DemoblazeApiTest.java      Runner JUnit 5
    demoblaze/api/signup.feature             Casos de signup
    demoblaze/api/login.feature              Casos de login
    demoblaze/api/helpers/crear-usuario.feature   Precondición: crea el usuario para login
