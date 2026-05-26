param(
  [string]$MvnVersion = "3.9.6"
)

$ErrorActionPreference = "Stop"

$zipName = "apache-maven-$MvnVersion-bin.zip"
# Use Apache archive (more stable than downloads.apache.org in some networks)
$url = "https://archive.apache.org/dist/maven/maven-3/$MvnVersion/binaries/$zipName"

$tmp = Join-Path $env:TEMP "maven-manual"
New-Item -ItemType Directory -Force -Path $tmp | Out-Null

$zipPath = Join-Path $tmp $zipName
if (!(Test-Path $zipPath)) {
  Invoke-WebRequest -Uri $url -OutFile $zipPath
}

$destRoot = Join-Path $env:LOCALAPPDATA "Programs\Apache"
New-Item -ItemType Directory -Force -Path $destRoot | Out-Null

$extractFolder = Join-Path $destRoot "apache-maven-$MvnVersion"
if (Test-Path $extractFolder) {
  Remove-Item $extractFolder -Recurse -Force
}

Expand-Archive -Path $zipPath -DestinationPath $destRoot

# Expand-Archive extracts into $destRoot/apache-maven-$MvnVersion by default, but ensure it exists.
if (!(Test-Path $extractFolder)) {
  # Fallback: pick first apache-maven-* folder inside destRoot
  $candidate = Get-ChildItem -Path $destRoot -Directory | Where-Object { $_.Name -like "apache-maven-*" } | Select-Object -First 1
  if ($null -eq $candidate) {
    throw "Failed to locate extracted Maven folder in $destRoot"
  }
  Move-Item -Path $candidate.FullName -Destination $extractFolder -Force
}

# Update PATH for this process
$env:Path = $env:Path + ';' + (Join-Path $extractFolder 'bin')

& (Join-Path $extractFolder 'bin\mvn.cmd') -version
Write-Host "Maven installed at: $extractFolder"
