# Quick run script for PowerShell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.10.7-hotspot"
& "C:\Program Files\apache-maven-3.9.12\bin\mvn.cmd" spring-boot:run "-Dspring-boot.run.profiles=dev"
