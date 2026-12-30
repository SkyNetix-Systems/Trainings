FROM maven:3.9.16-eclipse-temurin-26-alpine

WORKDIR /app

# COPY ./target/chai-lms-0.0.1-SNAPSHOT.jar .
# EXPOSE 8080
#CMD ["java", "-jar", "chai-lms-0.0.1-SNAPSHOT.jar"]

COPY pom.xml ./

COPY src ./src

CMD ["mvn", "spring-boot:run"]
