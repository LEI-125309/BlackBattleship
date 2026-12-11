# Usa uma imagem base do Java 17 (ou 21, dependendo da versão do vosso projeto)
FROM eclipse-temurin:21-jre-alpine


# Cria um diretório de trabalho dentro do contentor
WORKDIR /app


# Copia o ficheiro .jar gerado pelo Maven para o contentor
# (Atenção: substituam "BattleshipGame-2.0.jar" pelo nome exato do vosso .jar na pasta target)
COPY target/BlackBattleship-1.0-SNAPSHOT.jar app.jar

# Expõe a porta que o jogo usa (se for um jogo de consola, podem omitir esta linha)
EXPOSE 8080

# Comando para executar o jogo
CMD ["java", "-jar", "app.jar"]