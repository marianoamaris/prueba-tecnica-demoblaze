@echo off
REM Ejecuta la prueba E2E de compra y genera el reporte de Serenity.
REM   ejecutar.bat            -> con el navegador visible
REM   ejecutar.bat headless   -> sin interfaz grafica
setlocal
cd /d "%~dp0"

where java >nul 2>nul || (echo ERROR: Java no esta instalado o no esta en el PATH ^(se requiere JDK 17+^) & exit /b 1)
where mvn  >nul 2>nul || (echo ERROR: Maven no esta instalado o no esta en el PATH & exit /b 1)

set HEADLESS=false
if /I "%~1"=="headless" set HEADLESS=true

echo ^>^> Ejecutando prueba E2E (headless=%HEADLESS%)...
call mvn -B clean verify -Dheadless.mode=%HEADLESS%
set RC=%ERRORLEVEL%

echo.
echo ^>^> Reporte: %CD%\target\site\serenity\index.html
if %RC%==0 (echo ^>^> RESULTADO: EXITOSO) else (echo ^>^> RESULTADO: CON FALLOS ^(codigo %RC%^))
exit /b %RC%
