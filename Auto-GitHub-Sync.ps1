$ErrorActionPreference = "Stop"

$Repo = "D:\ANDROID-PROGRAMMING"
$ExpectedRemote = "https://github.com/khalid786-star/ANDROID-PROGRAMMING.git"
$LogDir = Join-Path $env:LOCALAPPDATA "AndroidProgrammingGitHubSync\Logs"
$LogFile = Join-Path $LogDir "sync.log"

$Mutex = $null
$HasLock = $false

New-Item -ItemType Directory -Path $LogDir -Force | Out-Null

function Write-Log {
    param([string]$Message)

    Add-Content -Path $LogFile -Value (
        "$(Get-Date -Format 'yyyy-MM-dd HH:mm:ss') | $Message"
    )
}

function Invoke-Git {
    param(
        [Parameter(Mandatory = $true)]
        [string[]]$Arguments
    )

    $Output = & git -C $Repo @Arguments 2>&1
    $Code = $LASTEXITCODE

    foreach ($Line in $Output) {
        Write-Log "GIT: $Line"
    }

    if ($Code -ne 0) {
        throw "Git command failed: git $($Arguments -join ' ')"
    }

    return $Output
}

try {
    $Mutex = New-Object System.Threading.Mutex(
        $false,
        "Local\AndroidProgrammingGitHubSync"
    )

    $HasLock = $Mutex.WaitOne(0)

    if (-not $HasLock) {
        Write-Log "SKIPPED: Another sync process is running."
        return
    }

    if (-not (Test-Path $Repo -PathType Container)) {
        throw "Repository directory is missing."
    }

    $Branch = (& git -C $Repo branch --show-current 2>&1 | Out-String).Trim()

    if ($LASTEXITCODE -ne 0 -or $Branch -ne "main") {
        throw "Expected Git branch main. Sync blocked."
    }

    $Remote = (& git -C $Repo remote get-url origin 2>&1 | Out-String).Trim()

    if ($LASTEXITCODE -ne 0 -or
        $Remote.TrimEnd("/") -ne $ExpectedRemote.TrimEnd("/")) {
        throw "Unexpected GitHub remote. Sync blocked."
    }

    Write-Log "STARTED: Repository verification passed."

    # Stage project changes, excluding backups and generated files.
    $AddOutput = & git -C $Repo add -A -- . `
        ':(exclude)_BACKUPS/**' `
        ':(exclude)**/build/**' `
        ':(exclude)**/.gradle/**' `
        ':(exclude)**/captures/**' `
        ':(exclude)**/node_modules/**' `
        ':(exclude)**/.idea/**' `
        ':(exclude)**/*.apk' `
        ':(exclude)**/*.aab' `
        ':(exclude)**/*.jks' `
        ':(exclude)**/*.keystore' `
        ':(exclude)**/*.p12' `
        ':(exclude)**/*.pem' `
        ':(exclude)**/local.properties' `
        ':(exclude)**/.env' `
        ':(exclude)**/.env.*' `
        ':(exclude)**/*.log' 2>&1

    $AddCode = $LASTEXITCODE

    foreach ($Line in $AddOutput) {
        Write-Log "STAGE: $Line"
    }

    if ($AddCode -ne 0) {
        throw "Git staging failed."
    }

    # Check staged filenames for sensitive material.
    $StagedPaths = @(& git -C $Repo diff --cached --name-only)
    if ($LASTEXITCODE -ne 0) {
        throw "Unable to inspect staged filenames."
    }

    $SensitivePattern = '(?i)(^|/)(\.env(\..*)?|local\.properties|.*\.(jks|keystore|p12|pem|key)|id_rsa|id_ed25519|.*secret.*|.*credential.*)$'

    $SensitivePaths = @(
        $StagedPaths | Where-Object { $_ -match $SensitivePattern }
    )

    if ($SensitivePaths.Count -gt 0) {
        foreach ($Path in $SensitivePaths) {
            Write-Log "BLOCKED SENSITIVE FILE: $Path"
        }

        throw "Sensitive filenames detected. Commit and push blocked."
    }

    # Inspect staged text for common credentials and private keys.
    $StagedDiff = (& git -C $Repo diff --cached --no-ext-diff --unified=0 2>&1 | Out-String)

    if ($LASTEXITCODE -ne 0) {
        throw "Unable to inspect staged file contents."
    }

    $SecretPatterns = @(
        'gh[pousr]_[A-Za-z0-9]{20,}',
        'github_pat_[A-Za-z0-9_]{20,}',
        'AKIA[0-9A-Z]{16}',
        'AIza[0-9A-Za-z\-_]{30,}',
        '-----BEGIN (RSA |EC |OPENSSH )?PRIVATE KEY-----',
        '(?i)(api[_-]?key|access[_-]?token|client[_-]?secret|password)\s*[:=]\s*["''][^"'']{8,}'
    )

    foreach ($Pattern in $SecretPatterns) {
        if ($StagedDiff -match $Pattern) {
            Write-Log "BLOCKED: Possible secret pattern detected."
            throw "Possible secret detected. Commit and push blocked."
        }
    }

    # Commit staged changes, including intentional deletions.
    & git -C $Repo diff --cached --quiet
    $DiffCode = $LASTEXITCODE

    if ($DiffCode -eq 1) {
        $Message = "Automatic backup: $(Get-Date -Format 'yyyy-MM-dd HH:mm:ss')"

        $CommitOutput = & git -C $Repo commit -m $Message 2>&1
        $CommitCode = $LASTEXITCODE

        foreach ($Line in $CommitOutput) {
            Write-Log "COMMIT: $Line"
        }

        if ($CommitCode -ne 0) {
            throw "Local commit failed."
        }

        Write-Log "SUCCESS: Local commit created."
    }
    elseif ($DiffCode -eq 0) {
        Write-Log "INFO: No new staged changes."
    }
    else {
        throw "Unable to determine staged changes."
    }

    # Keep local commits when internet is unavailable.
    $Internet = Test-NetConnection github.com -Port 443 `
        -InformationLevel Quiet -WarningAction SilentlyContinue

    if (-not $Internet) {
        Write-Log "OFFLINE: Local commit retained. Push postponed."
        return
    }

    # Fetch remote state before pushing.
    $FetchOutput = & git -C $Repo fetch origin main 2>&1
    $FetchCode = $LASTEXITCODE

    foreach ($Line in $FetchOutput) {
        Write-Log "FETCH: $Line"
    }

    if ($FetchCode -ne 0) {
        throw "GitHub fetch failed. Push blocked."
    }

    # Push only if GitHub main is an ancestor of local main.
    # This prevents non-fast-forward and accidental overwrite pushes.
    & git -C $Repo merge-base --is-ancestor origin/main HEAD
    $AncestorCode = $LASTEXITCODE

    if ($AncestorCode -ne 0) {
        throw "GitHub main contains commits not present locally, or branches diverged. Push blocked for manual review."
    }

    $PushOutput = & git -C $Repo push -u origin main 2>&1
    $PushCode = $LASTEXITCODE

    foreach ($Line in $PushOutput) {
        Write-Log "PUSH: $Line"
    }

    if ($PushCode -eq 0) {
        Write-Log "SUCCESS: GitHub push completed."
    }
    else {
        throw "GitHub push failed. Local commits are retained."
    }
}
catch {
    Write-Log "ERROR: $($_.Exception.Message)"
}
finally {
    if ($HasLock -and $Mutex) {
        try {
            $Mutex.ReleaseMutex()
        } catch {
            Write-Log "WARNING: Mutex release issue: $($_.Exception.Message)"
        }
    }

    if ($Mutex) {
        $Mutex.Dispose()
    }
}
