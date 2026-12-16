# Prueba técnica QA Automation: Demoblaze

| Carpeta | Ejercicio | Herramienta |
|---|---|---|
| [`ejercicio1-e2e-serenity`](ejercicio1-e2e-serenity) | E2E del flujo de compra en https://www.demoblaze.com/ | Serenity BDD + Screenplay + Cucumber |
| [`ejercicio2-api-karate`](ejercicio2-api-karate) | Pruebas de los servicios REST `signup` y `login` | Karate |
| [`reportes`](reportes) | Reportes y evidencias de la ejecución entregada | — |

Cada ejercicio tiene su propio `readme.txt` (pasos de ejecución) y `conclusiones.txt` (hallazgos).

## Ejecución rápida

Requisitos: Java 17+, Maven 3.8+ y Google Chrome (solo para el ejercicio 1).

```bash
cd ejercicio1-e2e-serenity && mvn clean verify     # reporte: target/site/serenity/index.html
cd ejercicio2-api-karate   && mvn clean test       # reporte: target/karate-reports/karate-summary.html
```
