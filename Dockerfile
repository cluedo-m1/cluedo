# Image du back (API REST). Deux étapes : le JDK sert à construire, seul le JRE est livré.
FROM eclipse-temurin:21-jdk AS construction
WORKDIR /app
# Les fichiers de build d'abord : tant qu'ils ne changent pas, Docker réutilise les dépendances en cache
COPY gradlew settings.gradle build.gradle gradle.properties ./
COPY gradle gradle
RUN chmod +x gradlew && ./gradlew dependencies --no-daemon -q
COPY src src
# Les tests tournent en CI (job « build ») : on ne les rejoue pas à la construction de l'image
RUN ./gradlew bootJar --no-daemon -q

FROM eclipse-temurin:21-jre
WORKDIR /app
# Le processus ne tourne pas en root
RUN useradd --system --no-create-home cluedo
COPY --from=construction /app/build/libs/*.jar app.jar
USER cluedo
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
