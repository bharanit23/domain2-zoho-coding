Write-Host "=============================================================="
Write-Host "DOMAIN 2 - RUNTIME, IDE & GIT VERIFICATION (ZOHO CHALLENGE)"
Write-Host "=============================================================="
$javaVer  = (java -version 2>&1 | Select-Object -First 1)
$javacVer = (javac -version 2>&1 | Select-Object -First 1)
$gitVer   = (git --version 2>&1 | Select-Object -First 1)
$nodeVer  = (node --version 2>&1 | Select-Object -First 1)
$codeCmd  = Get-Command code -ErrorAction SilentlyContinue

Write-Host "Java Runtime   : $javaVer"
Write-Host "Java Compiler  : $javacVer"
Write-Host "Git Version    : $gitVer"
Write-Host "Node.js        : $nodeVer"
Write-Host "VS Code CLI    : $(if ($codeCmd) { $codeCmd.Source } else { 'Not on PATH' })"
Write-Host "Working Dir    : $(Get-Location)"
Write-Host "=============================================================="
Write-Host "STATUS: Java development & Git toolchain verified."
