Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

Write-Host "[1/2] Validating offline bundle..." -ForegroundColor Cyan
python tools/validate_offline_bundle.py

Write-Host "[2/2] Building debug APK via Gradle..." -ForegroundColor Cyan
gradle assembleDebug