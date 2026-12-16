@echo off
REM Ejecuta las pruebas E2E de demoblaze y genera el reporte de Serenity.
REM
REM   ejecutar.bat [headless] [suite]
REM
REM   headless   sin interfaz grafica. Si se omite, se ve el navegador.
REM   suite      (opcional):
REM                (vacio)    camino feliz + validaciones, sin defectos conocidos  [por defecto]
REM                defectos   solo los escenarios @defecto (hoy FALLAN a proposito)
REM                todos      todo, incluidos los defectos
REM                @tag       cualquier tag de Cucumber, p. ej. @camino-feliz
setlocal
cd /d "%~dp0"

where java >nul 2>nul || (echo ERROR: Java no esta instalado o no esta en el PATH ^(se requiere JDK 17+^) & exit /b 1)
where mvn  >nul 2>nul || (echo ERROR: Maven no esta instalado o no esta en el PATH & exit /b 1)

set HEADLESS=false
set "TAGS=not @defecto"
:args
if "%~1"=="" goto run
if /I "%~1"=="headless" (set HEADLESS=true) else if /I "%~1"=="defectos" (set "TAGS=@defecto") else if /I "%~1"=="todos" (set "TAGS=@compra or @validaciones") else (set "TAGS=%~1")
shift
goto args

:run
echo ^>^> Ejecutando pruebas E2E (headless=%HEADLESS%, tags="%TAGS%")...
call mvn -B clean verify -Dheadless.mode=%HEADLESS% "-Dcucumber.filter.tags=%TAGS%"
set RC=%ERRORLEVEL%

echo.
echo ^>^> Reporte: %CD%\target\site\serenity\index.html
if %RC%==0 (echo ^>^> RESULTADO: EXITOSO) else (echo ^>^> RESULTADO: CON FALLOS ^(codigo %RC%^))
exit /b %RC%
