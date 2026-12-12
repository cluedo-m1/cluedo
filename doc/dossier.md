---
title: "PROCTOR"
subtitle: "Dossier de projet — M1 MIAGE Apprentissage — R2 : dossier d'évolution v0.1.0"
author: "Nathan EULLAFFROY, Rafael RODRIGUES, Ilies HAMADENE, Steven KAMEL"
date: "1er décembre 2026"
geometry: margin=2cm
fontsize: 11pt
---

# Équipe, comptes développeurs et dépôt

| Membre | Compte GitHub | Email des commits |
|---------|---------|--------------|
| Nathan EULLAFFROY | @neullaffroy | 46014811@parisnanterre.fr |
| Rafael RODRIGUES | @rdsrafa  | rafi.rodrigues10@gmail.com |
| Ilies HAMADENE | @Deep0315 | deardeep91230@gmail.com |
| Steven KAMEL | @Stevenkml | 43005976@parisnanterre.fr |

Dépôt unique pour les quatre couches : https://github.com/cluedo-m1/cluedo.
Chaque membre a vérifié que l'email de ses commits est associé à son compte GitHub.
Organisation : chacun porte un domaine du plan des features et livre une feature complète par version, de la BD au front ; chaque pull request est relue par un autre membre avant fusion.

# Projet et caractère innovant

## 2.1. Mise en contexte

PROCTOR est un jeu d'enquête de déduction, inspiré du Cluedo : les joueurs cherchent à découvrir qui a commis un incident, en déduisant la vérité à partir des indices disponibles. Le *proctor* est le surveillant d'examen : celui qui observe, relève les anomalies et démasque les tricheurs. Le joueur endosse ce rôle sur le campus, par exemple face à la fuite d'un sujet d'examen, et doit confronter les déplacements et les témoignages pour démasquer qui ment.

Notre projet reprend ce principe à l’échelle de la faculté. Le jeu propose d’enquêter sur des situations inspirées de problématiques que nous avons rencontrées au cours de nos études.

L’année dernière, dans un cours de programmation orientée objet, un sujet d’examen a fuité, ce qui nous a obligés à repasser l’épreuve. Cet événement constitue un exemple de scénario que notre jeu pourrait proposer.

Les joueurs devront mener leur enquête en déterminant, à partir des indices, qui a pu accéder à certains lieux ou équipements : une salle, une imprimante ou encore un serveur. Le tout se déroule dans un environnement interactif, au sein d’un campus fictif.

## 2.2. Objectif et problématique

L’objectif du projet est de créer un jeu d’enquête interactif capable de générer automatiquement des scénarios cohérents, tout en permettant aux joueurs de progresser grâce aux indices et aux explications fournies. Le but est de revisiter ce jeu pour l'adapter à un contexte universitaire, et surtout à celui de notre master MIAGE.

**Rejouabilité.** Un joueur doit pouvoir enchaîner de nombreuses parties sans rencontrer deux fois la même affaire. Trois choses y contribuent : la génération automatique d'affaires (Steven), la difficulté réglable et l'affaire du jour (Steven, Nathan), et l'exigence d'une solution unique, qui garantit que chaque partie est équitable.

**Positionnement.** Un autre groupe de la promotion, MindCrime, travaille aussi sur un jeu d'enquête et nous nous en sommes distingués après discussion avec eux. MindCrime prévoit deux modes, dont un où le joueur incarne un suspect et où le moteur joue le détective. PROCTOR n'a qu'un seul rôle, celui du surveillant qui enquête, et concentre son effort sur la preuve : la **vérification** qu'une affaire n'a qu'une solution, une **difficulté réglable** et l'**explication formelle** de chaque déduction, étendue jusqu'à l'extraction d'une preuve linéarisée en v1.0.0. Notre campus fictif et nos incidents sont propres à la vie universitaire.

**Problématique :**

> Comment générer automatiquement des enquêtes cohérentes, à solution unique et de difficulté maîtrisée, puis expliquer chaque déduction, dans des situations proches du quotidien d’un campus ?

## 2.3. Ce qui rend notre projet innovant

### 2.3.1. Une seule bonne réponse

Dans les énigmes conçues manuellement, il peut arriver que plusieurs coupables soient possibles, ou qu’aucune solution ne soit correcte.

Notre programme vérifie chaque enquête avant de la proposer au joueur. Il s’assure qu’elle possède exactement une solution et que les indices disponibles permettent de la retrouver.

### 2.3.2. Chaque déduction est expliquée

Lorsque le joueur se trompe ou rencontre une difficulté, le jeu ne se contente pas d’indiquer que sa réponse est fausse.

Il **analyse** l'état de ses connaissances : quelles possibilités il a déjà éliminées, lesquelles restent, quelle déduction lui manque. Puis il présente le raisonnement étape par étape, c'est-à-dire la suite d'inférences qui mène des indices à la solution unique.

Un indice n'est pas une fonction de la réponse du joueur, et il ne la révèle pas. Il est calculé à partir de **l'état courant des possibles** : on choisit l'information qui réduit le plus l'incertitude restante sans désigner le coupable. Le jeu devient ainsi un outil pour développer ses capacités de déduction.

### 2.3.3. Un campus fictif, des incidents réalistes

L’histoire se déroule dans une faculté imaginaire peuplée de personnages inventés.

Les enquêtes s’inspirent de situations réalistes pouvant survenir dans un environnement universitaire, comme une fuite de sujet d’examen, une intrusion sur un serveur ou la disparition de matériel.

### 2.3.4. Une difficulté réglable

Le jeu doit pouvoir proposer des enquêtes de difficultés différentes.

Il peut notamment intégrer de fausses pistes, avec des suspects qui semblent coupables sans l’être. Cela rend les enquêtes plus réalistes et plus stimulantes, tout en conservant une solution unique.

# Scénarios d'usage

1. En tant que joueur ou joueuse, je lance une nouvelle enquête. L'application génère automatiquement une affaire sous contraintes et vérifie, avant de me la proposer, qu'elle possède exactement une solution unique et qu'elle peut toujours être résolue grâce aux indices fournis.

2. En tant que joueur ou joueuse, je formule des hypothèses sur le suspect, le lieu et l'objet de l'incident. L'application met à jour dynamiquement la liste des possibles en éliminant les pistes incompatibles avec les indices déjà recueillis.

3. En tant que joueur ou joueuse, bloqué(e) dans mon enquête, je demande un indice. L'application me fournit un indice adaptatif calculé pour maximiser le gain d'information sans me donner directement la solution.

4. En tant que joueur ou joueuse, après avoir soumis ma conclusion (ou en cas d'erreur), je demande l'explication du raisonnement. L'application m'affiche la démonstration étape par étape du chemin logique menant à la solution unique.

5. En tant que joueur ou joueuse, j'explore le campus virtuel en consultant la carte et les déplacements horodatés des suspects, puis je croise les témoignages pour repérer les mensonges et les incohérences de planning. L'application contrôle la cohérence spatio-temporelle de chaque trajet à partir des temps de parcours du graphe du campus, et signale toute impossibilité physique de déplacement pour identifier un témoignage mensonger.

6. En tant qu'enseignant ou enseignante, je saisis une série d'indices ou de contraintes sur un incident de campus. L'application vérifie automatiquement que l'enquête est solvable, possède exactement une seule solution et génère une explication complète.

# Plan des features

Une feature a un effet sur la BD, le back, l'API REST et le front. Chaque feature est portée par une seule personne et repose sur un algorithme identifié.

| Version | Steven (Génération) | Rafael (Solveur) | Ilies (Monde) | Nathan (Joueur) |
|------|-----------|-----------|-----------|-----------|
| v0.1.0 24/11 | Affaire tirée sous contraintes — Satisfaction de contraintes (CSP / Backtracking) | Moteur de déduction — Propagation de contraintes (AC-3) et retour arrière | Graphe spatio-temporel du campus — Cheminement sur graphe orienté horodaté | Filtrage d'hypothèses — Dénombrement des scénarios compatibles (énumération par retour arrière) |
| v0.2.0 08/12 | Indices minimaux à solution unique — Réduction d'ensemble minimal (Unsat Core / Hill-Climbing) | Évaluation de la difficulté — Calcul de profondeur d'arbre de preuve logique | Témoignages et mensonges réfutables — Détection d'incohérences par logique modale | Indice adaptatif — Gain d'information (Entropie de Shannon) |
| v1.0.0 19/01 | Génération à difficulté cible — Recherche locale (Recuit simulé) | Explication pas à pas de la solution — Extraction et linéarisation de preuve formelle | Génération procédurale des plans — Partitionnement binaire d'espace (BSP) | Affaire du jour et score optimal — Plus court chemin dans l’espace des indices (parcours en largeur) |

## F1 : Affaire tirée sous contraintes (v0.1.0)

Cette feature a été réalisée par Steven KAMEL.

### Besoin

Automatiser la génération d'enquêtes cohérentes et variées,
possédant exactement une solution, dans un environnement
universitaire fictif.

La création manuelle est complexe car elle nécessite de vérifier
la cohérence entre les suspects, les lieux, les horaires,
les moyens d'accès et les indices.

### Scénarios d'usage

- En tant que joueur, je génère une nouvelle enquête afin de
  disposer d'une affaire à résoudre.
- En tant que joueur, je consulte les suspects, les lieux et
  les indices afin de mener mon investigation.

### Modèle

L'entité pivot est `Enquete`.

| Élément | Rôle |
|---|---|
| Enquete | Regroupe les données de l'affaire |
| Suspect | Personne, autorisations et horaires de présence |
| Lieu | Emplacement et conditions d'accès |
| Indice | Contrainte accompagnée d'une description |
| Solution | Affectation correcte des quatre variables |
| Horaire | Créneau temporel |
| MoyenAcces | Badge, clé ou accès libre |

Les quatre variables du CSP sont le coupable, le lieu,
l'horaire et le moyen d'accès.

Un indice contient une variable, un opérateur, une valeur
et une description. La génération utilise l'opérateur `DIFFERENT`.

#### Invariants

- La solution appartient aux domaines proposés.
- Le coupable est présent à l'heure de l'incident.
- Le moyen d'accès est compatible avec le suspect et le lieu.
- Tous les indices sont compatibles avec la solution.
- Chaque enquête générée possède exactement une solution.
- La solution secrète n'est pas exposée par l'API.

Les contraintes sont vérifiées dans le domaine métier.
L'unicité est contrôlée avant la persistance.

### Algorithme

#### Principe

Le backtracking affecte progressivement une valeur à chaque
variable. Lorsqu'une contrainte n'est pas respectée, il abandonne
la branche et revient au choix précédent.

L'ordre des valeurs est mélangé à l'aide d'une graine
pseudo-aléatoire (seed), permettant de reproduire une génération.

Une fois la solution trouvée, des indices sont construits
pour éliminer les valeurs alternatives. Un vérificateur
indépendant de la F2 contrôle l'unicité de la solution.

#### Pseudo-code

```text
rechercherSolution(affectation):
    Si toutes les variables sont renseignées :
        Retourner la solution

    Pour chaque valeur de la variable suivante :
        Affecter la valeur

        Si les contraintes sont respectées :
            Rechercher récursivement une solution
            Si une solution est trouvée :
                Retourner la solution

        Annuler l'affectation

    Retourner un échec
```

La génération complète suit les étapes suivantes :

1. Valider et mélanger les domaines.
2. Rechercher une solution par backtracking.
3. Générer les indices compatibles.
4. Vérifier qu'il existe exactement une solution.
5. Enregistrer et retourner l'enquête.

Si aucune solution valide n'est trouvée, la génération échoue.

#### Exemple

Avec quatre suspects, trois lieux, trois horaires et trois
moyens d'accès, il existe initialement 108 combinaisons.

Thomas possède un badge mais pas de clé. Le backtracking
rejette donc le secrétariat, qui nécessite une clé.
Il rejette également 9 h si Thomas est absent à cet horaire.

Une solution possible est :

- Coupable : Thomas
- Lieu : salle informatique
- Horaire : 10 h
- Moyen d'accès : badge

Les indices sont ensuite générés et leur capacité à garantir
une solution unique est vérifiée.

#### Complexité

Soit n le nombre de variables, d la taille maximale
des domaines et k le nombre d'indices.

- Backtracking : O(d^n) en temps dans le pire des cas,
  hors coût de vérification des contraintes.
- Mémoire auxiliaire : O(n) pour la récursion,
  hors stockage des domaines et des indices.
- Vérification exhaustive de l'unicité : O(k × d^n)
  dans le pire des cas, pour des contraintes de coût constant.

Le backtracking réduit l'espace exploré en éliminant
les affectations partielles incompatibles.

#### Structures de données

- Listes pour les domaines et les indices.
- Ensembles pour les autorisations et les présences.
- Énumérations pour les horaires, les accès et les opérateurs.
- Objets métier immuables.

#### Alternatives écartées

- Tirage aléatoire simple : risque de générer des combinaisons
  invalides et de multiplier les tentatives.
- Recherche exhaustive comme algorithme principal :
  absence d'élimination anticipée des branches.
- Minimisation des indices : prévue pour la v0.2.0.

### Impact sur les couches

- **BD** : migration `V2__generation_enquetes.sql`.
  Persistance des enquêtes, domaines, indices et solutions
  dans neuf tables relationnelles.

- **Back** : module `generation` en architecture hexagonale.
  - `domain` : modèle métier et algorithmes.
  - `application` : services et ports.
  - `adapter/out/persistence` : persistance JPA et JDBC.
  - `adapter/in/web` : contrôleur REST et DTO.
  - `config` : configuration Spring Boot.

- **API** :
  - `POST /api/v1/enquetes` : génération (201).
  - `GET /api/v1/enquetes/{id}` : consultation (200 ou 404).
  - 400 : requête invalide.
  - 422 : génération impossible.

  La solution secrète n'est pas incluse dans les réponses.

- **Front** : écran Angular accessible via `/generation`,
  permettant de générer une enquête et d'afficher ses données
  et ses indices.


### Limites connues

- Les indices générés utilisent actuellement uniquement
  l'opérateur `DIFFERENT`.
- Le nombre d'indices générés n'est pas encore optimisé.
  La recherche d'un ensemble minimal d'indices garantissant
  une solution unique est prévue pour la v0.2.0.
- La difficulté des enquêtes n'est pas encore paramétrable.
  La génération à difficulté cible est prévue pour la v1.0.0.
- Le module de génération possède son propre vérificateur
  d'unicité. Son intégration avec le moteur de déduction
  de la F2 est prévue pour la v0.2.0.
- Le temps de calcul peut augmenter avec la taille des
  domaines en raison de la complexité exponentielle
  du backtracking dans le pire des cas.


### Critères d'acceptation

- Le joueur peut générer une nouvelle enquête à la demande.
- La solution respecte toutes les contraintes métier.
- Les indices générés sont compatibles avec la solution.
- Chaque enquête possède exactement une solution.
- L'enquête générée est enregistrée en base de données
  et peut être consultée ultérieurement.
- La solution secrète n'est pas exposée par l'API REST.
- Une erreur est retournée lorsqu'aucune solution valide
  ne peut être générée.
- Une génération utilisant les mêmes données et la même
  graine permet de reproduire la même affaire.



### Tests

| Classe de test | Nombre |
|---|---:|
| GenerateurEnqueteTest | 8 |
| GenerateurIndicesTest | 4 |
| GenerateurAffaireTest | 8 |
| ValidateurDomainesTest | 7 |
| VerificateurUniciteTest | 6 |
| EnquetePersistenceAdapterTest | 3 |
| GenerationControllerTest | 5 |
| Generation (Angular) | 5 |
| **Total** | **46** |

Les tests vérifient les contraintes, l'unicité, la
reproductibilité, la persistance, l'API et l'interface Angular.

Commandes de validation réussies :

- `./gradlew build`
- `npm run build`
- `npm test -- --watch=false`

La communication entre Angular et Spring Boot a également
été vérifiée manuellement.


#### Couverture des tests (JaCoCo)

La couverture des tests a été mesurée le 1er décembre 2026
sur la branche `develop`, après l'intégration des quatre features.

| Couche de la F1 | Instructions | Branches |
|---|---:|---:|
| Domaine métier | 97 % | 91 % |
| API REST | 94 % | 100 % |
| Services applicatifs | 77 % | N/A |
| Persistance | 98 % | 100 % |
| Configuration | 100 % | N/A |

Le domaine métier, qui contient les algorithmes de génération
et de vérification de l'unicité, atteint une couverture de
97 % des instructions et de 91 % des branches.

Sur les 196 lignes du domaine métier, 192 sont couvertes.
Les 26 méthodes et les 15 classes comptabilisées par JaCoCo
sont également couvertes.

La commande suivante a été exécutée avec succès :

`./gradlew clean test jacocoTestReport`

Une amélioration possible consiste à renforcer la couverture
des services applicatifs, actuellement de 77 %.

### Part IA / part humaine

| Compétence | Part IA | Plafond |
|---|---|---|
| Idéation | 20 % | 30 % |
| Conception | 30 % | 30 % |
| Spécification | 40 % | 40 % |
| Algorithmique | 20 % | 30 % |
| Validation | 20 % | 20 % |
| Code | 70 % | 70 % |
| Tests | 50 % | 60 % |
| CI/CD | 0 % | 80 % |
| Rédaction | 65 % | 70 % |
| Débogage | 70 % | 70 % |



L'intelligence artificielle a été utilisée comme outil
d'assistance pendant le développement de cette feature.

Pour la partie algorithmique, j'ai étudié le fonctionnement
du CSP et du backtracking afin de comprendre la recherche
d'une solution et la vérification de son unicité.

L'IA m'a principalement accompagné dans l'implémentation
du code, la résolution des erreurs, l'identification des
cas de test.

J'ai exécuté les tests et analysé le rapport JaCoCo afin
de vérifier la couverture du code et d'identifier les
parties pouvant être améliorées.


### Araignée part IA / part humaine

![Part IA par compétence : F1 Affaire sous contrainte](part-ia/f1-affaire-sous-contrainte.svg)

### Diagramme de classe

![Diagramme de classe du module Affaire tirée sous contraintes (F1)](outils/f1-diagramme-classe.jpeg)


Le diagramme de classes présente l'organisation du module
de génération selon une architecture hexagonale.

- Le domaine contient les entités métier, les contraintes
  et les algorithmes de génération.
- La classe `GenerateurAffaire` recherche une solution
  respectant les contraintes par backtracking.
- La classe `GenerateurIndices` construit les indices
  compatibles avec la solution.
- La classe `VerificateurUnicite` vérifie que l'enquête
  possède exactement une solution.
- La classe `GenerateurEnquete` coordonne les différentes
  étapes de la génération.
- Les ports et les adaptateurs permettent de séparer
  la logique métier de la persistance et de l'API REST.

Cette séparation facilite les tests unitaires, la maintenance
et les évolutions prévues dans les prochaines versions.


## F2 : Moteur de déduction (v0.1.0)

Cette feature a été réalisée par Rafael RODRIGUES.

### Besoin

Pour concevoir cette feature, je suis parti de trois questions.

**Quel est le problème de l'utilisateur ?** Dans un jeu d'enquête, un joueur dispose d'une liste d'indices et veut savoir ce qui reste possible : qui peut encore être coupable, dans quel lieu, avec quel objet. Les indices sont censés se compléter pour mener à une conclusion cohérente. Un enseignant qui écrit sa propre enquête a un besoin voisin : être certain que ses indices ne se contredisent pas et qu'ils conduisent à une seule solution. C'est la brique de vérification derrière l'engagement du projet : « une seule bonne réponse ».

**Pourquoi est-ce difficile à la main ?** Chaque indice retire des possibilités, et ces retraits se répercutent les uns sur les autres : éliminer un lieu peut éliminer un suspect, ce qui peut à son tour en éliminer un autre. L'espace des combinaisons (suspects × lieux × objets) devient vite trop grand pour être parcouru mentalement, et on n'est jamais sûr de n'avoir rien oublié. Un oubli donne une enquête qui paraît résolue alors qu'elle admet plusieurs solutions, ou aucune.

**Que fait l'outil ?** Il part de toutes les possibilités et applique les indices pour retirer celles qui sont impossibles. Il signale les indices contradictoires, puis dit si l'enquête a zéro, une ou plusieurs solutions. Le joueur voit ainsi, après chaque indice, ce qui reste possible.

### Scénarios d'usage

- *En tant que joueur ou joueuse*, je saisis des indices sur un incident **afin de** voir la liste des possibles se réduire et de vérifier que l'enquête est solvable et possède exactement une solution (scénarios 2 et 6 du dossier).
- *En tant qu'enseignant ou enseignante*, j'envoie des indices contradictoires **afin d'être averti** que mon enquête n'a pas de solution, avant de la proposer aux étudiants (scénario 6 du dossier).

### Modèle

Le module `solveur` définit son propre modèle, sans importer celui des autres features :

- **`Variable`** : un nom (ex. `Coupable`) et son **domaine**, l'ensemble des valeurs encore possibles.
- **`Contrainte`** : deux variables X et Y, une règle qui dit si un couple de valeurs `(vx, vy)` est compatible, et une description lisible (qui servira à expliquer les déductions en v1.0.0). `inverse()` renvoie la même contrainte vue de Y vers X.
- **`Indice`** (interface scellée) et ses deux formes, qui décrivent les indices comme des données, ce qui permet de les recevoir en JSON :
  - `Exclusion(variable, valeur)` : « la variable n'est pas cette valeur » ;
  - `Implication(variableX, valeurX, variableY, valeursAutoriseesY)` : « si X vaut `valeurX`, alors Y est parmi ces valeurs ».
- **`Resultat`** : le nombre de solutions (0, 1, ou 2 pour « plusieurs ») et les domaines restants par variable.

Invariants :

- Pendant la propagation, un domaine ne fait que diminuer. Il ne grandit que lors d'une restauration explicite (retour arrière).
- Un domaine n'est modifié que par `retirer`, `fixer` et `restaurer` de `Variable` : `getDomaine()` renvoie une vue en lecture seule.
- Le constructeur de `Variable` copie l'ensemble reçu, et `sauvegarder()` renvoie une copie indépendante : modifier un domaine ne modifie jamais une sauvegarde.

Lien avec l'entité pivot : le moteur est volontairement indépendant. Son modèle est de la donnée brute (noms et valeurs) que l'intégration avec les autres features traduira. Ce branchement est prévu en v0.2.0.

### Algorithme

**1. Propagation de contraintes (AC-3).**
Une valeur de X est **supportée** par une contrainte si, dans le domaine de Y, il existe au moins une valeur compatible avec elle. `revise(X, Y)` retire du domaine de X toute valeur sans support et renvoie `true` si le domaine a changé.

AC-3 range tous les arcs (chaque contrainte dans les deux sens) dans une file, puis répète : il prend un arc et appelle `revise`. Si le domaine de X a changé, les valeurs d'autres variables qui s'appuyaient sur X ont peut-être perdu leur support : les arcs qui pointent vers X sont donc remis dans la file. Si un domaine devient vide, l'enquête est incohérente et l'algorithme s'arrête avec un échec. Quand la file est vide, le problème est cohérent d'arc.

Exemple (enquête de référence) : `Coupable = {Alice, Bob, Chloé}`, `Lieu = {salle, imprimante, serveur}`. Les indices sont : « le lieu n'est pas la salle » (qui ramène `Lieu` à `{imprimante, serveur}`), « Alice n'a accès qu'à la salle » et « Chloé n'a accès qu'à la salle ».

- `revise(Coupable, Lieu)` avec la règle d'Alice : Alice n'a aucun lieu compatible, elle est retirée. Bob et Chloé restent (la règle ne les concerne pas). `Coupable` a changé : les arcs qui pointent vers lui sont remis dans la file.
- `revise(Coupable, Lieu)` avec la règle de Chloé : Chloé est retirée. `Coupable = {Bob}`.
- `revise(Lieu, Coupable)` : Bob est compatible avec les deux lieux, rien n'est retiré. La file se vide.

Résultat : `Coupable = {Bob}`, `Lieu = {imprimante, serveur}`.

**2. Pourquoi AC-3 ne suffit pas.**
AC-3 réduit les domaines mais ne choisit pas : ici `Lieu` reste à deux valeurs. Des domaines non vides ne prouvent pas qu'il existe une solution complète, et des domaines à plusieurs valeurs ne disent pas combien il y a de solutions. Pour les compter et vérifier leur unicité, il faut explorer les choix.

**3. Retour arrière.**
`compterSolutions` fonctionne ainsi :

1. Lancer AC-3. En cas d'échec, ou si un domaine est vide : 0 solution.
2. Si tous les domaines sont des singletons, c'est une solution complète : on renvoie 1.
3. Sinon, choisir une variable dont le domaine a plus d'une valeur. Pour chaque valeur de ce domaine : **sauvegarder** les domaines de toutes les variables, **fixer** la variable à cette valeur, **compter récursivement**, puis **restaurer** les domaines.
4. S'arrêter dès qu'on atteint 2 solutions.

La sauvegarde est indispensable : AC-3 retire des valeurs dans des `Variable` partagées par toutes les contraintes. Sans restauration, les retraits d'un essai fausseraient les essais suivants. Le plafond à 2 suffit pour distinguer 0, 1 et « plusieurs », et évite d'énumérer toutes les solutions.

Suite de l'exemple : `Lieu = {imprimante, serveur}`. Le retour arrière choisit `Lieu`, essaie `imprimante` (tous les domaines sont des singletons : 1 solution), restaure, essaie `serveur` (1 solution). Total 2 : l'enquête a **plusieurs** solutions. Avec l'indice supplémentaire « Bob n'a accès qu'à l'imprimante », AC-3 retire `serveur` de `Lieu` et il ne reste qu'une solution.

**4. Complexité et alternatives.**

- AC-3 : O(e · d³) en temps pour e arcs et des domaines d'au plus d valeurs (un arc peut être remis dans la file au plus d fois, et `revise` coûte O(d²)). Mémoire en O(e + n·d) pour n variables.
- Retour arrière : exponentiel au pire cas (jusqu'à d^n), mais fortement élagué car AC-3 retire des valeurs avant chaque choix. Chaque niveau de récursion garde une sauvegarde des domaines, soit O(n·d) de mémoire par niveau.
- Alternative écartée : énumérer toutes les combinaisons puis vérifier chaque indice. Elle n'élague rien : le coût est toujours d^n, y compris quand une contradiction apparaît très tôt.
- Structures de données : `LinkedHashSet` pour les domaines (ordre stable, tests déterministes), `ArrayDeque` pour la file d'arcs, `Map` pour les sauvegardes.

### Impact sur les couches

- **BD** : aucune migration en v0.1.0. Le moteur est sans état : les indices arrivent dans la requête et le résultat est calculé à la volée, rien n'est stocké. Le stockage des enquêtes viendra avec l'intégration des autres features.
- **Back** : module `solveur`.
  - `domain` : `Variable`, `Contrainte`, `Exclusion`, `Implication`, `Indice`, `Resultat`, `Ac3`, `RetourArriere`, `EnqueteInvalideException`, `EnqueteIncoherenteException`.
  - `application` : port `ResoudreEnqueteUseCase` et service `ResoudreEnqueteService`.
  - `adapter/in/web` : `DeductionController`, DTO, `ErreursWebHandler`.
  - `config` : `SolveurConfiguration`.
- **API** : `POST /api/v1/deduction/resoudre` : 200 (résultat), 400 (variable ou type d'indice inconnu), 422 (indices contradictoires, aucune solution).
- **Front** : écran Angular avec un bouton « Résoudre l'enquête » qui affiche le nombre de solutions et les valeurs encore possibles par variable.



- 

### Limites connues

- Seules des contraintes binaires (entre deux variables) et des exclusions (sur une variable) sont gérées.
- Le comptage s'arrête à 2 : on distingue « 0 », « 1 » et « plusieurs », pas le nombre exact.
- Pas de persistance : les enquêtes ne sont pas sauvegardées.
- L'écran utilise une enquête fixe, sans formulaire de saisie.
- Pas encore branché sur le générateur d'affaires (F1) ni sur le filtrage d'hypothèses (F4) : l'intégration est prévue en v0.2.0.
- Pistes : formulaire de saisie des indices, explication de chaque déduction à partir de la description des contraintes (v1.0.0), évaluation de la difficulté (v0.2.0), comptage exact des solutions.

### Tests

23 tests pour le module `solveur`, tous verts :

| Classe | Tests | Ce qu'elle vérifie |
|---|---|---|
| `VariableTest` | 6 | retrait, domaine vide, sauvegarde, restauration, `fixer` |
| `ContrainteTest` | 2 | la règle d'autorisation |
| `Ac3Test` | 5 | `revise` (3 cas), `ac3` incohérent, enquête de référence |
| `RetourArriereTest` | 3 | 0, 1 et plusieurs solutions |
| `ResoudreEnqueteServiceTest` | 4 | cas nominaux, variable inconnue, enquête incohérente |
| `DeductionControllerIT` | 3 | API : 200, 400, 422 |

Les tests ont été vérifiés en cassant volontairement le code : remplacer la copie par le domaine lui-même dans `sauvegarder` fait échouer le test d'indépendance de la sauvegarde.

### Part IA / part humaine

La conception de l'algorithme (AC-3 puis retour arrière) vient du plan du dossier de lancement ; le découpage en couches du module, le format des indices (données plutôt que fonctions) et les DTO ont été proposés avec l'aide de l'IA. Les corps de `revise` et d'`ac3`, le service, le contrôleur et l'écran ont été écrits par l'étudiant à partir de squelettes et de corrections commentées. Le retour arrière a été guidé de plus près (structure et expressions manquantes fournies). `VariableTest` et le premier test de `ContrainteTest` ont été fournis par l'IA ; les autres tests ont été écrits par l'étudiant à partir de cas proposés.

| Compétence | Part IA | Plafond |
|---|---|---|
| Idéation | 20 % | 30 % |
| Conception | 40 % | 30 % |
| Spécification | 30 % | 40 % |
| Algorithmique | 40 % | 30 % |
| Validation | 10 % | 20 % |
| Code | 65 % | 70 % |
| Tests | 50 % | 60 % |
| CI/CD | 0 % | 80 % |
| Rédaction | 70 % | 70 % |
| Débogage | 70 % | 70 % |

Les dépassements concernent la conception et l'algorithmique. En conception, l'IA a proposé l'architecture en couches du module ainsi que le format des indices, que j'ai ensuite validés. En algorithmique, elle m'a fourni le principe, les squelettes et une partie de la structure du retour arrière.

Pour l'implémentation, j'ai privilégié une approche guidée par TODO : l'IA me détaillait les étapes et les principes à appliquer, puis je réalisais le code et les tests. Lorsque des erreurs apparaissaient, j'essayais d'abord de les comprendre et de les déboguer moi-même, avant de demander une aide complémentaire. Cette démarche visait à comprendre le fonctionnement et les conséquences de mes choix plutôt qu'à simplement obtenir une solution fonctionnelle.

### Araignée part IA / part humaine

![Part IA par compétence : F2 Moteur de déduction](part-ia/f2-moteur-deduction.svg)

### Diagramme de classe

![Diagramme de classe du module solveur (F2)](outils/f2-diagramme-classe.png)
## F3 : Graphe spatio-temporel du campus (v0.1.0)

Cette feature a été réalisée par Ilies HAMADENE.

### Besoin

Le joueur doit pouvoir déterminer si un suspect a physiquement pu se déplacer entre deux lieux du campus dans le temps écoulé entre deux observations.

Ce problème est difficile à résoudre manuellement, car le chemin le plus court peut passer par plusieurs bâtiments intermédiaires. Le joueur doit donc pouvoir s'appuyer sur un calcul automatique de la durée minimale du trajet pour repérer les déplacements impossibles.

### Scénarios d'usage

- En tant que joueur ou joueuse, j'explore la carte du campus et les déplacements horodatés des suspects afin de repérer les impossibilités physiques de trajet.

- En tant que joueur ou joueuse, je compare deux observations d'un même suspect afin de savoir s'il a eu suffisamment de temps pour rejoindre le lieu suivant.

### Modèle

Le modèle repose sur un graphe représentant le campus :

- Lieu (Sommet) : représente un bâtiment du campus (BU, amphi, laboratoire, restaurant, etc.).
- Connexion (Arc) : représente un déplacement possible d'un lieu vers un autre, avec une durée associée en minutes.
- Observation : représente la présence d'un suspect dans un lieu à un instant précis.
- Suspect : entité à laquelle sont associées les différentes observations.

Entité pivot : le suspect, car on analyse ses observations successives pour vérifier la cohérence de ses déplacements.

Invariants (règles toujours vraies) :

- Les durées des connexions sont strictement positives.
- Chaque observation possède un lieu et un horodatage.
- Un déplacement est impossible si la durée minimale du trajet est supérieure au temps écoulé entre deux observations.
- Si les deux observations concernent le même lieu, le déplacement est considéré comme possible.
- Si aucun chemin ne relie les deux lieux, le déplacement est impossible.
- Une connexion a toujours un bâtiment de départ et un bâtiment d'arrivée.
- Une connexion relie deux bâtiments différents.

### Algorithme

Algorithme choisi : Dijkstra avec une file de priorité (PriorityQueue en Java).

Dijkstra permet de calculer le chemin le plus court entre deux lieux en tenant compte des durées différentes de chaque connexion.

Principe :

- On initialise la distance du lieu de départ à 0 et celle des autres lieux à l'infini.
- On sélectionne le lieu non traité ayant la distance la plus faible grâce à une file de priorité.
- On actualise les distances des lieux voisins si un chemin plus court est trouvé.
- On répète jusqu'à atteindre le lieu d'arrivée ou jusqu'à ce qu'il n'y ait plus de chemin possible.
- On compare la durée minimale calculée avec le temps écoulé entre les deux observations.

Exemple :

Pour aller de la BU au laboratoire :
BU → Amphi : 4 min,
BU → Resto : 2 min,
Resto → Amphi : 1 min,
Amphi → Labo : 3 min,
Resto → Labo : 7 min

Si un suspect est vu à la BU à 14h00 puis au laboratoire à 14h05, le déplacement est impossible car il faudrait au minimum 6 minutes.

Complexité :

- Temps : O((V + E) log V), avec V le nombre de lieux et E le nombre de connexions.
- Mémoire : O(V + E) pour stocker le graphe, les distances et la file de priorité.

Alternatives écartées :

- BFS (parcours en largeur) : ne tient pas compte des durées différentes entre les connexions. Il compte les arêtes et non le temps réel.
- Floyd-Warshall : calcule les plus courts chemins entre toutes les paires de lieux. Il est moins adapté à notre besoin et possède une complexité en O(V³).

Dijkstra est donc le meilleur compromis pour notre fonctionnalité, car il calcule efficacement le temps minimal d'un déplacement entre deux lieux avec des durées positives.

### Impact sur les couches

- **BD** : migration `V4__graphe_campus.sql` : tables `batiment` (code, nom) et `connexion` (départ, arrivée, durée), avec les contraintes durée > 0, départ ≠ arrivée et une seule connexion par couple ; jeu de démonstration `R__campus_demo.sql` (8 bâtiments, 13 liaisons dans les deux sens)
- **Back** : module `campus`
- **API** : `GET /api/v1/campus/trajets/verification?depart=…&arrivee=…&duree=…` (le trajet est-il possible ?) ; codes : 200 si OK, 400 si la requête est invalide, 404 si un bâtiment n'existe pas (format problem+json)
- **Front** : écran de vérification d'un trajet, à l'adresse `/trajets`

### Limites connues

- Les lieux sont des bâtiments, pas des salles : c'est plus simple pour une première version, les salles pourront venir plus tard.
- La vitesse : on suppose que les suspects se déplacent à une vitesse normale et régulière, sans prendre en compte les accélérations, les sprints ou les pauses.
- Les arcs : le graphe est orienté dans le code (chaque connexion va d'un lieu vers un autre), mais les données du campus ont pour l'instant une connexion dans chaque sens avec la même durée, car le campus ne comporte pas de sens unique.
- Pas encore de carte du campus à l'écran : le joueur saisit les codes des bâtiments à la main. Une carte et un endpoint `GET /api/v1/campus/graphe` sont prévus pour une version suivante.
- Les observations des suspects ne sont pas encore enregistrées : c'est le joueur qui saisit le temps écoulé. Elles viendront avec les témoignages, en v0.2.0.

### Tests

13 tests pour la feature, tous verts :

- 3 tests unitaires de l'algorithme (`DijkstraTest`) : exemple déroulé à la main (BU → Labo = 6), même lieu (0), absence de chemin (vide) ;
- 7 tests du service (`VerificationTrajetServiceTest`), avec un faux campus en mémoire branché sur le port : règle principale, égalité, temps suffisant, même lieu avec un temps de 0, absence de chemin, temps négatif (400), bâtiment inconnu (404) ;
- 3 tests d'intégration de l'API (`VerificationTrajetApiIT`) : 200, 404 et 400, avec la vraie migration V4.

Cassages volontaires exécutés : remplacer la durée d'une connexion par 1 fait échouer l'exemple BU → Labo ; remplacer `<=` par `<` dans la règle fait échouer les tests d'égalité et de même lieu.
Non réalisé : tests de propriétés sur des graphes aléatoires.

### Part IA / part humaine

| Compétence | Part IA | Plafond | Constat |
|---|---:|---:|---|
| Idéation | 20 % | 30 % | Conforme : besoin, granularité au bâtiment et hypothèse de vitesse de marche formulés par l'auteur, guidé par des questions. |
| Conception | **35 %** | 30 % | **Dépassement assumé** : modèle, liste d'adjacence et campus de démo choisis par l'auteur ; découpage en ports et contrat REST proposés par l'IA, puis compris et validés. |
| Spécification | 35 % | 40 % | Conforme : fiche et critères d'acceptation rédigés par l'auteur, corrigés après relecture IA. |
| Algorithmique | 30 % | 30 % | Conforme : Dijkstra choisi et justifié parmi les alternatives, écrit et déroulé à la main par l'auteur ; l'IA a fourni le squelette et signalé le piège de la file de priorité. |
| Validation | **25 %** | 20 % | **Dépassement assumé** : cas limites suggérés par l'IA ; règle, oracles et cassages volontaires exécutés par l'auteur. |
| Code | 70 % | 70 % | Conforme : domaine (records, graphe, Dijkstra) et service écrits par l'auteur ; persistance JPA, configuration, API et écran Angular générés par l'IA, puis relus. |
| Tests | 50 % | 60 % | Conforme : 10 tests sur 13 écrits par l'auteur ; mise en place (campus de test, faux dépôt, MockMvc) fournie par l'IA. |
| CI/CD | 0 % | 80 % | Conforme : chaîne existante utilisée sans modification. |
| Rédaction | 40 % | 70 % | Conforme : fiche, issue et PR rédigées par l'auteur ; reformulations et conversion du SQL de démo par l'IA. |
| Débogage | 50 % | 70 % | Conforme : vérifications faites par l'auteur ; résolution des conflits de fusion avec la F4 guidée par l'IA. |

### Araignée part IA / part humaine

![Part IA par compétence : F3 Graphe spatio-temporel du campus](part-ia/f3-graphe-campus.svg)

### Diagramme de classe

![Diagramme de classe du module Graphe spatio-temporel du campus (F3)](outils/f3-diagramme-classe.svg)

## F4 : Filtrage d'hypothèses (v0.1.0)

Cette feature a été réalisée par Nathan EULLAFFROY.

### Besoin et scénario d'usage

**Scénario d'usage (S2) :**

> En tant que joueur ou joueuse, je formule des hypothèses sur le suspect, le lieu et l'objet de l'incident. L'application met à jour dynamiquement la liste des possibles en éliminant les pistes incompatibles avec les indices déjà recueillis.

**Objectif métier :**
Au fil de l'enquête, le joueur active ou désactive les indices recueillis et sélectionne une hypothèse partielle ou complète sur `(suspect, lieu, objet)`. À chaque interaction, le système calcule :

1. Le **nombre total de scénarios complets encore compatibles** (`long`) avec l'ensemble des contraintes actives ;
2. Le **nombre de scénarios compatibles restants pour chaque valeur** (`long`) de chaque variable (permettant d'identifier les pistes éliminées à `0` et d'évaluer le poids combinatoire de chaque piste restante) ;
3. Le **nombre de nœuds explorés** (`long`) par le solveur (indicateur mesurable de l'efficacité de l'élagage).

### Modèle du domaine

Le problème est modélisé comme un **problème de satisfaction de contraintes (CSP)** fini `P = (X, D, C)` en Java pur (aucune dépendance framework) :

- **Variables ordonnées `X = (X_0, ..., X_{n-1})`** : liste ordonnée et fixe de `n` dimensions d'enquête (`n >= 1`). Dans le Cluedo standard, `n = 3` avec `SUSPECT`, `LIEU`, `OBJET`.
- **Domaines finis `D = (D_0, ..., D_{n-1})`** : chaque variable `X_i` possède un ensemble ordonné et non vide de valeurs candidates `D_i`.
- **Littéral `L = (X_i, v, positif)`** : condition atomique portant sur la variable `X_i`, la valeur `v` dans `D_i` et un booléen `positif` :
  - `L` est **vrai** sous une assignation `sigma` si `sigma(X_i) = v` (cas positif) ou `sigma(X_i) != v` (cas négatif).
- **Contrainte logique (`ContrainteLogique`)** : représentée uniformément comme une **clause disjonctive de littéraux** `c = L_1 OU L_2 OU ... OU L_r` (`r >= 1`). Cette représentation unifiée exprime tous les indices de l'enquête ainsi que l'hypothèse du joueur :
  - *Exclusion simple* (`X_i != v`) : clause unitaire négative `[(X_i, v, false)]` ;
  - *Disjonction* (`(X_i = v_1) OU (X_j = v_2)`) : clause binaire positive `[(X_i, v_1, true), (X_j, v_2, true)]` ;
  - *Implication / incompatibilité* (`(X_i = v_1) => (X_j != v_2)`) : équivalente à `(X_i != v_1) OU (X_j != v_2)`, soit `[(X_i, v_1, false), (X_j, v_2, false)]` ;
  - *Hypothèse du joueur* (`X_i = v`) : clause unitaire positive `[(X_i, v, true)]` ajoutée dynamiquement pour chaque variable fixée par le joueur.
- **Validation à la construction (*fail fast*)** : toute tentative de construction avec un domaine vide, une variable inconnue, une valeur absente du domaine de sa variable ou une clause vide lève immédiatement une exception métier (`EnqueteInvalideException`).
- **Résultat du filtrage (`ResultatFiltrage`)** :
  - `totalScenariosCompatibles` (`long`) : nombre total de `n`-uplets satisfaisant toutes les clauses de `C` ;
  - `comptageParVariable` (`Map<VariableId, Map<ValeurId, Long>>`) : pour chaque variable et chaque valeur de son domaine initial, le nombre exact de scénarios compatibles contenant cette valeur (`0` signifie valeur éliminée) ;
  - `noeudsVisites` (`long`) : nombre de nœuds de l'arbre de recherche effectivement explorés.

### Algorithme : énumération par retour arrière

#### Principe et pseudo-code

Avant le parcours, les clauses sont **pré-indexées par la profondeur maximale de leurs variables** (`clausesParProfondeur[p]`), où la profondeur d'une clause est le plus grand indice `i` parmi les variables apparaissant dans ses littéraux. Ainsi, à la profondeur `p`, on ne teste que les clauses qui deviennent entièrement assignées à ce niveau précis, sans jamais ré-évaluer les clauses déjà vérifiées aux profondeurs précédentes.

```text
FONCTION filtrer(variables[0..n-1], domaines, clauses):
    validerCoherenceEntrees(variables, domaines, clauses)
    clausesParProfondeur ← preIndexerParDerniereVariable(clauses, variables)
    compteurs ← initialiser à 0L pour chaque (var, val) de domaines
    totalSolutions ← 0L
    noeudsVisites ← 0L
    assignation ← tableau vide de taille n

    PROCEDURE explorer(profondeur):
        SI profondeur = n ALORS
            totalSolutions ← totalSolutions + 1L
            POUR i DE 0 À n - 1 FAIRE
                val ← assignation[i]
                compteurs[variables[i]][val] ← compteurs[variables[i]][val] + 1L
            FIN POUR
            RETOURNER
        FIN SI

        varCourante ← variables[profondeur]
        POUR CHAQUE val DANS domaines[varCourante] FAIRE
            noeudsVisites ← noeudsVisites + 1L
            assignation[profondeur] ← val

            SI toutesSatisfaite(clausesParProfondeur[profondeur], assignation) ALORS
                explorer(profondeur + 1)
            FIN SI
            // Sinon : coupure (élagage de tout le sous-arbre)
        FIN POUR
    FIN PROCEDURE

    explorer(0)
    RETOURNER ResultatFiltrage(totalSolutions, compteurs, noeudsVisites)
FIN FONCTION
```

#### Invariants

1. **Invariant d'assignation partielle** : à l'appel `explorer(profondeur)`, les variables `X_0, ..., X_{profondeur-1}` sont toutes assignées et satisfont toutes les clauses des niveaux `0` à `profondeur - 1`.
2. **Invariant d'évaluation unique** : le long d'une branche donnée, chaque clause `c` est évaluée au plus une fois (uniquement au niveau `p = max_{L dans c} indice(L.variable)`).
3. **Invariant de conservation des comptages** : pour toute variable `X_i`, la somme des compteurs de ses valeurs est toujours égale au total des solutions :
`pour tout i dans [0..n-1], somme_{v dans D_i} compteurs[X_i][v] = totalSolutions`.
4. **Invariant d'élagage** : le nombre de nœuds visités vérifie toujours :
`0 <= noeudsVisites <= somme_{i=0..n-1} (produit_{j=0..i} |D_j|)`.

#### Complexité en temps et en mémoire

Soit `n` le nombre de variables, `m = |C|` le nombre de clauses, `r` le nombre maximal de littéraux par clause et `d = max_i |D_i|` la taille maximale d'un domaine :

- **Complexité temporelle (pire cas sans élagage)** :
`O(d^n · (n + m · r))`
Le terme `d^n` correspond aux feuilles explorées, `m · r` à l'évaluation cumulée des clauses sur une branche et `n` à l'incrémentation des `n` compteurs par solution valide. Pour le Cluedo standard (`n = 3`, `d = 6`, soit `216` feuilles et `m <= 20`), l'exécution est inférieure à `1 ms`.
- **Gain par élagage (cas moyen)** : une clause unitaire sur la première variable `X_0` coupe un sous-arbre complet de taille `produit_{i=1..n-1} |D_i|` **pour chaque valeur exclue** du domaine `D_0`. De même, une clause binaire sur `(X_0, X_1)` coupe un sous-arbre de taille `produit_{i=2..n-1} |D_i|` pour chaque couple `(v_0, v_1)` incompatible.
- **Complexité spatiale** : `O(n + m · r + n · d)` en mémoire auxiliaire (pile d'appels de profondeur `n`, index des clauses `m · r` et table des compteurs `n · d`), sans matérialiser les `n`-uplets solutions en mémoire.

#### Alternative écartée et justification de non-trivialité

- **Produit cartésien complet filtré a posteriori (écarté)** : imbriquer trois boucles `for` et évaluer les contraintes uniquement sur les triplets complets. Cette approche est écartée car elle ne réalise **aucun élagage précoce** sur assignation partielle et **ne généralise pas à `n` variables** sans réécrire la structure de contrôle.
- **Justification de non-trivialité** : le solveur est paramétrable sur un nombre quelconque `n` de variables, pré-indexe des clauses logiques polymorphiques (exclusions, disjonctions, implications, hypothèses) par profondeur et mesure explicitement le gain d'élagage (`noeudsVisites`).

#### Limites connues (`v0.1.0`)

- **Pas de réduction préalable des domaines unaires** : en `v0.1.0`, une contrainte unitaire (ou une hypothèse du joueur) portant sur la variable d'indice `p` n'est évaluée qu'à la profondeur `p`. Si elle porte sur la dernière variable (`p = n - 1`), elle n'est évaluée qu'aux feuilles et ne réduit pas `noeudsVisites`. Une réduction initiale des domaines unaires avant la recherche est envisagée en `v0.2.0`.
- **Évaluation complète des clauses multi-variables** : une clause portant sur plusieurs variables n'est évaluée que lorsque sa dernière variable est assignée (pas de propagation unitaire anticipée sur les disjonctions à `r >= 3` littéraux, rôle dévolu au solveur AC-3 de F2).
- **Ordre fixe des variables** : les variables sont parcourues dans l'ordre déclaré par l'enquête sans réordonnancement dynamique (heuristique MRV).
- **Séquences PostgreSQL et jeu de démonstration** : le script `R__demo_filtrage_hypotheses.sql` insère des identifiants explicites. Sur PostgreSQL, les séquences `GENERATED BY DEFAULT AS IDENTITY` ne sont pas avancées automatiquement ; cela reste sans impact en `v0.1.0` car F4 n'expose aucun endpoint de création d'enquête.

### Différence avec MindCrime

D'après son README (consulté le 24/11/2026), le projet *MindCrime* ne contient encore qu'un plan : sa feature D5 prévoit une « recherche d'hypothèses » avec « élimination des scénarios impossibles ». Son implémentation n'existant pas, nous ne comparons que ce que F4 apporte de vérifiable chez nous, au-delà d'une simple élimination de pistes :

1. **Dénombrement exact par valeur (`comptageParVariable`)** : pour chaque suspect, lieu ou objet non éliminé, le joueur voit exactement combien de scénarios complets restent compatibles avec cette valeur (permettant de distinguer une piste encore possible dans 1 seul scénario d'une piste présente dans 15 scénarios).
2. **Mesure de l'élagage (`noeudsVisites`)** : le solveur quantifie directement l'effet des indices sur l'espace de recherche en comparant les nœuds explorés à l'arbre complet.
3. **Généralité CSP à `n` variables et clauses composables** : le moteur n'est pas limité à 3 catégories figées et prend en charge des contraintes relationnelles (implications et disjonctions entre variables), pas uniquement des éliminations directes.

### Autonomie vis-à-vis des autres features (`v0.1.0`)

Pour garantir une livraison indépendante de F1 (Génération), F2 (Solveur) et F3 (Monde) :

- Le module `fr.miage.cluedo.joueur` est isolé selon l'architecture hexagonale (aucune dépendance vers les autres domaines, contrôlée par `ArchitectureHexagonaleTest`).

- **Base de données** : la migration Flyway est `V5__filtrage_hypotheses.sql` (V2 pour la génération, V4 pour le campus). Une migration déjà poussée n'est jamais modifiée. En développement local, si V5 a été appliquée avant une migration de numéro inférieur, activer `spring.flyway.out-of-order=true` ou recréer le volume Docker.
- **Jeu de démonstration dédié** : un fichier `src/main/resources/db/demo/R__demo_filtrage_hypotheses.sql` idempotent (`INSERT ... WHERE NOT EXISTS`) charge l'enquête *« Fuite du sujet d'examen de POO »* (`6 x 6 x 6 = 216` combinaisons et 5 indices variés).

### Impact sur les couches

- **BD (`V5__filtrage_hypotheses.sql` + `R__demo_filtrage_hypotheses.sql`)** : tables `joueur_enquete`, `joueur_variable`, `joueur_valeur_domaine`, `joueur_indice` et `joueur_litteral` (clé composite `(valeur_id, variable_id)` garantissant l'appartenance au domaine et suppression en cascade `ON DELETE CASCADE`).
- **Back (`fr.miage.cluedo.joueur`)** :
  - `domain` : `EnqueteFiltrage`, `VariableEnquete`, `Litteral`, `ContrainteLogique`, `HypotheseJoueur`, `ResultatFiltrage`, `SolveurFiltrageBacktracking`.
  - `application` : ports d'entrée `ConsulterEnqueteUseCase` et `FiltrerHypothesesUseCase`, port de sortie `EnqueteRepositoryPort`, services `ConsultationEnqueteService` et `FiltrageHypothesesService`.
  - `adapter.out.persistence` : entités JPA et adaptateur PostgreSQL/H2 (`IllegalStateException` si une enquête en base est structurellement corrompue, par exemple un indice sans littéral).
- **API REST (`/api/v1/joueur/enquetes/{enqueteId}`)** :
  - `GET /api/v1/joueur/enquetes/{enqueteId}` : retourne les variables ordonnées, leurs valeurs et les indices (`id` et `libelle` uniquement, sans exposer les clauses logiques). Statuts : `200 OK`, `404 Not Found` (enquête inconnue), `500 Internal Server Error` sans détail technique si données corrompues en base, au format `application/problem+json` (RFC 9457).
  - `POST /api/v1/joueur/enquetes/{enqueteId}/filtrages` : ressource de calcul sans persistance recevant `{ "indicesActifsIds": [...], "hypothese": { ... } }` (`indicesActifsIds` obligatoire, `hypothese` facultative) et renvoyant `200 OK` avec :
    - `totalScenariosCompatibles` (`long`),
    - `comptageParVariable` : **liste ordonnée** d'objets par variable (et non un objet JSON, afin de préserver l'ordre d'affichage même lorsque les codes ressemblent à des entiers),
    - `noeudsVisites` (`long`).
    Statuts d'erreur : `400 Bad Request` (`title: "Requête invalide"` pour indice inconnu, variable inconnue ou valeur hors domaine), `404 Not Found`, `415 Unsupported Media Type`, `500 Internal Server Error` (RFC 9457).
- **Front (Angular)** : écran minimal permettant de cocher les indices actifs, de choisir une hypothèse sur 3 listes déroulantes (`Suspect`, `Lieu`, `Objet`) et d'afficher le nombre total de scénarios compatibles ainsi que le décompte par valeur.

### Critères d'acceptation et tests prévus

1. **Sans contrainte ni hypothèse** : `totalScenariosCompatibles` vaut le produit des tailles de domaines et chaque valeur `v` de `D_i` a un compteur égal au produit des tailles des autres domaines.
2. **Cas de référence chiffré (exclusion + implication)** : avec `suspect` dans `{A, B}`, `lieu` dans `{X, Y}`, `objet` dans `{1, 2}` et les contraintes `suspect != A` et `(lieu = X) => (objet != 1)`, le solveur retourne `totalScenariosCompatibles = 3`, `comptageParVariable = { suspect: {A: 0, B: 3}, lieu: {X: 1, Y: 2}, objet: {1: 1, 2: 2} }` et `noeudsVisites = 8` (contre 14 pour l'arbre complet).
3. **Hypothèse sur la dernière variable** : sur le même cas avec l'hypothèse `objet = 2`, le solveur retourne `totalScenariosCompatibles = 2`, `comptageParVariable = { suspect: {A: 0, B: 2}, lieu: {X: 1, Y: 1}, objet: {1: 0, 2: 2} }` et `noeudsVisites = 8`.
4. **Contradiction complète** : des contraintes incompatibles retournent `totalScenariosCompatibles = 0` et tous les compteurs à `0L`.
5. **Validation des entrées (*fail fast*)** : une valeur hors domaine ou une variable inconnue lève `EnqueteInvalideException`.
6. **Généralité (`n = 4`) et oracle** : sur 30 instances aléatoires à 4 variables, les résultats du backtracking sont strictement identiques à ceux d'un produit cartésien naïf, avec `noeudsVisites <= noeudsArbreComplet` partout et `noeudsVisites < noeudsArbreComplet` dès qu'une clause complète sur un préfixe élimine une branche non vide.
7. **Persistance et intégrité SQL (`EnquetePersistenceAdapterIT`)** : chargement respectant la colonne `ordre`, rejet par clé composite des valeurs hors domaine, suppression en cascade sur les 5 tables, et `IllegalStateException` si un indice en base ne contient aucun littéral.
8. **Architecture et API REST (`JoueurControllerIT`, `ArchitectureHexagonaleTest`)** : respect strict de l'hexagone, exposition OpenAPI des deux endpoints, masquage des clauses sur le `GET`, réponses `200`, `400`, `404`, `415` et `500` (sans fuite de détail technique) conformes RFC 9457.

### Part IA / part humaine

Conformément au protocole du projet (section 07 du dossier), la répartition entre contribution humaine et assistance IA pour `v0.1.0-F4` a été estimée à partir des lignes produites et des décisions prises :

| Catégorie | Axe | Part IA estimée | Plafond équipe | Constat |
|---|---|---:|---:|---|
| **Haut niveau** | Idéation | 25 % | 30 % | Conforme : besoin, scénario S2 et jeu de démo définis manuellement. |
| **Haut niveau** | Conception | 25 % | 30 % | Conforme : choix du modèle unifié en clauses, séparation des responsabilités service/solveur et contrat REST arbitrés par l'auteur. |
| **Haut niveau** | Spécification | 30 % | 40 % | Conforme : fiche rédigée et corrigée itérativement avec déroulés manuels. |
| **Haut niveau** | Algorithmique | 30 % | 30 % | Conforme : pré-indexation par profondeur, élagage anticipé et invariants maîtrisés et vérifiés à la main. |
| **Haut niveau** | Validation | **25 %** | 20 % | **Dépassement** (+5 points) : cas chiffrés calculés à la main, oracle indépendant sans appel au domaine et cassages volontaires exécutés. |
| **Bas niveau** | Code | **85 %** | 70 % | **Dépassement assumé** : premier jet du domaine hors solveur (428 lignes), persistance JPA/Spring (369 lignes), SQL V5/démo (122 lignes), API REST et composant Angular générés avec l'IA pour livrer la feature complète de bout en bout dans le délai de `v0.1.0`. L'ensemble du code a été relu et compris. |
| **Bas niveau** | Tests | **80 %** | 60 % | **Dépassement assumé** : structure des suites JUnit, MockMvc et Vitest assistée par l'IA, avec calcul manuel des oracles et vérification par cassages volontaires. |
| **Bas niveau** | CI/CD | 0 % | 80 % | Conforme : utilisation de la chaîne existante. |
| **Bas niveau** | Rédaction | 45 % | 70 % | Conforme : mise en forme et relecture critique. |
| **Bas niveau** | Débogage | 30 % | 70 % | Conforme : diagnostic de la cascade SQL V5, isolation H2 des profils de test et alignement des DTO. |

### Araignée part IA / part humaine

![Part IA par compétence : F4 Filtrage d'hypothèses](part-ia/f4-filtrage-hypotheses.svg){ width=100% }

### Diagramme de classe

![Diagramme de classe du module Filtrage d'hypothèses (F4)](outils/f4-diagramme-classe.svg){ width=100% }

# Architecture

Notre projet repose sur une **architecture trois tiers** :
un front-end, un back-end exposant une API REST et une
base de données relationnelle.

## Front-end – Angular

Angular permettra de développer l'interface interactive
de notre jeu d'enquête inspiré du Cluedo, situé dans un
campus universitaire fictif. Les joueurs pourront explorer
des scénarios, consulter des indices, interroger les
informations disponibles, formuler des hypothèses et
progresser dans leurs enquêtes.

## Back-end – Java avec Spring Boot

Le back-end constituera le **cœur algorithmique** de notre
application. Il assurera la génération automatique
d'enquêtes cohérentes, la vérification de leur solution
unique et la résolution par déduction logique.

Les algorithmes permettront également d'évaluer la
difficulté des enquêtes, de proposer des indices adaptés
et d'expliquer les raisonnements étape par étape.

Le système pourra aussi vérifier les enquêtes
personnalisées créées par les enseignants.

Une API REST assurera la communication avec Angular
via HTTP et JSON.

## Base de données – PostgreSQL

PostgreSQL stockera les scénarios d'enquête, les suspects,
les lieux, les indices, les solutions ainsi que les
informations relatives aux joueurs et à leur progression.

La communication avec Java pourra utiliser
**Spring Data JPA**.

## Organisation du développement

Nous développerons d'abord le back-end Java, notamment
les algorithmes de génération, de vérification et de
déduction, puis les API REST et le front-end Angular.

Cette séparation facilitera le développement collaboratif,
les tests des algorithmes et la maintenance de l'application.

## Schéma de l'architecture

| Couche | Choix | Remarques |
|------|--------------|--------------|
| Front | Angular | Interface d'enquête : scénarios, indices, hypothèses et progression |
| API REST | Spring Boot | Échanges HTTP/JSON entre Angular et Java |
| Back | Java / Spring Boot | Algorithmes de génération, déduction, vérification de solution unique et difficulté |
| BD | PostgreSQL | Stockage des enquêtes, suspects, indices, solutions et joueurs |

![Architecture de PROCTOR : front Angular, API REST, back hexagonal et base de données](img/architecture.svg){ width=100% }

# Démarche pour chaque feature

Chaque feature suit les cinq étapes ci-dessous, dans l'ordre : on ne commence une étape que lorsque la précédente est terminée.

| Étape | Ce qu'on fait | Terminé quand |
|:-------------|:----------------------------------------|:------------------------------|
| 1. Idéation | Besoin et scénario d'usage, algorithme retenu, complexité, alternatives écartées, impact sur le schéma et l'API, critères d'acceptation ; issue GitHub et fiche `doc/features/` | La fiche est relue et validée par un autre membre |
| 2. Back | Migration Flyway, domaine en Java pur (modèle, règles, algorithme), ports et service, adaptateur de persistance, assemblage Spring | Le code compile et le test d'architecture ArchUnit passe |
| 3. Tests | Cas nominaux, cas limites et propriétés de l'algorithme, services avec de faux adaptateurs, tests d'intégration | `./gradlew build` passe et chaque critère d'acceptation est couvert par un test |
| 4. API REST | Endpoints sous `/api/v1`, DTO validés, erreurs `problem+json`, OpenAPI, tests de l'API | Les endpoints sont visibles dans Swagger UI et les tests de l'API passent |
| 5. Front | Écrans qui consomment uniquement l'API REST | Le scénario se joue de bout en bout, la pull request est relue et la fiche complétée avec son araignée |

# Protocole d'usage de l'IA

## Principe :

L’intelligence artificielle est utilisée comme un assistant pour suggérer des solutions, expliquer des notions et relire le code. L’équipe reste responsable de ses choix techniques et de l’ensemble du code intégré au projet. Chaque membre doit être capable d’expliquer le code qu’il soumet, notamment lors de la soutenance.

| Activité | Ce que fait l'IA | Ce que fait l'humain |
|----------|------------------|----------------------|
| Idéation et conception | Aide à approfondir les idées et à proposer des pistes d'amélioration. | Imagine les fonctionnalités, définit les besoins et choisit les solutions à développer. |
| Algorithme (cœur de la feature) | Suggère des algorithmes et explique leur fonctionnement. | Choisit l'algorithme adapté, vérifie sa logique et comprend son fonctionnement. |
| Code technique (API, front, configuration) | Génère des exemples de code et propose des implémentations. | Adapte le code à l'architecture du projet, le vérifie et l'intègre. |
| Tests | Propose des cas de test et peut aider à analyser des résultats. | Exécute les tests, analyse les résultats et vérifie que la fonctionnalité répond aux besoins. |
| Documentation | Aide à rédiger les commentaires, les descriptions et la documentation technique. | Vérifie l'exactitude des informations et valide la documentation finale. |
| Débogage | Analyse les erreurs et suggère des corrections possibles. | Identifie la cause du problème, teste les corrections et valide la solution retenue. |

## Règles et interdictions :

Le code généré par l’IA ne doit jamais être intégré sans vérification et sans compréhension de son fonctionnement. Il est interdit de considérer les réponses de l’IA comme systématiquement correctes ou de lui déléguer les décisions techniques finales. Les membres doivent également éviter de lui transmettre des secrets, des mots de passe ou des informations confidentielles.

## Traçabilité :

Chaque pull request comporte une section « Usage de l’IA » précisant les tâches réalisées avec son aide et les vérifications effectuées par le développeur. Pour chaque livrable, une représentation en araignée de la répartition entre les contributions humaines et celles de l’IA est produite à partir des estimations de l’équipe.

## Utilisation pour le présent dossier :

Pour la rédaction de cette section, l’IA a été utilisée comme aide à la formulation et à la structuration des idées. Le contenu final est relu et validé par le membre responsable.

# Annexe : part IA et part humaine

## Dossier de lancement

![Part IA par compétence](part-ia/dossier-lancement.png){ width=60% }

## Version v0.1.0

![Part IA par compétence de l'équipe, v0.1.0](part-ia.svg){ width=100% }

Chiffres obtenus en faisant la moyenne des estimations des quatre features (F1 à F4), déclarées dans leurs fiches.

Le seul dépassement concerne le Code (73 % pour un plafond de 70 %). Il s'explique par le code technique (persistance JPA, API REST, écrans Angular), généré avec l'IA puis relu, pour livrer les quatre features de bout en bout dans le délai ; le détail par feature figure dans chaque fiche. Le haut niveau reste sous ses plafonds, avec 27 % en moyenne pour 30 % autorisés : l'idéation, la conception et l'algorithmique sont restées principalement humaines.

## Version v0.2.0

![Part IA par compétence de l'équipe, v0.2.0](part-ia/equipe-v0.2.0.svg){ width=100% }

Chiffres obtenus en faisant la moyenne des estimations des quatre features (F1 à F4), déclarées dans leurs fiches.

L'équipe a écrit elle-même une part croissante de son code : la part de l'IA dans le code passe de 73 % en v0.1.0 à 65 % en v0.2.0, et tous les axes du bas niveau restent sous leurs plafonds. En revanche, quatre axes du haut niveau dépassent leur plafond : l'idéation (35 % pour 30 %), la conception (35 % pour 30 %), l'algorithmique (32 % pour 30 %) et la validation (22 % pour 20 %). Ces dépassements s'expliquent par le changement de direction demandé en cours de projet, qui a obligé l'équipe à repenser rapidement ses fonctionnalités, en s'appuyant davantage sur l'IA pour explorer de nouvelles idées ; le détail par feature figure dans chaque fiche. Pour la v1.0.0, l'équipe vise à ramener ces axes sous leurs plafonds.
