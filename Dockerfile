FROM eclipse-temurin:17-jdk-alpine
EXPOSE 9099

COPY target/docker_integration.jar docker_integration_destination.jar

ENTRYPOINT [ "java","-jar","docker_integration_destination.jar"]