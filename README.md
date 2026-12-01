# PROCTOR

<!-- Remplacer cluedo-m1/cluedo et cluedo-m1_cluedo une fois le dépôt créé -->
[![CI](https://github.com/cluedo-m1/cluedo/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/cluedo-m1/cluedo/actions/workflows/ci.yml)
[![Release](https://img.shields.io/github/v/release/cluedo-m1/cluedo?include_prereleases)](https://github.com/cluedo-m1/cluedo/releases)
[![License](https://img.shields.io/badge/license-Apache%202.0-blue.svg)](LICENSE)
[![codecov](https://codecov.io/gh/cluedo-m1/cluedo/graph/badge.svg)](https://codecov.io/gh/cluedo-m1/cluedo)
[![Quality Gate](https://sonarcloud.io/api/project_badges/measure?project=cluedo-m1_cluedo&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=cluedo-m1_cluedo)

PROCTOR est un jeu d'enquête de déduction sur un campus universitaire fictif : le joueur endosse le rôle du surveillant d'examen et doit démasquer l'auteur d'un incident (par exemple la fuite d'un sujet d'examen). Le jeu génère des affaires à solution unique, règle leur difficulté et explique chaque déduction. Projet M1 MIAGE Apprentissage (Paris Nanterre).
 
**Page de projet : https://cluedo-m1.github.io/cluedo/** · Dossier de projet : [`doc/dossier.md`](doc/dossier.md) (PDF sur la page de projet et dans chaque release) · Règles de travail avec l'IA : [`CLAUDE.md`](CLAUDE.md).
 
## Features
 
| Version | Feature | Algorithmes | Fiche |
|---|---|---|---|
| v0.1.0 | Affaire tirée sous contraintes (Steven) | Satisfaction de contraintes (CSP / backtracking) | [fiche](doc/features/v0.1.0-F1-affaire-sous-contraintes.md) |
| v0.1.0 | Moteur de déduction (Rafael) | Propagation de contraintes (AC-3) et retour arrière | [fiche](doc/features/v0.1.0-F2-moteur-deduction.md) |
| v0.1.0 | Graphe spatio-temporel du campus (Ilies) | Cheminement sur graphe orienté horodaté | [fiche](doc/features/v0.1.0-F3-graphe-campus.md) |
| v0.1.0 | Filtrage d'hypothèses (Nathan) | Dénombrement des scénarios compatibles (énumération par retour arrière) | [fiche](doc/features/v0.1.0-F4-filtrage-hypotheses.md) |
| v0.2.0 | Indices minimaux à solution unique (Steven) | Réduction d'ensemble minimal (unsat core / hill-climbing) | |
| v0.2.0 | Évaluation de la difficulté (Rafael) | Profondeur d'arbre de preuve logique | |
| v0.2.0 | Témoignages et mensonges réfutables (Ilies) | Détection d'incohérences par logique modale | |
| v0.2.0 | Indice adaptatif (Nathan) | Gain d'information (entropie de Shannon) | |
| v1.0.0 | Génération à difficulté cible (Steven) | Recherche locale (recuit simulé) | |
| v1.0.0 | Explication pas à pas de la solution (Rafael) | Extraction et linéarisation de preuve formelle | |
| v1.0.0 | Génération procédurale des plans (Ilies) | Partitionnement binaire d'espace (BSP) | |
| v1.0.0 | Affaire du jour et score optimal (Nathan) | Plus court chemin dans l'espace des indices (parcours en largeur) | |
 
## Lancer
 
Prérequis : Java 21, Node 24 (ou Node ≥ 22.22.3), et Docker si vous voulez PostgreSQL.
 
```bash
docker compose up -d                                              # PostgreSQL 17 sur localhost:5432
./gradlew bootRun                                                 # ou, sans Docker :
./gradlew bootRun --args='--spring.profiles.active=h2,demo'       # H2 en mémoire + jeu de démonstration
(cd front && npm ci && npm start)                                 # front Angular sur http://localhost:4200
```
 
- API : http://localhost:8080/api/v1/info
- Swagger UI : http://localhost:8080/swagger-ui.html
- Santé : http://localhost:8080/actuator/health
Le front et le back se lancent dans deux terminaux séparés.
 
## Tester
 
```bash
./gradlew build                                   # compile, tests unitaires, d'intégration et d'architecture, couverture
(cd front && npm test)                            # tests du front
xdg-open build/reports/jacoco/test/html/index.html   # rapport de couverture (open sous macOS)
```
 
Conventions : `*Test` pour les tests unitaires (sans Spring), `*IT` pour les tests d'intégration.
 
## Architecture
 
Front → **API REST** → **Back** → **BD**
 
| Couche | Technologie |
|--------|-------------|
| Front | Angular 22 (TypeScript), client de l'API REST uniquement |
| API REST | Spring Boot 4 (Spring MVC), documentée par OpenAPI / Swagger UI |
| Back | Java 21, Spring Data JPA, Bean Validation, **architecture hexagonale** |
| BD | PostgreSQL 17, schéma versionné par Flyway (H2 pour les tests) |
| Qualité | JUnit 5, AssertJ, ArchUnit, JaCoCo, Codecov, SonarCloud, GitHub Actions |
 
Le back est découpé en un module par domaine fonctionnel : `generation` (Steven), `solveur` (Rafael), `campus` (Ilies) et `joueur` (Nathan).
 
```
src/main/java/fr/miage/cluedo/
├── api/                             endpoint technique /api/v1/info
├── config/                          configuration transverse (CORS)
├── generation/  solveur/            un domaine fonctionnel = un module
├── campus/      joueur/
└── <module>/
    ├── domain/                      Java pur : modèle, règles métier, algorithmes
    │   ├── model/   ├── algo/   └── exception/
    ├── application/                 cas d'utilisation, sans framework
    │   ├── port/in/                 interfaces appelées par les adaptateurs entrants
    │   ├── port/out/                interfaces implémentées par les adaptateurs sortants
    │   └── service/
    ├── adapter/
    │   ├── in/web/                  contrôleurs REST, DTO, erreurs problem+json
    │   └── out/persistence/         entités et dépôts JPA
    └── config/                      assemblage Spring de l'hexagone
src/main/resources/db/migration/     migrations Flyway V1__..., V2__...
src/main/resources/db/demo/          jeu de démonstration (profil demo)
front/                               client Angular, ne parle qu'à l'API
doc/                                 dossier (Markdown → PDF), fiches de features, araignée part IA
site/                                page de projet (GitHub Pages)
```
 
Les dépendances vont toujours vers le domaine : `ArchitectureHexagonaleTest` fait échouer le build sinon.
 
## Dossier PDF
 
```bash
make -C doc              # pandoc + WeasyPrint (pip install weasyprint) ; mise en page dans doc/style.css
```
 
L'araignée « part IA / part humaine » est générée depuis `doc/part-ia.json` à chaque compilation.
 
## Livrer une version
 
Pousser un tag suffit : la CI construit l'application et la documentation, puis publie la release avec le jar et `dossier.pdf`.
 
```bash
git tag -a v0.1.0 -m "Livraison v0.1.0" && git push origin v0.1.0
```
 
## Équipe
 
| Membre | GitHub | Feature v0.1.0 |
|---|---|---|
| Steven Kamel | [@Stevenkml](https://github.com/Stevenkml) | Affaire tirée sous contraintes |
| Rafael Rodrigues | [@rdsrafa](https://github.com/rdsrafa) | Moteur de déduction |
| Ilies Hamadene | [@Deep0315](https://github.com/Deep0315) | Graphe spatio-temporel du campus |
| Nathan Eullaffroy | [@neullaffroy](https://github.com/neullaffroy) | Filtrage d'hypothèses |
 
## Contribuer
 
Voir [CONTRIBUTING.md](CONTRIBUTING.md) et [CLAUDE.md](CLAUDE.md).
 
## Licence
 
[Apache 2.0](LICENSE)
