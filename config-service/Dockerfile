FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /src
COPY . .
RUN mvn -B -pl config-service -am -DskipTests package && cp config-service/target/*.jar /app.jar
FROM eclipse-temurin:21-jre-jammy
RUN apt-get update && apt-get install -y --no-install-recommends curl git && rm -rf /var/lib/apt/lists/*
WORKDIR /app
COPY --from=build /app.jar app.jar
COPY config-repo /config-source/config-repo
RUN git -C /config-source init -b main && git -C /config-source add config-repo && git -C /config-source -c user.name=Config -c user.email=config@local.invalid commit -m 'chore: package configuration snapshot'
ENV CONFIG_GIT_URI=file:///config-source
ENTRYPOINT ["java","-jar","app.jar"]
