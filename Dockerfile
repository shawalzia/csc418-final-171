FROM eclipse-temurin:17-jre

WORKDIR /app

ENV REG_NO=171

COPY target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["sh", "-c", "java -Dreg.no=${REG_NO} -Dserver.port=8080 -jar /app/app.jar"]
