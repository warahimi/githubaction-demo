FROM openjdk:21
EXPOSE 9090
ADD target/cwc-github-actions.jar cwc-github-actions.jar
ENTRYPOINT ["java", "-jar", "/cwc-github-actions.jar"]