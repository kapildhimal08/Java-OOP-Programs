@echo off
cd /d "%~dp0"
java Main
if error level 1 pause & exit /b 1
java Main
pause
