@echo off
REM JayTakk OS Build Script for Windows

echo.
echo ╔════════════════════════════════════╗
echo ║    JayTakk OS Build Script         ║
echo ║         Version 0.1.0              ║
echo ╚════════════════════════════════════╝
echo.

REM Try common Maven locations on Windows
setlocal enabledelayedexpansion
set "MAVEN_HOME="

if exist "C:\apache-maven\bin\mvn.cmd" set "MAVEN_HOME=C:\apache-maven"
if exist "C:\Maven\bin\mvn.cmd" set "MAVEN_HOME=C:\Maven"
if exist "%ProgramFiles%\apache-maven\bin\mvn.cmd" set "MAVEN_HOME=%ProgramFiles%\apache-maven"
if exist "%LOCALAPPDATA%\Maven\bin\mvn.cmd" set "MAVEN_HOME=%LOCALAPPDATA%\Maven"

if "!MAVEN_HOME!"=="" (
    echo [ERROR] Maven not found in common locations
    echo.
    echo Searched:
    echo   - C:\apache-maven
    echo   - C:\Maven
    echo   - %ProgramFiles%\apache-maven
    echo   - %LOCALAPPDATA%\Maven
    echo.
    echo Please specify MAVEN_HOME:
    echo   set MAVEN_HOME=path\to\maven
    echo.
    pause
    exit /b 1
)

echo [OK] Found Maven at: !MAVEN_HOME!
echo.

set "PATH=!MAVEN_HOME!\bin;!PATH!"

echo [BUILD] Starting Maven build...
echo.

call mvn clean package -DskipTests

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ╔════════════════════════════════════╗
    echo ║       BUILD SUCCESSFUL!            ║
    echo ╚════════════════════════════════════╝
    echo.
    echo [RUN] To start JayTakk OS:
    echo   java -jar jaytakk-kernel\target\jaytakk-kernel-boot.jar
    echo.
    echo [ISO] To create bootable ISO on Windows:
    echo   1. Download ImgBurn or PowerISO
    echo   2. Create new ISO project
    echo   3. Add all files from: jaytakk-iso\target\iso-build\
    echo   4. Save as: jaytakk.iso
    echo.
    pause
) else (
    echo.
    echo [ERROR] Build failed!
    echo.
    pause
    exit /b 1
)
