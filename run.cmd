@echo off
chcp 65001 >nul
setlocal
cd /d "%~dp0"

echo [1/2] Compiling sources...
if exist out rmdir /s /q out
mkdir out
dir /s /b src\main\java\*.java > sources.txt
javac -encoding UTF-8 -d out @sources.txt
if errorlevel 1 (
    echo [ERROR] Compilation failed.
    del sources.txt
    exit /b 1
)
del sources.txt
echo       Compilation completed successfully.
echo.
echo [2/2] Running University Information System...
echo.
java -Dstdout.encoding=UTF-8 -Dfile.encoding=UTF-8 -cp out ru.university.uis.UniversityApp
