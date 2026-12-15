# PROCTOR

<!-- Remplacer cluedo-m1/cluedo et cluedo-m1_cluedo une fois le dépôt créé -->
[![CI](https://github.com/cluedo-m1/cluedo/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/cluedo-m1/cluedo/actions/workflows/ci.yml)
[![Release](https://img.shields.io/github/v/release/cluedo-m1/cluedo?include_prereleases)](https://github.com/cluedo-m1/cluedo/releases)
[![License](https://img.shields.io/badge/license-Apache%202.0-blue.svg)](LICENSE)
[![codecov](https://codecov.io/github/cluedo-m1/cluedo/graph/badge.svg?token=81ULHICD64)](https://codecov.io/github/cluedo-m1/cluedo)
[![Quality gate](https://sonarcloud.io/api/project_badges/quality_gate?project=cluedo-m1_cluedo)](https://sonarcloud.io/summary/new_code?id=cluedo-m1_cluedo)

PROCTOR est un jeu d'enquête de déduction sur un campus universitaire fictif : le joueur endosse le rôle du surveillant d'examen et doit démasquer l'auteur d'un incident (par exemple la fuite d'un sujet d'examen). Le jeu génère des affaires à solution unique, règle leur difficulté et explique chaque déduction. Projet M1 MIAGE Apprentissage (Paris Nanterre).

**Page de projet : https://cluedo-m1.github.io/cluedo/** · Dossier de projet : [`doc/dossier.md`](doc/dossier.md) (PDF sur la page de projet et dans chaque release) · Règles de travail avec l'IA : [`CLAUDE.md`](CLAUDE.md).

## Features

| Version | Feature | Algorithmes | Fiche |
|---|---|---|---|
| v0.1.0 | Affaire tirée sous contraintes (Steven) | Satisfaction de contraintes (CSP / backtracking) | [fiche](doc/features/v0.1.0-F1-affaire-sous-contraintes.md) |
| v0.1.0 | Moteur de déduction (Rafael) | Propagation de contraintes (AC-3) et retour arrière | [fiche](doc/features/v0.1.0-F2-moteur-deduction.md) |
| v0.1.0 | Graphe spatio-temporel du campus (Ilies) | Cheminement sur graphe orienté horodaté | [fiche](doc/features/v0.1.0-F3-graphe-campus.md) |
| v0.1.0 | Filtrage d'hypothèses (Nathan) | Dénombrement des scénarios compatibles (énumération par retour arrière) | [fiche](doc/features/v0.1.0-F4-filtrage-hypotheses.md) |
| v0.2.0 | Enquête du jour (Steven) | Distance de Jaccard et génération par rejet | [fiche](doc/features/v0.2.0-F1-enquete-du-jour.md) |
| v0.2.0 | Évaluation de la difficulté (Rafael) | Profondeur d'arbre de preuve | [fiche](doc/features/v0.2.0-F2-evaluation-difficulte.md) |
| v0.2.0 | Campus du jour (Ilies) | Kruskal et Union-Find | [fiche](doc/features/v0.2.0-F3-campus-du-jour.md) |
| v0.2.0 | Score comparé au meilleur possible (Nathan) | Parcours en largeur des sous-ensembles d'indices | [fiche](doc/features/v0.2.0-F4-score-optimal.md) |
| v1.0.0 | Génération à difficulté cible (Steven) | Recherche locale (recuit simulé) | |
| v1.0.0 | Explication pas à pas de la solution (Rafael) | Extraction et linéarisation de preuve | |
| v1.0.0 | Itinéraire du coupable, à valider (Ilies) | Chemin sous contraintes de temps | |
| v1.0.0 | Classement des joueurs (Nathan) | Cote Elo | |

## État de la v0.2.0

| Attendu | État |
|---|---|
| Une feature par étudiant | Les quatre features sont intégrées |
| Conteneurisation | `docker compose --profile app up --build -d` |
| Intégration continue | Build, tests du back et du front, démarrage des conteneurs |
| Qualité | Codecov et SonarCloud |
| Dossier de projet | `doc/dossier.md`, compilé en PDF par `make -C doc` |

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

## Lancer avec Docker

```bash
docker compose --profile app up --build -d   # base, API et front
docker compose --profile app down
```

## Démonstration : la v0.2.0

- Affaire du jour : http://localhost:4200/generation
- Campus du jour et trajets : http://localhost:4200/trajets
- Accusation finale et score : http://localhost:4200/enquetes/2
- Difficulté d'une enquête : `POST /api/v1/deduction/difficulte` dans Swagger UI

## Démonstration : le moteur de déduction

Avec le back lancé (`./gradlew bootRun --args='--spring.profiles.active=h2,demo'`), cette requête soumet une enquête à deux variables, élimine deux suspects, et demande combien de solutions restent :

```bash
curl -s -X POST http://localhost:8080/api/v1/deduction/resoudre \
  -H 'Content-Type: application/json' \
  -d '{"variables":{"Coupable":["Alice","Bob","Chloe"],"Lieu":["imprimante","serveur"]},
       "indices":[{"type":"EXCLUSION","variable":"Coupable","valeur":"Alice"},
                  {"type":"EXCLUSION","variable":"Coupable","valeur":"Chloe"}]}'
```

Réponse attendue (200) : `nombreSolutions` vaut 2 (Bob, avec l'un ou l'autre lieu) et le domaine de `Coupable` est réduit à `["Bob"]`. Une variable inconnue donne un 400, des indices contradictoires un 422.

Dans le front (http://localhost:4200), le bouton « Résoudre l'enquête » rejoue une enquête de référence.

## Documentation

- [Dossier de projet](doc/dossier.md) : projet, plan des features, architecture, protocole IA.
- [Fiches de features](doc/features/) : une fiche par feature, avec l'algorithme, les tests et la part IA.
- [`doc/part-ia/equipe-v0.2.0.json` (v0.2.0)](doc/part-ia.json) : part IA déclarée par compétence (araignée du dossier).
- [`CLAUDE.md`](CLAUDE.md) et [`CONTRIBUTING.md`](CONTRIBUTING.md) : règles de travail.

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

L'araignée « part IA / part humaine » est générée depuis `doc/part-ia/equipe-v0.2.0.json` (v0.2.0) à chaque compilation.

## Livrer une version

Pousser un tag suffit : la CI construit l'application et la documentation, puis publie la release avec le jar et `dossier.pdf`.

```bash
git tag -a v0.2.0 -m "Livraison v0.2.0" && git push origin v0.2.0
```

## Équipe

| Membre | GitHub | Feature v0.1.0 | Feature v0.2.0 |
|---|---|---|---|
| Steven Kamel | [@Stevenkml](https://github.com/Stevenkml) | Affaire tirée sous contraintes | Enquête du jour |
| Rafael Rodrigues | [@rdsrafa](https://github.com/rdsrafa) | Moteur de déduction | Évaluation de la difficulté |
| Ilies Hamadene | [@Deep0315](https://github.com/Deep0315) | Graphe spatio-temporel du campus | Campus du jour |
| Nathan Eullaffroy | [@neullaffroy](https://github.com/neullaffroy) | Filtrage d'hypothèses | Score comparé au meilleur possible |

## Contribuer

Voir [CONTRIBUTING.md](CONTRIBUTING.md) et [CLAUDE.md](CLAUDE.md).

## Licence

[Apache 2.0](LICENSE)
