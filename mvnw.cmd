@echo off
setlocal
set MAVEN_CMD_LINE_ARGS=%*
set MAVEN_WRAPPER_JAR="%~dp0.mvn\wrapper\maven-wrapper.jar"
set DOWNLOAD_URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip

where mvn >nul 2>&1
if %ERRORLEVEL% == 0 (
    mvn %MAVEN_CMD_LINE_ARGS%
) else (
    echo Maven nao encontrado. Baixe em https://maven.apache.org/download.cgi
    echo Ou instale com: winget install Apache.Maven
    exit /b 1
)
endlocal
