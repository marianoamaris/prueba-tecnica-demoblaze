#!/usr/bin/env bash
# Ejecuta las pruebas de los servicios signup/login con Karate.
#   ./ejecutar.sh            -> todos los casos
#   ./ejecutar.sh @signup    -> solo los casos con ese tag (@signup, @login, @login-incorrecto, ...)
set -uo pipefail
cd "$(dirname "$0")"

command -v java >/dev/null || { echo "ERROR: Java no está instalado o no está en el PATH (se requiere JDK 17+)"; exit 1; }
command -v mvn  >/dev/null || { echo "ERROR: Maven no está instalado o no está en el PATH"; exit 1; }

if [[ -n "${1:-}" ]]; then
  echo ">> Ejecutando casos con el tag $1..."
  mvn -B clean test -Dkarate.options="--tags $1"
else
  echo ">> Ejecutando todos los casos..."
  mvn -B clean test
fi
RC=$?

echo
echo ">> Reporte:    $(pwd)/target/karate-reports/karate-summary.html"
echo ">> Evidencias: $(pwd)/target/evidencias/"
[[ $RC -eq 0 ]] && echo ">> RESULTADO: EXITOSO" || echo ">> RESULTADO: CON FALLOS (código $RC)"
exit $RC
