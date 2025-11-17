# Maven Setup Script for Windows
# This script downloads and sets up Maven in the user directory

$mavenVersion = "3.9.5"
$mavenDir = Join-Path $env:USERPROFILE "apache-maven"
$mavenZip = Join-Path $env:TEMP "apache-maven-$mavenVersion-bin.zip"
$mavenUrl = "https://archive.apache.org/dist/maven/maven-3/$mavenVersion/binaries/apache-maven-$mavenVersion-bin.zip"

Write-Host "Setting up Maven $mavenVersion..." -ForegroundColor Green

# Check if Maven is already installed
if (Test-Path (Join-Path $mavenDir "bin\mvn.cmd")) {
    Write-Host "Maven is already installed at: $mavenDir" -ForegroundColor Yellow
    $mavenBin = Join-Path $mavenDir "bin"
    Write-Host "Maven is available at: $mavenBin\mvn.cmd" -ForegroundColor Green
    exit 0
}

# Create Maven directory
if (-not (Test-Path $mavenDir)) {
    New-Item -ItemType Directory -Path $mavenDir -Force | Out-Null
    Write-Host "Created Maven directory: $mavenDir" -ForegroundColor Green
}

# Download Maven
Write-Host "Downloading Maven from $mavenUrl..." -ForegroundColor Yellow
try {
    Invoke-WebRequest -Uri $mavenUrl -OutFile $mavenZip -UseBasicParsing
    Write-Host "Download completed!" -ForegroundColor Green
} catch {
    Write-Host "Error downloading Maven: $_" -ForegroundColor Red
    Write-Host "Please download Maven manually from: https://maven.apache.org/download.cgi" -ForegroundColor Yellow
    exit 1
}

# Extract Maven
Write-Host "Extracting Maven..." -ForegroundColor Yellow
try {
    Expand-Archive -Path $mavenZip -DestinationPath $env:USERPROFILE -Force
    $extractedDir = Join-Path $env:USERPROFILE "apache-maven-$mavenVersion"
    
    # Move contents to mavenDir
    if (Test-Path $extractedDir) {
        Move-Item -Path "$extractedDir\*" -Destination $mavenDir -Force
        Remove-Item -Path $extractedDir -Force
    }
    Write-Host "Extraction completed!" -ForegroundColor Green
} catch {
    Write-Host "Error extracting Maven: $_" -ForegroundColor Red
    exit 1
}

# Clean up zip file
Remove-Item -Path $mavenZip -Force -ErrorAction SilentlyContinue

$mavenBin = Join-Path $mavenDir "bin"
Write-Host "`nMaven setup completed successfully!" -ForegroundColor Green
Write-Host "Maven location: $mavenDir" -ForegroundColor Cyan
Write-Host "Maven executable: $mavenBin\mvn.cmd" -ForegroundColor Cyan
Write-Host "`nTo use Maven in this session, run:" -ForegroundColor Yellow
Write-Host "  `$env:PATH += `";$mavenBin`"" -ForegroundColor White
Write-Host "`nOr add this to your PATH permanently:" -ForegroundColor Yellow
Write-Host "  $mavenBin" -ForegroundColor White

