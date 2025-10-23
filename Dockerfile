FROM ubuntu/jre:21-24.04_edge

WORKDIR /app

COPY build/libs/*.jar app.jar

ARG SERVER_PORT=8080
ENV SERVER_PORT=${SERVER_PORT}
ENV TZ=Asia/Tokyo
EXPOSE ${SERVER_PORT}

ENTRYPOINT ["java", "-jar", "app.jar"]