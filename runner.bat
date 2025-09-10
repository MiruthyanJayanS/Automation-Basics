@echo off
setlocal enabledelayedexpansion

:: -------------------------
:: GitHub Auto Uploader .bat
:: -------------------------

:: Check if repo_name.txt exists
if exist repo_name.txt (
    set /p REPO_NAME=<repo_name.txt
    echo Found saved repo name: %REPO_NAME%
    echo.
    echo To reset and use a new repo, type: reset
    set /p ANSWER="Press Enter to continue with this repo or type reset: "
    if /i "!ANSWER!"=="reset" (
        del repo_name.txt
        set REPO_NAME=
    )
)

:: If no repo name yet, ask user
if not defined REPO_NAME (
    set /p REPO_NAME="Enter GitHub repository name: "
    echo %REPO_NAME%>repo_name.txt
)

:: Ask visibility if repo is being created for first time
if not exist .git (
    set /p VISIBILITY="Make repo public or private? (public/private): "
)

:: Initialize Git if not already
if not exist .git (
    git init
    git branch -M main
)

:: Check if repo exists on GitHub using gh CLI
gh repo view %USERNAME%/%REPO_NAME% >nul 2>&1
if errorlevel 1 (
    echo Repository not found on GitHub. Creating new repo...
    if /i "%VISIBILITY%"=="private" (
        gh repo create %REPO_NAME% --private --source=. --remote=origin --push
    ) else (
        gh repo create %REPO_NAME% --public --source=. --remote=origin --push
    )
) else (
    echo Repository exists. Linking remote and pushing...
    git remote remove origin >nul 2>&1
    git remote add origin https://github.com/%USERNAME%/%REPO_NAME%.git
    git add .
    git commit -m "Automated commit from batch file"
    git push -u origin main
)

echo.
echo ✅ Done! Your project has been pushed to GitHub: https://github.com/%USERNAME%/%REPO_NAME%
pause
