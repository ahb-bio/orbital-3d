#requires -Version 7.4
param([Parameter(Mandatory)][ValidatePattern('^\d+\.\d+(\.\d+)?$')][string]$Version,[Parameter(Mandatory)][string]$Apk)
$ErrorActionPreference='Stop'
$PSNativeCommandUseErrorActionPreference=$true
$Apk=(Resolve-Path -LiteralPath $Apk).Path
Set-Location $PSScriptRoot
$repo='ahb-bio/orbital-3d'
$head=git rev-parse HEAD
if((git status --porcelain) -or $head -ne (gh api "repos/$repo/commits/main" --jq .sha)){throw 'Use uma cópia limpa e atualizada de main.'}
if(!((Get-Content docs/index.html -Raw).Contains("Orbital $Version"))){throw 'Verifique a versão web.'}
$cert=apksigner verify --print-certs $Apk
if(!($cert -match '88ce94f7ffb82bd1406c3970e1f38af558727c9d002042b043b0d6922ad2cdfc')){throw 'Certificado Android diferente.'}
$manifest=aapt2 dump badging $Apk
if(!($manifest -match "name='br.orbital.lab'.*versionName='$([regex]::Escape($Version))'")){throw 'Confira o pacote e a versão Android.'}
$out=New-Item -ItemType Directory -Path (Join-Path ([IO.Path]::GetTempPath()) ([guid]::NewGuid()))
$files=@("$out/Orbital-$Version-Windows.html","$out/Orbital-$Version-Android.apk")
Copy-Item docs/index.html $files[0]
Copy-Item -LiteralPath $Apk -Destination $files[1]
$files | ForEach-Object { "$((Get-FileHash $_).Hash.ToLower())  $(Split-Path $_ -Leaf)" } | Set-Content "$out/SHA256SUMS.txt" -Encoding utf8
gh release create "v$Version" @files "$out/SHA256SUMS.txt" --target $head --repo $repo --title "Orbital 3D $Version" --generate-notes
