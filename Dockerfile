# Usar imagem base do OpenJDK
FROM gradle:8.5-jdk21 AS build

# Definir diretório de trabalho
WORKDIR /app

# Copiar arquivos de configuração do Gradle
COPY gradle gradle
COPY gradlew .
COPY build.gradle.kts .
COPY settings.gradle.kts .
COPY gradle.properties .

# Copiar código fonte
COPY src src

# Dar permissão de execução ao gradlew
RUN chmod +x gradlew

# Construir o projeto (cria o JAR com todas as dependências)
RUN ./gradlew build --no-daemon -x test

# Imagem final mais leve
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copiar o JAR construído
COPY --from=build /app/build/libs/*.jar app.jar

# Expor a porta (Render vai definir a variável PORT)
EXPOSE 8080

# Comando para executar a aplicação
ENTRYPOINT ["java", "-jar", "app.jar"]

