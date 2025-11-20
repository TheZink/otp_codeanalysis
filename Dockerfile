FROM maven:latest
LABEL authors="ilkkasin"

# Set working directory
WORKDIR /app

COPY pom.xml ./
COPY src ./src

RUN mvn package

CMD [ "java", "-jar", "target/Week4_lect_demo-1.0-SNAPSHOT.jar" ]

