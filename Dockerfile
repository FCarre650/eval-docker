# 1. On part d'une image docker avec une JRE (Java Runtime Environment) légère recommandée officiellement par la communauté Java.
# Alpine est une distribution Linux minuscule (environ 5Mo).
FROM eclipse-temurin:21-jre-alpine

# 2. On définit le dossier de travail dans le conteneur
WORKDIR /app

# 3. On copie le JAR depuis le dossier courant vers le conteneur
# On le renomme 'app.jar' pour simplifier la commande de lancement
COPY torServer.jar app.jar

# 4. On expose le port sur lequel Spring Boot écoute par défaut
EXPOSE 8080

# 5. La commande pour lancer l'application au démarrage du conteneur
ENTRYPOINT ["java", "-jar", "app.jar"]