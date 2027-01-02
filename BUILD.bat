@echo off
setlocal
cd /d "%~dp0"

set "JAVA_HOME=C:\Program Files\Java\jdk-21"
set "PATH=%JAVA_HOME%\bin;%PATH%"

if not exist "%JAVA_HOME%\bin\javac.exe" (
    echo ERROR: JDK not found at %JAVA_HOME%
    pause
    exit /b 1
)

if "%~1"=="" (
    echo Building all Minecraft versions...
    call gradlew.bat build
) else (
    echo Building Minecraft %~1...
    call gradlew.bat :%~1:build
)

set "RESULT=%ERRORLEVEL%"

echo.
if "%RESULT%"=="0" (
    echo Build completed successfully!
) else (
    echo Build failed!
)

echo.
pause
exit /b %RESULT%