$ErrorActionPreference = "Stop"

# Run from a repository checkout visible to WSL2.
$RepoRoot = Split-Path -Parent $PSScriptRoot
$WslRepoRoot = (wsl.exe wslpath -a "$RepoRoot").Trim()
if ($LASTEXITCODE -ne 0 -or -not $WslRepoRoot) {
    throw "WSL2 is required. Install an Ubuntu WSL2 distribution first."
}

Write-Host "Building the Xiaomi 17 MerryWOS ROM inside WSL2..."
wsl.exe bash -lc "cd '$WslRepoRoot' && chmod +x scripts/build-rom.sh && ./scripts/build-rom.sh"
if ($LASTEXITCODE -ne 0) {
    throw "MerryWOS ROM build failed. Read the WSL output above."
}
