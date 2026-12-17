FROM openjdk:29-ea-oraclelinux29
LABEL authors="abhinay"
ADD target/Stock-Pulse.jar stock-pulse.jar
ENTRYPOINT ["java", "-jar", "/stock-pulse.jar"]