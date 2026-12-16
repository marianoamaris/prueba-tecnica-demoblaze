EJERCICIO 2 - PRUEBAS DE LOS SERVICIOS REST SIGNUP Y LOGIN DE DEMOBLAZE
=======================================================================

Repositorio: https://github.com/marianoamaris/prueba-tecnica-demoblaze

Herramientas: Java 17, Maven y Karate 1.5.2 (karate-junit5).


1. QUÉ SE PRUEBA
----------------
Servicios:
  - Signup:  POST https://api.demoblaze.com/signup
  - Login:   POST https://api.demoblaze.com/login

Entrada de ambos servicios (Content-Type: application/json):
  { "username": "<usuario>", "password": "<password codificado en Base64>" }

Casos automatizados (7 en total, todos pasan):

  #  Caso del enunciado                    Variante                               Tag
  -  ------------------------------------  -------------------------------------  -----------------
  1  Crear un nuevo usuario                -                                      @signup-nuevo
  2  Intentar crear un usuario existente   -                                      @signup-existente
  3  Usuario y password correctos          -                                      @login-correcto
  4  Usuario y password incorrectos        password incorrecto                    @login-incorrecto
  5  Usuario y password incorrectos        usuario inexistente                    @login-incorrecto
  6  Usuario y password incorrectos        usuario y password incorrectos         @login-incorrecto
  7  Usuario y password incorrectos        password correcto pero sin Base64      @login-incorrecto

  Tags de grupo: @signup (casos 1-2) y @login (casos 3-7).


2. REQUISITOS PREVIOS
---------------------
  - Java JDK 17 o superior          ->  java -version
  - Maven 3.8 o superior            ->  mvn -v
  - Conexión a internet

  macOS:    brew install openjdk@17 maven
  Windows:  instalar Temurin JDK 17 (https://adoptium.net) y Maven (https://maven.apache.org), y
            agregar JAVA_HOME y la carpeta bin de Maven al PATH.
  Linux:    sudo apt install openjdk-17-jdk maven


3. EJECUCIÓN
------------
  a) Clonar el repositorio y entrar a la carpeta del ejercicio:
       git clone https://github.com/marianoamaris/prueba-tecnica-demoblaze.git
       cd prueba-tecnica-demoblaze/ejercicio2-api-karate

  b) Con el script incluido (recomendado):

       macOS / Linux             Windows                   Qué ejecuta
       -----------------------   -----------------------   ---------------------------
       ./ejecutar.sh             ejecutar.bat              Los 7 casos
       ./ejecutar.sh @signup     ejecutar.bat @signup      Solo signup
       ./ejecutar.sh @login      ejecutar.bat @login       Solo login
       ./ejecutar.sh @login-incorrecto                     Cualquier tag del punto 1

     Al terminar, el script muestra la ruta del reporte y de las evidencias, y si el resultado fue
     EXITOSO o CON FALLOS.

  c) O directamente con Maven:
       mvn clean test
       mvn clean test -Dkarate.options="--tags @signup"
       mvn clean test -DbaseUrl=https://otro-host        (apuntar a otro ambiente)

  d) Integración continua (GitHub Actions)
     El workflow .github/workflows/pruebas.yml ejecuta los 7 casos en cada push (job
     "Ejercicio 2 - API signup/login"). El reporte y las evidencias se descargan como artefacto
     "reporte-karate".
     https://github.com/marianoamaris/prueba-tecnica-demoblaze/actions

  Cada ejecución crea un usuario nuevo (qa_karate_<timestamp>_<aleatorio>), así que las pruebas
  se pueden repetir cuantas veces se quiera sin limpiar datos.


4. REPORTES Y EVIDENCIAS
------------------------
  - Reporte HTML de Karate (request y response de cada paso):
        target/karate-reports/karate-summary.html
  - Entradas y salidas capturadas de cada caso (un JSON por caso, con caso, endpoint, entrada,
    status y salida):
        target/evidencias/01-signup-usuario-nuevo.json ... 07-login-password-sin-base64.json
  - Copia de la ejecución entregada:
        ../reportes/ejercicio2-karate/karate-reports/karate-summary.html
        ../reportes/ejercicio2-karate/evidencias/
        ../reportes/ejercicio2-karate/ejecucion-consola.log

  La tabla con las salidas de cada caso y su análisis está en conclusiones.txt.


5. ESTRUCTURA DEL PROYECTO
--------------------------
  ejecutar.sh / ejecutar.bat                        Scripts de ejecución
  src/test/java/
    karate-config.js                                URL base, función Base64 y generador de usuarios
    logback-test.xml                                Nivel de log
    demoblaze/api/DemoblazeApiTest.java             Runner JUnit 5
    demoblaze/api/signup.feature                    Casos de signup
    demoblaze/api/login.feature                     Casos de login (Scenario Outline para los incorrectos)
    demoblaze/api/helpers/crear-usuario.feature     Precondición: crea el usuario para el login (@ignore)
