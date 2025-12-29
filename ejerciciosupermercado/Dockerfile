FROM eclipse-temurin:17-alpine
ARG JAR_FILE=target/ejerciciosupermercado-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} app_supermercado.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app_supermercado.jar"]