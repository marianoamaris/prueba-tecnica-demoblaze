# Prueba técnica QA Automation: Demoblaze

[![Pruebas automatizadas](https://github.com/marianoamaris/prueba-tecnica-demoblaze/actions/workflows/pruebas.yml/badge.svg)](https://github.com/marianoamaris/prueba-tecnica-demoblaze/actions/workflows/pruebas.yml)

| Carpeta | Ejercicio | Herramienta |
|---|---|---|
| [`ejercicio1-e2e-serenity`](ejercicio1-e2e-serenity) | E2E del flujo de compra en https://www.demoblaze.com/ | Serenity BDD + Screenplay + Cucumber |
| [`ejercicio2-api-karate`](ejercicio2-api-karate) | Pruebas de los servicios REST `signup` y `login` | Karate |
| [`reportes`](reportes) | Reportes y evidencias de la ejecución entregada | — |

Cada ejercicio tiene su propio `readme.txt` (pasos de ejecución) y `conclusiones.txt` (hallazgos).

## Ejecución rápida

Requisitos: Java 17+, Maven 3.8+ y Google Chrome (solo para el ejercicio 1).

```bash
./ejercicio1-e2e-serenity/ejecutar.sh          # o: ejecutar.sh headless  (Windows: ejecutar.bat)
./ejercicio2-api-karate/ejecutar.sh            # o: ejecutar.sh @signup
```

GitHub Actions también ejecuta los dos ejercicios en cada push ([ver ejecuciones](https://github.com/marianoamaris/prueba-tecnica-demoblaze/actions)). Los reportes de cada ejecución se pueden descargar como artefactos.
