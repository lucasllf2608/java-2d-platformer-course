@echo off
cd /d "%~dp0"
if not exist bin mkdir bin
javac --module-path lib -d bin -sourcepath src src\module-info.java src\main\*.java src\Entidades\*.java src\Mundo\*.java src\graficos\*.java
if errorlevel 1 exit /b 1
echo Compilacao OK.
