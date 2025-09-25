param()
$ErrorActionPreference = 'Stop'

$src = Join-Path (Join-Path $PSScriptRoot '..') 'src' | Join-Path -ChildPath 'main' | Join-Path -ChildPath 'java'
$out = Join-Path $PSScriptRoot '..' | Join-Path -ChildPath 'out'

if (Test-Path $out) { Remove-Item -Recurse -Force $out }
New-Item -ItemType Directory -Force -Path $out | Out-Null

$javaFiles = Get-ChildItem -Path $src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
if (-not $javaFiles) { Write-Error 'No Java files found under src'; exit 1 }

& javac -Xlint:all -Werror --release 17 -d $out $javaFiles
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

Write-Host "Build succeeded -> $out"


