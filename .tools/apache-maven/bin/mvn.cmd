@echo off
setlocal

set "SCRIPT_DIR=%~dp0"
for %%I in ("%SCRIPT_DIR%..\..\apache-maven-3.9.9\bin\mvn.cmd") do set "REAL_MAVEN=%%~fI"

if not exist "%REAL_MAVEN%" (
  echo Maven launcher not found at "%REAL_MAVEN%".
  exit /b 1
)

if not defined JAVA_HOME (
  if exist "C:\Users\rishi\.antigravity\extensions\redhat.java-1.53.0-win32-x64\jre\21.0.10-win32-x86_64\bin\java.exe" (
    set "JAVA_HOME=C:\Users\rishi\.antigravity\extensions\redhat.java-1.53.0-win32-x64\jre\21.0.10-win32-x86_64"
    set "PATH=%JAVA_HOME%\bin;%PATH%"
  )
)

call "%REAL_MAVEN%" %*
exit /b %ERRORLEVEL%
