# Prueba técnica QA Automation: Demoblaze

[![Pruebas automatizadas](https://github.com/marianoamaris/prueba-tecnica-demoblaze/actions/workflows/pruebas.yml/badge.svg)](https://github.com/marianoamaris/prueba-tecnica-demoblaze/actions/workflows/pruebas.yml)

Pruebas automatizadas sobre https://www.demoblaze.com/: un flujo E2E de compra (UI) y los servicios REST de registro e inicio de sesión (API).

| Carpeta | Ejercicio | Herramienta | Resultado |
|---|---|---|---|
| [`ejercicio1-e2e-serenity`](ejercicio1-e2e-serenity) | E2E del flujo de compra, más casos negativos | Serenity BDD + Screenplay + Cucumber | 4/4 pasan (+2 `@defecto` que fallan a propósito) |
| [`ejercicio2-api-karate`](ejercicio2-api-karate) | Servicios REST `signup` y `login` | Karate | 7/7 pasan |
| [`reportes`](reportes) | Reportes y evidencias de la ejecución entregada | — | — |

Cada ejercicio tiene su `readme.txt` (pasos de ejecución) y su `conclusiones.txt` (hallazgos).

## Ejecución rápida

Requisitos: Java 17+, Maven 3.8+ y Google Chrome (solo para el ejercicio 1).

```bash
git clone https://github.com/marianoamaris/prueba-tecnica-demoblaze.git
cd prueba-tecnica-demoblaze

# Ejercicio 1 - E2E (Windows: ejecutar.bat con los mismos argumentos)
./ejercicio1-e2e-serenity/ejecutar.sh                    # navegador visible, sin defectos conocidos
./ejercicio1-e2e-serenity/ejecutar.sh headless           # sin interfaz
./ejercicio1-e2e-serenity/ejecutar.sh headless defectos  # solo los @defecto (fallan)
./ejercicio1-e2e-serenity/ejecutar.sh headless todos     # todo

# Ejercicio 2 - API
./ejercicio2-api-karate/ejecutar.sh                      # todos los casos
./ejercicio2-api-karate/ejecutar.sh @signup              # solo un tag
```

## Cobertura

**Ejercicio 1: flujo de compra**
- Camino feliz: agregar 2 productos, ver el carrito (productos, precios y total), llenar el formulario, finalizar la compra y validar el comprobante.
- Campos obligatorios: sin nombre, sin tarjeta o sin ninguno de los dos, la compra se rechaza.
- `@defecto`: tarjeta inválida aceptada y fecha del comprobante con el mes errado. Estos escenarios validan el comportamiento esperado, así que fallan mientras el defecto exista.

**Ejercicio 2: API**
- Signup: usuario nuevo y usuario existente.
- Login: credenciales correctas, password incorrecto, usuario inexistente, usuario y password incorrectos, y password sin Base64.

## Hallazgos principales

| # | Hallazgo | Dónde |
|---|---|---|
| 1 | La fecha del comprobante muestra el mes anterior (`16/11` en vez de `16/12`) | UI |
| 2 | El formulario de pago acepta tarjeta `abc`, mes `99` y año `texto` | UI |
| 3 | La API responde **HTTP 200 en todos los casos**, incluso en los errores | API |
| 4 | El token de sesión es predecible: `base64(usuario + número)` | API |
| 5 | El login permite saber qué usuarios existen (mensajes distintos para usuario inexistente y password incorrecto) | API |
| 6 | Las respuestas exitosas dicen ser `application/json`, pero el cuerpo es texto | API |

El detalle está en cada `conclusiones.txt`.

## Integración continua

GitHub Actions ([`pruebas.yml`](.github/workflows/pruebas.yml)) ejecuta en cada push:

| Job | Qué ejecuta | Esperado |
|---|---|---|
| Ejercicio 1 - E2E compra | Camino feliz + campos obligatorios | ✅ |
| Ejercicio 1 - Defectos conocidos | Escenarios `@defecto` (`continue-on-error`) | ❌ a propósito, sin tumbar el pipeline |
| Ejercicio 2 - API | Los 7 casos de Karate | ✅ |

Los reportes de cada ejecución se descargan como artefactos desde la [pestaña Actions](https://github.com/marianoamaris/prueba-tecnica-demoblaze/actions).
