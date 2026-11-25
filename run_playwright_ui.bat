@echo off
cd /d "%~dp0"
echo Launching Playwright Interactive UI Mode...
npx playwright test --ui
