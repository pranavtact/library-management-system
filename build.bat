@echo off
REM Library Management System - Build Script for Windows

echo Building Library Management System...
echo.

REM Create bin directory if it doesn't exist
if not exist bin mkdir bin

REM Compile all Java files
echo Compiling Java source files...
javac -d bin -encoding UTF-8 src\App.java src\models\*.java src\services\*.java src\patterns\factory\*.java src\patterns\observer\*.java src\library\*.java

if %ERRORLEVEL% neq 0 (
    echo.
    echo Build FAILED!
    pause
    exit /b 1
)

echo.
echo Build SUCCESSFUL!
echo.
echo To run the application, use:
echo   java -cp bin App
echo.
pause
