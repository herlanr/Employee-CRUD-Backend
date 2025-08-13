# Use a imagem oficial do OpenJDK
FROM openjdk:17-jdk-slim

# Diretório onde o app ficará dentro do container
WORKDIR /app

# Copia o JAR gerado
COPY target/employee-api-0.0.1-SNAPSHOT.jar app.jar

# Exponha a porta da aplicação (ajuste se necessário)
EXPOSE 8080

# Comando para rodar o JAR
ENTRYPOINT ["java", "-jar", "app.jar"]
