EJERCICIO 1 - PRUEBAS E2E DEL FLUJO DE COMPRA EN DEMOBLAZE
==========================================================

Repositorio: https://github.com/marianoamaris/prueba-tecnica-demoblaze

Herramientas: Java 17, Maven, Serenity BDD 5.4.3 (patrón Screenplay), Cucumber 8 (Gherkin en
español), JUnit Platform y Selenium. Selenium Manager descarga solo el ChromeDriver.


1. QUÉ SE PRUEBA
----------------
a) Camino feliz (lo que pide el enunciado)
   features/compra/compra_productos.feature  -  tags @compra @e2e @camino-feliz
     1. Abrir https://www.demoblaze.com/
     2. Agregar dos productos al carrito (Samsung galaxy s6 y Nokia lumia 1520)
     3. Visualizar el carrito y validar productos, precios y total
     4. Completar el formulario de compra (Place Order)
     5. Finalizar la compra (Purchase) y validar el comprobante (mensaje, monto, tarjeta, nombre)

b) Casos negativos (extra)
   features/compra/validaciones_formulario.feature  -  tag @validaciones
     - @negativo @campos-obligatorios: no se permite comprar sin nombre ni tarjeta, sin nombre o
       sin tarjeta. Se valida la alerta "Please fill out Name and Creditcard." y que no se genere
       la orden. (3 casos, todos PASAN)
     - @defecto: dos escenarios que validan el comportamiento ESPERADO y hoy FALLAN A PROPÓSITO,
       porque demoblaze tiene esos defectos:
         * No se debería permitir comprar con una tarjeta "abc", mes "99" y año "texto".
         * El comprobante debería mostrar la fecha de hoy (muestra el mes anterior).
       Están excluidos de la ejecución por defecto para que el build no falle por defectos
       conocidos de la aplicación. Se ejecutan con la opción "defectos" o "todos" (sección 3).

   Resumen:
     Suite                         Casos   Resultado esperado
     ---------------------------   -----   ------------------------------
     Por defecto (sin defectos)      4     4 pasan
     Solo defectos                   2     2 fallan (defectos de demoblaze)
     Todos                           6     4 pasan, 2 fallan


2. REQUISITOS PREVIOS
---------------------
  - Java JDK 17 o superior          ->  java -version
  - Maven 3.8 o superior            ->  mvn -v
  - Google Chrome instalado (cualquier versión reciente)
  - Conexión a internet

  macOS:    brew install openjdk@17 maven
  Windows:  instalar Temurin JDK 17 (https://adoptium.net) y Maven (https://maven.apache.org), y
            agregar JAVA_HOME y la carpeta bin de Maven al PATH.
  Linux:    sudo apt install openjdk-17-jdk maven


3. EJECUCIÓN
------------
  a) Clonar el repositorio y entrar a la carpeta del ejercicio:
       git clone https://github.com/marianoamaris/prueba-tecnica-demoblaze.git
       cd prueba-tecnica-demoblaze/ejercicio1-e2e-serenity

  b) Con el script incluido (recomendado):

       macOS / Linux                         Windows                          Qué ejecuta
       -----------------------------------   ------------------------------   -----------------------------
       ./ejecutar.sh                         ejecutar.bat                     Suite por defecto, navegador visible
       ./ejecutar.sh headless                ejecutar.bat headless            Suite por defecto, sin interfaz
       ./ejecutar.sh headless defectos       ejecutar.bat headless defectos   Solo los @defecto (fallan)
       ./ejecutar.sh headless todos          ejecutar.bat headless todos      Todo (4 pasan, 2 fallan)
       ./ejecutar.sh headless @camino-feliz  ejecutar.bat headless @camino-feliz   Cualquier tag de Cucumber

     Al terminar, el script muestra la ruta del reporte y si el resultado fue EXITOSO o CON FALLOS.

  c) O directamente con Maven:
       mvn clean verify                                          (suite por defecto)
       mvn clean verify -Dheadless.mode=true                     (sin interfaz)
       mvn clean verify -Dcucumber.filter.tags="@defecto"        (solo defectos)
       mvn clean verify -Dcucumber.filter.tags="@compra or @validaciones"   (todo)

  d) Integración continua (GitHub Actions)
     El workflow .github/workflows/pruebas.yml se ejecuta en cada push:
       - "Ejercicio 1 - E2E compra": suite por defecto. Tiene que pasar.
       - "Ejercicio 1 - Defectos conocidos": escenarios @defecto. Está marcado con
         continue-on-error, así que aparece fallido (para que se vea el defecto) sin tumbar el
         pipeline.
     Los reportes de cada ejecución se descargan como artefactos: "reporte-serenity" y
     "reporte-serenity-defectos".
     https://github.com/marianoamaris/prueba-tecnica-demoblaze/actions


4. REPORTES
-----------
  - Reporte de la ejecución local:  target/site/serenity/index.html
  - Resumen en texto:               target/site/serenity/summary.txt
  - Reporte de la ejecución entregada (suite "todos", con capturas de cada paso):
        ../reportes/ejercicio1-serenity/index.html
        ../reportes/ejercicio1-serenity/ejecucion-consola.log

  El reporte incluye una captura de pantalla por paso, los productos y precios leídos del carrito,
  el comprobante de la compra y, en el escenario de la fecha, la fecha esperada y la mostrada.


5. ESTRUCTURA DEL PROYECTO
--------------------------
  ejecutar.sh / ejecutar.bat                   Scripts de ejecución
  src/test/resources/
    features/compra/compra_productos.feature        Camino feliz
    features/compra/validaciones_formulario.feature Casos negativos y defectos
    serenity.conf                                   Navegador, timeouts, headless, URL base
    junit-platform.properties                       Filtro por defecto: not @defecto
  src/test/java/com/demoblaze/e2e/
    runners/          CucumberTestSuite (punto de entrada)
    stepdefinitions/  CompraStepDefinitions, ValidacionesStepDefinitions
    tasks/            AbrirTienda, AgregarAlCarrito, IrAlCarrito, CompletarFormularioDeCompra,
                      FinalizarCompra, IntentarFinalizarCompra
    interactions/     AceptarAlerta (alert nativo de JS), EsperarFilasDelCarrito (carga AJAX)
    questions/        ProductosEnCarrito, TotalDelCarrito, Comprobante, CompraCompletada
    userinterface/    Localizadores (Targets) de cada página o modal
    models/           DatosCompra, Precio


6. DATOS DE PRUEBA
------------------
  Los productos y los datos del formulario están en los archivos .feature, así que se cambian sin
  tocar el código. Los precios NO están quemados: se leen en la página de cada producto y luego se
  comparan con el carrito y con el comprobante.
