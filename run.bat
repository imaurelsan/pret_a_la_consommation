@echo off
chcp 65001 > nul
echo ====================================
echo Compilation de l'application...
echo ====================================

if not exist bin mkdir bin

javac -encoding UTF-8 -d bin src\com\visiplus\pret_a_la_consommation\business\*.java src\com\visiplus\pret_a_la_consommation\App.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ====================================
    echo Compilation réussie !
    echo ====================================
    echo.
    echo Lancement de l'application...
    echo.
    java -cp bin com.visiplus.pret_a_la_consommation.App
) else (
    echo.
    echo ====================================
    echo Erreur de compilation !
    echo ====================================
    pause
)
