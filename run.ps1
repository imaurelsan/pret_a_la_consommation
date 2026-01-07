# Script de compilation et exécution de l'application Prêt à la consommation

Write-Host "====================================" -ForegroundColor Cyan
Write-Host "Compilation de l'application..." -ForegroundColor Cyan
Write-Host "====================================" -ForegroundColor Cyan

# Création du dossier bin s'il n'existe pas
if (-not (Test-Path "bin")) {
    New-Item -ItemType Directory -Path "bin" | Out-Null
}

# Compilation
javac -encoding UTF-8 -d bin src\com\visiplus\pret_a_la_consommation\business\*.java src\com\visiplus\pret_a_la_consommation\App.java

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "====================================" -ForegroundColor Green
    Write-Host "Compilation réussie !" -ForegroundColor Green
    Write-Host "====================================" -ForegroundColor Green
    Write-Host ""
    Write-Host "Lancement de l'application..." -ForegroundColor Yellow
    Write-Host ""
    
    # Exécution
    java -cp bin com.visiplus.pret_a_la_consommation.App
} else {
    Write-Host ""
    Write-Host "====================================" -ForegroundColor Red
    Write-Host "Erreur de compilation !" -ForegroundColor Red
    Write-Host "====================================" -ForegroundColor Red
    Read-Host "Appuyez sur Entrée pour continuer"
}
