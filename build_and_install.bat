@echo off
set "JAVA_HOME=C:\Program Files\Microsoft\jdk-17.0.20.101-hotspot"
cd /d "H:\MY ANDROID PROJECTS\Report Studio Pro\android"
call gradlew.bat assembleDebug
if %ERRORLEVEL% neq 0 (
    echo Gradle build failed!
    exit /b %ERRORLEVEL%
)

echo Installing APK onto device...
"C:\Users\badal\AppData\Local\Android\Sdk\platform-tools\adb.exe" install -r "app\build\outputs\apk\debug\app-debug.apk"
if %ERRORLEVEL% neq 0 (
    echo ADB install failed!
    exit /b %ERRORLEVEL%
)

echo Launching MainActivity...
"C:\Users\badal\AppData\Local\Android\Sdk\platform-tools\adb.exe" shell am start -n com.customreport.generator/.MainActivity
echo Done!
