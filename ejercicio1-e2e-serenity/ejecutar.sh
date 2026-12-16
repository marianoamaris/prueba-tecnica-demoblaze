#!/usr/bin/env bash
# Ejecuta las pruebas E2E de demoblaze y genera el reporte de Serenity.
#
#   ./ejecutar.sh [headless] [suite]
#
#   headless   sin interfaz gráfica (servidores / CI). Si se omite, se ve el navegador.
#   suite      (opcional) qué escenarios ejecutar:
#                (vacío)    camino feliz + validaciones (sin defectos conocidos)  [por defecto]
#                defectos   solo los escenarios @defecto (hoy FALLAN a propósito)
#                todos      todo, incluidos los defectos
#                @tag       cualquier expresión de tags de Cucumber, p. ej. "@camino-feliz"
#
# Ejemplos:  ./ejecutar.sh            ./ejecutar.sh headless            ./ejecutar.sh headless todos
set -uo pipefail
cd "$(dirname "$0")"

command -v java >/dev/null || { echo "ERROR: Java no está instalado o no está en el PATH (se requiere JDK 17+)"; exit 1; }
command -v mvn  >/dev/null || { echo "ERROR: Maven no está instalado o no está en el PATH"; exit 1; }

HEADLESS=false
TAGS="not @defecto"
for arg in "$@"; do
  case "$arg" in
    headless) HEADLESS=true ;;
    defectos) TAGS="@defecto" ;;
    todos)    TAGS="@compra or @validaciones" ;;
    *)        TAGS="$arg" ;;
  esac
done

echo ">> Ejecutando pruebas E2E (headless=$HEADLESS, tags=\"$TAGS\")..."
mvn -B clean verify -Dheadless.mode="$HEADLESS" -Dcucumber.filter.tags="$TAGS"
RC=$?

echo
echo ">> Reporte: $(pwd)/target/site/serenity/index.html"
[[ $RC -eq 0 ]] && echo ">> RESULTADO: EXITOSO" || echo ">> RESULTADO: CON FALLOS (código $RC)"
exit $RC
