FROM maven:3.10-eclipse-temurin-25-noble AS build

WORKDIR /app
COPY pom.xml ./
RUN mvn -B -ntp dependency:go-offline

COPY src ./src
RUN mvn -B -ntp clean package

FROM tomcat:11.0-jre25-temurin-noble

COPY --from=build /app/target/javaMail-1.0-SNAPSHOT.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080
CMD ["catalina.sh", "run"]
