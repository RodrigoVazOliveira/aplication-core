FROM alpine:latest

RUN apk add openjdk25 curl &&  apk update && apk upgrade 
RUN mkdir -p app


COPY . app/

WORKDIR app/
RUN ./gradlew build


EXPOSE 8080

COPY ./build/libs/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
