param(
    [switch]$Clean,
    [int]$TimeoutSeconds = 180,
    [int]$BookingScale = 3,
    [int]$AdventuresScale = 3
)

$ErrorActionPreference = "Stop"

function Write-Step {
    param([string]$Message)
    Write-Host ""
    Write-Host "==> $Message" -ForegroundColor Cyan
}

function Write-Ok {
    param([string]$Message)
    Write-Host "[OK] $Message" -ForegroundColor Green
}

function Write-Warn {
    param([string]$Message)
    Write-Host "[WARN] $Message" -ForegroundColor Yellow
}

function Write-Fail {
    param([string]$Message)
    Write-Host "[FAIL] $Message" -ForegroundColor Red
}

function Invoke-LoggedCommand {
    param(
        [string]$Description,
        [string[]]$Command
    )

    Write-Step $Description
    Write-Host ("> " + ($Command -join " "))
    & $Command[0] @($Command | Select-Object -Skip 1)
    if ($LASTEXITCODE -ne 0) {
        throw "$Description failed with exit code $LASTEXITCODE."
    }
}

function Test-CommandAvailable {
    param([string]$Name)
    return [bool](Get-Command $Name -ErrorAction SilentlyContinue)
}

function Wait-Endpoint {
    param(
        [string]$Name,
        [string]$Url,
        [int[]]$ExpectedStatus = @(200),
        [string]$ExpectedText = $null,
        [int]$Timeout = $TimeoutSeconds
    )

    $deadline = (Get-Date).AddSeconds($Timeout)
    $lastError = $null

    while ((Get-Date) -lt $deadline) {
        try {
            $response = Invoke-WebRequest -Uri $Url -UseBasicParsing -TimeoutSec 5 -ErrorAction Stop
            $content = if ($response.Content -is [byte[]]) {
                [System.Text.Encoding]::UTF8.GetString($response.Content)
            }
            else {
                [string]$response.Content
            }
            $statusMatches = $ExpectedStatus -contains [int]$response.StatusCode
            $textMatches = -not $ExpectedText -or ($content -match $ExpectedText)

            if ($statusMatches -and $textMatches) {
                Write-Ok "$Name is ready ($Url)"
                return $true
            }

            $lastError = "status $($response.StatusCode)"
        }
        catch {
            $lastError = $_.Exception.Message
        }

        Start-Sleep -Seconds 5
    }

    Write-Fail "$Name did not become ready at $Url within $Timeout seconds. Last error: $lastError"
    return $false
}

function Show-ContainerStatus {
    Write-Step "Container status"
    docker compose ps
}

$repoRoot = Split-Path -Parent $PSScriptRoot
Set-Location $repoRoot

Write-Step "Checking Docker"
if (-not (Test-CommandAvailable "docker")) {
    throw "Docker CLI is not available on PATH."
}

docker version | Out-Null
if ($LASTEXITCODE -ne 0) {
    throw "Docker is not running or the current user cannot access it."
}
Write-Ok "Docker is available"

Invoke-LoggedCommand -Description "Validating docker compose file" -Command @("docker", "compose", "config", "--quiet")

if ($Clean) {
    Invoke-LoggedCommand -Description "Stopping old containers without deleting volumes" -Command @("docker", "compose", "down", "--remove-orphans")
}

try {
    Invoke-LoggedCommand -Description "Building and starting Zad3 stack" -Command @(
        "docker", "compose", "up", "-d", "--build", "--scale", "booking-service=$BookingScale", "--scale", "adventures-service=$AdventuresScale"
    )
}
catch {
    Write-Fail $_.Exception.Message
    Write-Warn "If scaling fails, check whether booking-service still has container_name in docker-compose.yml."
    Show-ContainerStatus
    exit 1
}

Show-ContainerStatus

Write-Step "Checking service endpoints"
$checks = @(
    @{ Name = "Config service health"; Url = "http://localhost:8888/actuator/health"; ExpectedText = "UP" },
    @{ Name = "Gateway health"; Url = "http://localhost:8083/actuator/health"; ExpectedText = "UP" },
    @{ Name = "Discovery page"; Url = "http://localhost:8761"; ExpectedText = $null },
    @{ Name = "Discovery health"; Url = "http://localhost:8761/actuator/health"; ExpectedText = "UP"; Optional = $true },
    @{ Name = "Loki readiness"; Url = "http://localhost:3100/ready"; ExpectedText = "ready" },
    @{ Name = "Grafana health"; Url = "http://localhost:3000/api/health"; ExpectedText = "ok" }
)

$failedChecks = New-Object System.Collections.Generic.List[string]

foreach ($check in $checks) {
    $isReady = Wait-Endpoint -Name $check.Name -Url $check.Url -ExpectedText $check.ExpectedText

    if (-not $isReady) {
        if ($check.Optional) {
            Write-Warn "$($check.Name) is optional because some Eureka setups do not expose actuator health."
        }
        else {
            $failedChecks.Add($check.Name)
        }
    }
}

Write-Step "Summary"
if ($failedChecks.Count -eq 0) {
    Write-Ok "Zad3 stack is up and key endpoints responded."
    Write-Host "Useful URLs:"
    Write-Host "  Gateway:   http://localhost:8083"
    Write-Host "  Config:    http://localhost:8888/actuator/health"
    Write-Host "  Discovery: http://localhost:8761"
    Write-Host "  Loki:      http://localhost:3100/ready"
    Write-Host "  Grafana:   http://localhost:3000"
    exit 0
}

Write-Fail "Some required checks failed: $($failedChecks -join ', ')"
Write-Host "Next steps:"
Write-Host "  1. Run: docker compose logs --tail=100 <service-name>"
Write-Host "  2. Run: docker compose ps"
Write-Host "  3. Re-run with a longer wait: .\scripts\start-zad3.ps1 -TimeoutSeconds 300"
exit 1
