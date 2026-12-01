@echo off
chcp 65001 >nul
setlocal

if not exist out mkdir out
if exist out\sources.txt del out\sources.txt
for /r "src\main\java" %%f in (*.java) do echo "%%f">>out\sources.txt

javac -encoding UTF-8 -d out @out\sources.txt
if errorlevel 1 exit /b 1

java -Dfile.encoding=UTF-8 -cp out by.gstu.shop.Main
