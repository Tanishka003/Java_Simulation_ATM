@echo off
cd /d D:\ATMProject
echo === Compiling ATM ===
javac -d . src\atm\*.java
if %errorlevel% == 0 (
    echo.
    echo === Running ATM ===
    java atm.Main
) else (
    echo.
    echo [ERROR] Compile failed!
)
pause
