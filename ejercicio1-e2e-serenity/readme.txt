EJERCICIO 1 - PRUEBA E2E DEL FLUJO DE COMPRA EN DEMOBLAZE
=========================================================

Herramientas: Java 17, Maven, Serenity BDD 5.4.3 (patrón Screenplay), Cucumber 8 (Gherkin en
español), JUnit Platform, Selenium/ChromeDriver (lo descarga automáticamente Selenium Manager).

Flujo automatizado (src/test/resources/features/compra/compra_productos.feature):
  1. Abrir https://www.demoblaze.com/
  2. Agregar dos productos al carrito (Samsung galaxy s6 y Nokia lumia 1520)
  3. Visualizar el carrito y validar productos, precios y total
  4. Completar el formulario de compra (Place Order)
  5. Finalizar la compra (Purchase) y validar el comprobante


1. REQUISITOS PREVIOS
---------------------
  - Java JDK 17 o superior          ->  java -version
  - Maven 3.8 o superior            ->  mvn -v
  - Google Chrome instalado (cualquier versión reciente)
  - Conexión a internet

  En macOS se pueden instalar con:  brew install openjdk@17 maven
  En Windows: instalar Temurin JDK 17 (https://adoptium.net) y Maven (https://maven.apache.org),
  y agregar JAVA_HOME y MAVEN_HOME/bin al PATH.


2. EJECUCIÓN
------------
  a) Clonar el repositorio y entrar a la carpeta del ejercicio:
       git clone https://github.com/marianoamaris/prueba-tecnica-demoblaze.git
       cd prueba-tecnica-demoblaze/ejercicio1-e2e-serenity

  b) OPCIÓN RÁPIDA - con el script incluido:
       macOS / Linux:   ./ejecutar.sh             (navegador visible)
                        ./ejecutar.sh headless    (sin interfaz)
       Windows:         ejecutar.bat
                        ejecutar.bat headless

  c) O directamente con Maven (con navegador visible):
       mvn clean verify

     Sin interfaz gráfica (headless):
       mvn clean verify -Dheadless.mode=true

     Solo los escenarios con un tag específico:
       mvn clean verify -Dcucumber.filter.tags="@compra"


  d) Integración continua: el workflow .github/workflows/pruebas.yml ejecuta esta prueba en
     GitHub Actions en cada push. El reporte queda como artefacto "reporte-serenity".


3. REPORTES
-----------
  - Reporte generado por la ejecución:   target/site/serenity/index.html
  - Resumen en texto:                    target/site/serenity/summary.txt
  - Copia del reporte de la ejecución entregada (evidencia):  ../reportes/ejercicio1-serenity/index.html

  El reporte muestra cada paso del escenario con su captura de pantalla, los productos leídos del
  carrito y el comprobante de la compra.


4. ESTRUCTURA DEL PROYECTO
--------------------------
  src/test/resources/
    features/compra/compra_productos.feature   Escenario en Gherkin
    serenity.conf                              Navegador, timeouts, headless, URL base
  src/test/java/com/demoblaze/e2e/
    runners/          CucumberTestSuite (punto de entrada)
    stepdefinitions/  Traducción de los pasos Gherkin a acciones del actor
    tasks/            Tareas de negocio: AbrirTienda, AgregarAlCarrito, IrAlCarrito,
                      CompletarFormularioDeCompra, FinalizarCompra
    interactions/     AceptarAlerta (alert nativo de JS), EsperarFilasDelCarrito (carga AJAX)
    questions/        ProductosEnCarrito, TotalDelCarrito, Comprobante
    userinterface/    Localizadores (Targets) de cada página/modal
    models/           DatosCompra, Precio


5. DATOS DE PRUEBA
------------------
  Los productos y los datos del formulario están en el .feature, por lo que se pueden cambiar
  sin tocar el código. Los precios NO están quemados: se leen en la página de cada producto y
  luego se comparan contra el carrito y el comprobante.
