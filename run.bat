@echo off
echo Setting JAVA_HOME...
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.15.6-hotspot
echo.
echo Starting Employee Skills Management Service...
echo.
call gradlew.bat bootRun
pause

