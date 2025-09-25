param()
$ErrorActionPreference = 'Stop'

$out = Join-Path $PSScriptRoot '..' | Join-Path -ChildPath 'out'
if (-not (Test-Path $out)) { Write-Error "Output folder not found. Run scripts/build.ps1 first."; exit 1 }

& java -ea -cp $out edu.ccrm.cli.Main


