FROM maven:3.8.3-openjdk-11-slim AS build
WORKDIR /
COPY . .
RUN mvn clean package -DskipTests

FROM openjdk:11-jre-slim
COPY --from=build /target/spotify-data-api.jar /spotify-data-api.jar
EXPOSE 8080
CMD ["java", "-jar", "/spotify-data-api.jar"]