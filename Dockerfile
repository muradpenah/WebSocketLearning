FROM amazoncorretto:17

WORKDIR /app

COPY build/libs/WebSocketLearning-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8089

ENTRYPOINT ["java", "-jar", "app.jar"]