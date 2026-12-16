@echo off
REM Ejecuta las pruebas de los servicios signup/login con Karate.
REM   ejecutar.bat            -> todos los casos
REM   ejecutar.bat @signup    -> solo los casos con ese tag
setlocal
cd /d "%~dp0"

where java >nul 2>nul || (echo ERROR: Java no esta instalado o no esta en el PATH ^(se requiere JDK 17+^) & exit /b 1)
where mvn  >nul 2>nul || (echo ERROR: Maven no esta instalado o no esta en el PATH & exit /b 1)

if "%~1"=="" (
  echo ^>^> Ejecutando todos los casos...
  call mvn -B clean test
) else (
  echo ^>^> Ejecutando casos con el tag %~1...
  call mvn -B clean test "-Dkarate.options=--tags %~1"
)
set RC=%ERRORLEVEL%

echo.
echo ^>^> Reporte:    %CD%\target\karate-reports\karate-summary.html
echo ^>^> Evidencias: %CD%\target\evidencias\
if %RC%==0 (echo ^>^> RESULTADO: EXITOSO) else (echo ^>^> RESULTADO: CON FALLOS ^(codigo %RC%^))
exit /b %RC%
