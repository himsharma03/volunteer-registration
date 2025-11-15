@echo off
if not exist out mkdir out
javac -cp "lib/*" -d out src\com\volunteerapp\*.java
echo Compiled. Run with:
echo java -cp "out;lib/*" com.volunteerapp.Main
pause
