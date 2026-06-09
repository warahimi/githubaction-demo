FROM eclipse-temurin:21-jdk

EXPOSE 9090

COPY target/*.jar cwc-github-actions.jar

ENTRYPOINT ["java", "-jar", "/cwc-github-actions.jar"]