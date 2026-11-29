@echo off
cd /d "%~dp0"
if not exist out mkdir out
(dir /s /b src\*.java) > sources.txt
javac --release 21 --add-modules jdk.httpserver -d out @sources.txt
if errorlevel 1 exit /b 1
java --add-modules jdk.httpserver -cp out com.medsphere.web.Main
