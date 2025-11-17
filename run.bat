@echo off
REM Helper script to run Maven commands with the installed Maven
set MAVEN_HOME=C:\Users\radha\apache-maven
set PATH=%MAVEN_HOME%\bin;%PATH%
mvn %*

