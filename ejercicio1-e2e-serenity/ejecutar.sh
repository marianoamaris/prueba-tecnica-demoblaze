#!/usr/bin/env bash
# Ejecuta la prueba E2E de compra y genera el reporte de Serenity.
#   ./ejecutar.sh            -> con el navegador visible
#   ./ejecutar.sh headless   -> sin interfaz gráfica (servidores / CI)
set -uo pipefail
cd "$(dirname "$0")"

command -v java >/dev/null || { echo "ERROR: Java no está instalado o no está en el PATH (se requiere JDK 17+)"; exit 1; }
command -v mvn  >/dev/null || { echo "ERROR: Maven no está instalado o no está en el PATH"; exit 1; }

HEADLESS=false
[[ "${1:-}" == "headless" ]] && HEADLESS=true

echo ">> Ejecutando prueba E2E (headless=$HEADLESS)..."
mvn -B clean verify -Dheadless.mode="$HEADLESS"
RC=$?

echo
echo ">> Reporte: $(pwd)/target/site/serenity/index.html"
[[ $RC -eq 0 ]] && echo ">> RESULTADO: EXITOSO" || echo ">> RESULTADO: CON FALLOS (código $RC)"
exit $RC
