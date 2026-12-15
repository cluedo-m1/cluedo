---
title: "PROCTOR"
subtitle: "Dossier de projet — M1 MIAGE Apprentissage — R3 : dossier d'évolution v0.2.0"
author: "Nathan EULLAFFROY, Rafael RODRIGUES, Ilies HAMADENE, Steven KAMEL"
date: "15 décembre 2026"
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
 
PROCTOR est un jeu de déduction inspiré du Cluedo : à partir des indices, les joueurs cherchent qui a commis un incident. Le *proctor*, c'est le surveillant d'examen. Le joueur prend ce rôle sur le campus, par exemple après la fuite d'un sujet, et compare les déplacements et les témoignages pour trouver qui ment.
 
Les affaires se passent à la faculté et s'inspirent de problèmes que nous avons rencontrés pendant nos études.
 
L'année dernière, dans un cours de programmation orientée objet, un sujet d'examen a fuité, ce qui nous a obligés à repasser l'épreuve. Notre jeu pourrait proposer ce genre de scénario.
 
Les joueurs doivent déterminer, à partir des indices, qui a pu accéder à certains lieux ou équipements : une salle, une imprimante ou encore un serveur. Le campus, lui, est fictif.
 
## 2.2. Objectif et problématique
 
Nous voulons créer un jeu d'enquête qui génère lui-même des scénarios cohérents et qui aide le joueur à avancer grâce à des indices et à des explications. Nous adaptons pour cela le principe du Cluedo à l'université, et surtout à notre master MIAGE.
 
**Rejouabilité.** Un joueur doit pouvoir enchaîner de nombreuses parties sans rencontrer deux fois la même affaire. Trois choses y contribuent : la génération automatique d'affaires (Steven), la difficulté réglable et l'affaire du jour (Steven, Nathan), et la solution unique, sans laquelle une partie ne serait pas équitable.
 
**Positionnement.** Un autre groupe de la promotion, MindCrime, travaille aussi sur un jeu d'enquête et nous nous en sommes distingués après discussion avec eux. MindCrime prévoit deux modes, dont un où le joueur incarne un suspect et où le moteur joue le détective. PROCTOR n'a qu'un seul rôle, celui du surveillant qui enquête, et nous travaillons surtout la preuve : la vérification qu'une affaire n'a qu'une solution, une difficulté réglable et l'explication formelle de chaque déduction, jusqu'à l'extraction d'une preuve linéarisée en v1.0.0. Notre campus fictif et nos incidents sont propres à la vie universitaire.
 
**Problématique :**
 
> Comment générer automatiquement des enquêtes cohérentes, à solution unique et de difficulté maîtrisée, puis expliquer chaque déduction, dans des situations proches du quotidien d'un campus ?
 
## 2.3. Ce qui rend notre projet innovant
 
### 2.3.1. Une seule bonne réponse
 
Quand on écrit une énigme à la main, il arrive que plusieurs coupables soient possibles, ou qu'aucune solution ne soit correcte. Notre programme vérifie donc chaque enquête avant de la proposer au joueur : elle doit avoir exactement une solution, et les indices doivent permettre de la retrouver.
 
### 2.3.2. Chaque déduction est expliquée
 
Lorsque le joueur se trompe ou reste bloqué, le jeu analyse l'état de ses connaissances : les possibilités qu'il a déjà éliminées, celles qui restent et la déduction qui lui manque. Il présente ensuite le raisonnement étape par étape, des indices jusqu'à la solution unique.
 
Après son accusation, le joueur voit aussi une plus petite combinaison d'indices qui suffisait à conclure, pour mesurer la qualité de sa déduction.
 
### 2.3.3. Un campus fictif, des incidents réalistes
 
La faculté et les personnages sont inventés. Les enquêtes, elles, partent de situations qui peuvent vraiment arriver dans une université, comme une fuite de sujet d'examen, une intrusion sur un serveur ou la disparition de matériel.
 
### 2.3.4. Une difficulté réglable
 
Le jeu doit pouvoir proposer des enquêtes plus ou moins difficiles. Il peut par exemple ajouter de fausses pistes, avec des suspects qui semblent coupables sans l'être. La solution reste unique.
 
## 2.4. Notre direction : « Advent of Crime »
 
À la suite de la proposition de notre enseignant, PROCTOR devient une compétition quotidienne, construite autour de « l'enquête du jour » : chaque jour, une nouvelle affaire s'ouvre sur le campus, identique pour tout le monde.
 
- **Score** : il récompensera une résolution rapide, avec peu d'erreurs et peu d'indices, puis placera le joueur dans le classement de sa promotion.
- **Deux parties** : la seconde (par où le coupable est-il passé ?) ne s'ouvrira qu'après la réussite de la première.
- **Lendemain** : la solution expliquée sera publiée, avec le nombre minimal d'indices nécessaire.
- **Niveaux** : les affaires seront classées par difficulté et proposées selon la progression du joueur.
 
La v0.2.0 en contient les premiers éléments : l'affaire du jour, la mesure de difficulté, le campus du jour et le score par rapport au meilleur possible. Le mode compétition complet, le classement et le délai après une mauvaise réponse ne sont pas encore réalisés.
 
# Scénarios d'usage
 
1. En tant que joueur ou joueuse, je lance une nouvelle enquête. L'application génère une affaire sous contraintes et vérifie, avant de me la proposer, qu'elle a exactement une solution et que les indices fournis suffisent à la résoudre.
 
2. En tant que joueur ou joueuse, je formule des hypothèses sur le suspect, le lieu et l'objet de l'incident. L'application met à jour la liste des possibles en éliminant les pistes incompatibles avec les indices déjà recueillis.
 
3. En tant que joueur ou joueuse, je soumets mon accusation finale. L'application la vérifie et compare le nombre d'indices que j'ai utilisés au plus petit nombre qui suffisait.
 
4. En tant que joueur ou joueuse, après avoir soumis ma conclusion (ou en cas d'erreur), je demande l'explication du raisonnement. L'application m'affiche la démonstration étape par étape du chemin logique menant à la solution unique.
 
5. En tant que joueur ou joueuse, j'explore le campus virtuel en consultant la carte et les déplacements horodatés des suspects, puis je croise les témoignages pour repérer les mensonges et les incohérences de planning. L'application contrôle la cohérence spatio-temporelle de chaque trajet à partir des temps de parcours du graphe du campus, et signale toute impossibilité physique de déplacement pour identifier un témoignage mensonger.
 
6. En tant qu'enseignant ou enseignante, je saisis une série d'indices ou de contraintes sur un incident de campus. L'application vérifie que l'enquête est solvable et n'a qu'une seule solution, puis génère une explication complète.
 
# Plan des features
 
Une feature a un effet sur la BD, le back, l'API REST et le front. Chaque feature est portée par une seule personne et repose sur un algorithme identifié.
 
| Version | Steven (Génération) | Rafael (Solveur) | Ilies (Monde) | Nathan (Joueur) |
|------|-----------|-----------|-----------|-----------|
| v0.1.0 24/11 | Affaire tirée sous contraintes : Satisfaction de contraintes (CSP / Backtracking) | Moteur de déduction : Propagation de contraintes (AC-3) et retour arrière | Graphe spatio-temporel du campus : Cheminement sur graphe orienté horodaté | Filtrage d'hypothèses : Dénombrement des scénarios compatibles (énumération par retour arrière) |
| v0.2.0 08/12 | Enquête du jour : Distance de Jaccard et génération par rejet | Évaluation de la difficulté : Profondeur d'arbre de preuve | Campus du jour : Génération procédurale (Kruskal, Union-Find) | Score comparé au meilleur possible : Parcours en largeur des sous-ensembles d'indices |
| v1.0.0 19/01 | Génération à difficulté cible : Recherche locale (recuit simulé) | Explication pas à pas de la solution : Extraction et linéarisation de preuve | Itinéraire du coupable (à valider) : Chemin sous contraintes de temps | Classement des joueurs : Cote Elo |
 
## F1 : Affaire tirée sous contraintes (v0.1.0)
 
Cette feature a été réalisée par Steven KAMEL.
 
### Besoin
 
La feature génère des enquêtes cohérentes et variées, avec
exactement une solution, sur un campus fictif.
 
À la main, c'est long : il faut vérifier la cohérence entre les suspects, les lieux, les horaires,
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
 
Le domaine métier contient les algorithmes de génération
et de vérification de l'unicité : 192 de ses 196 lignes sont
couvertes, ainsi que les 26 méthodes et les 15 classes
comptabilisées par JaCoCo.
 
La commande suivante a été exécutée avec succès :
 
`./gradlew clean test jacocoTestReport`
 
Il reste à mieux couvrir les services applicatifs,
à 77 % pour l'instant.
 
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
 
 
 
Je me suis servi de l'IA comme assistant pendant
le développement de cette feature.
 
Pour la partie algorithmique, j'ai étudié le fonctionnement
du CSP et du backtracking afin de comprendre la recherche
d'une solution et la vérification de son unicité.
 
L'IA m'a surtout aidé à écrire le code, à corriger
les erreurs et à trouver des cas de test.
 
J'ai exécuté les tests et analysé le rapport JaCoCo pour vérifier la couverture du code et repérer
les parties à améliorer.
 
 
### Araignée part IA / part humaine
 
![Part IA par compétence : F1 Affaire sous contrainte](part-ia/f1-affaire-sous-contrainte.svg)
 
### Diagramme de classe
 
![Diagramme de classe du module Affaire tirée sous contraintes (F1)](outils/f1-diagramme-classe.jpeg)
 
 
Le module de génération suit une architecture hexagonale.
 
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
 
Cette séparation facilite les tests unitaires et la maintenance.
 
 
## F2 : Moteur de déduction (v0.1.0)
 
Cette feature a été réalisée par Rafael RODRIGUES.
 
### Besoin
 
Pour concevoir cette feature, je suis parti de trois questions.
 
**Quel est le problème de l'utilisateur ?** Dans un jeu d'enquête, un joueur dispose d'une liste d'indices et veut savoir ce qui reste possible : qui peut encore être coupable, dans quel lieu, avec quel objet. Les indices sont censés se compléter pour mener à une conclusion cohérente. Un enseignant qui écrit sa propre enquête a un besoin voisin : être certain que ses indices ne se contredisent pas et qu'ils conduisent à une seule solution. C'est cette vérification qui permet au projet de promettre « une seule bonne réponse ».
 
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
 
Les dépassements concernent la conception et l'algorithmique. En conception, l'IA a proposé l'architecture en couches du module et le format des indices, et je les ai validés. En algorithmique, elle m'a fourni le principe, les squelettes et une partie de la structure du retour arrière.
 
Pour l'implémentation, j'ai travaillé avec des TODO : l'IA me détaillait les étapes et les principes à appliquer, puis j'écrivais le code et les tests. En cas d'erreur, j'essayais d'abord de comprendre et de déboguer moi-même avant de redemander de l'aide. Je voulais comprendre comment mon code fonctionne et ce que mes choix impliquent.
 
### Araignée part IA / part humaine
 
![Part IA par compétence : F2 Moteur de déduction](part-ia/f2-moteur-deduction.svg)
 
### Diagramme de classe
 
![Diagramme de classe du module solveur (F2)](outils/f2-diagramme-classe.png)
 
## F3 : Graphe spatio-temporel du campus (v0.1.0)
 
Cette feature a été réalisée par Ilies HAMADENE.
 
### Besoin
 
Le joueur doit pouvoir déterminer si un suspect a physiquement pu se déplacer entre deux lieux du campus dans le temps écoulé entre deux observations.
 
À la main, c'est difficile : le chemin le plus court peut passer par plusieurs bâtiments intermédiaires. L'application calcule donc la durée minimale du trajet, et le joueur s'en sert pour repérer les déplacements impossibles.
 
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
- Floyd-Warshall : calcule les plus courts chemins entre toutes les paires de lieux. Il est moins adapté à notre besoin et a une complexité en O(V³).
 
Nous gardons donc Dijkstra, qui donne directement le temps minimal entre deux lieux quand les durées sont positives.
 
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
 
> En tant que joueur ou joueuse, je formule des hypothèses sur le suspect, le lieu et l'objet de l'incident. L'application met à jour la liste des possibles en éliminant les pistes incompatibles avec les indices déjà recueillis.
 
**Objectif métier :**
Le joueur active ou désactive les indices recueillis et choisit une hypothèse partielle ou complète sur `(suspect, lieu, objet)`. À chaque interaction, le système calcule :
 
1. Le nombre total de scénarios complets encore compatibles (`long`) avec l'ensemble des contraintes actives ;
2. Le nombre de scénarios compatibles restants pour chaque valeur (`long`) de chaque variable : `0` signale une piste éliminée, et un grand nombre une piste encore très ouverte ;
3. Le nombre de nœuds explorés (`long`) par le solveur, qui mesure l'effet de l'élagage.
 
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
 
- **Produit cartésien complet filtré a posteriori (écarté)** : imbriquer trois boucles `for` et évaluer les contraintes uniquement sur les triplets complets. Cette approche n'élague rien tant que l'assignation est partielle, et il faudrait réécrire les boucles pour passer à `n` variables.
- **Justification de non-trivialité** : le solveur est paramétrable sur un nombre quelconque `n` de variables, pré-indexe des clauses logiques polymorphiques (exclusions, disjonctions, implications, hypothèses) par profondeur et mesure explicitement le gain d'élagage (`noeudsVisites`).
 
#### Limites connues (`v0.1.0`)
 
- **Pas de réduction préalable des domaines unaires** : en `v0.1.0`, une contrainte unitaire (ou une hypothèse du joueur) portant sur la variable d'indice `p` n'est évaluée qu'à la profondeur `p`. Si elle porte sur la dernière variable (`p = n - 1`), elle n'est évaluée qu'aux feuilles et ne réduit pas `noeudsVisites`. Une réduction initiale des domaines unaires avant la recherche est envisagée en `v0.2.0`.
- **Évaluation complète des clauses multi-variables** : une clause portant sur plusieurs variables n'est évaluée que lorsque sa dernière variable est assignée (pas de propagation unitaire anticipée sur les disjonctions à `r >= 3` littéraux, rôle dévolu au solveur AC-3 de F2).
- **Ordre fixe des variables** : les variables sont parcourues dans l'ordre déclaré par l'enquête sans réordonnancement dynamique (heuristique MRV).
- **Séquences PostgreSQL et jeu de démonstration** : le script `R__demo_filtrage_hypotheses.sql` insère des identifiants explicites. Sur PostgreSQL, les séquences `GENERATED BY DEFAULT AS IDENTITY` ne sont pas avancées automatiquement ; cela reste sans impact en `v0.1.0` car F4 n'expose aucun endpoint de création d'enquête.
 
### Différence avec MindCrime
 
D'après son README (consulté le 24/11/2026), le projet *MindCrime* ne contient encore qu'un plan : sa feature D5 prévoit une « recherche d'hypothèses » avec « élimination des scénarios impossibles ». Comme rien n'est encore implémenté chez eux, nous décrivons seulement ce que F4 fait chez nous et qu'on peut vérifier :
 
1. **Dénombrement exact par valeur (`comptageParVariable`)** : pour chaque suspect, lieu ou objet non éliminé, le joueur voit exactement combien de scénarios complets restent compatibles avec cette valeur. Une piste possible dans 1 seul scénario se distingue ainsi d'une piste présente dans 15 scénarios.
2. **Mesure de l'élagage (`noeudsVisites`)** : le solveur compare les nœuds explorés à l'arbre complet, ce qui chiffre l'effet des indices.
3. **Généralité CSP à `n` variables et clauses composables** : le moteur accepte un nombre quelconque de catégories et gère les éliminations directes comme les contraintes entre variables (implications et disjonctions).
 
### Autonomie vis-à-vis des autres features (`v0.1.0`)
 
Pour livrer F4 sans dépendre de F1 (Génération), F2 (Solveur) et F3 (Monde) :
 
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
 
![Part IA par compétence : F4 Filtrage d'hypothèses](part-ia/f4-filtrage-hypotheses.svg)
 
### Diagramme de classe
 
![Diagramme de classe du module Filtrage d'hypothèses (F4)](outils/f4-diagramme-classe.svg)
 
## F1 : Enquête du jour (v0.2.0)
 
Fiche : `doc/features/v0.2.0-F1-enquete-du-jour.md`.
 
|             |                                             |
| ----------- | ------------------------------------------- |
| Version     | v0.2.0                                      |
| Responsable | Steven KAMEL (`@Stevenkml`)                 |
| Algorithmes | Distance de Jaccard et génération par rejet |
| Issue       | #34                                         |
| Branche     | `feature/34-enquete-du-jour`                |
 
### 1. Idéation
 
#### Besoin
 
Dans la v0.1.0, le joueur peut générer une enquête cohérente avec exactement une solution. Mais deux joueurs n'ont pas forcément la même enquête, et certaines affaires se ressemblent.
 
Cette fonctionnalité propose chaque jour une enquête commune à tous les joueurs, suffisamment différente de celles des 30 jours précédents. Elle suit la nouvelle orientation de PROCTOR, inspirée des jeux quotidiens comme Wordle. Le mode de génération initial reste disponible comme mode d'entraînement, indépendant de l'enquête quotidienne.
 
#### Scénarios d'usage
 
- En tant que joueur, je consulte l'enquête du jour afin de résoudre la même affaire que les autres joueurs.
- En tant que joueur, je découvre une nouvelle enquête chaque jour afin de ne pas rejouer la même affaire.
- En tant que joueur, je retrouve la même enquête lorsque je me reconnecte durant la journée.
- En tant que joueur, je peux générer des enquêtes d'entraînement sans modifier l'enquête quotidienne.
 
#### Modèle
 
L'entité pivot reste `Enquete`.
 
Les objets métier de la v0.1.0 sont conservés. De nouveaux composants gèrent la génération quotidienne, la diversité et la persistance.
 
| Élément | Rôle |
|---|---|
| `Enquete` | Représente une affaire générée |
| `Solution` | Représente la solution secrète |
| `Indice` | Représente une contrainte de résolution |
| `DistanceJaccard` | Calcule la distance entre deux ensembles |
| `SignatureEnquete` | Extrait les caractéristiques typées d'une solution |
| `GenerateurEnqueteDuJour` | Génère des candidats et contrôle leur diversité |
| `CatalogueEnqueteDuJour` | Sélectionne quatre suspects parmi dix |
| `GraineQuotidienne` | Calcule une graine à partir de la date et d'un secret |
| `ServiceGenerationEnqueteDuJour` | Orchestre la génération quotidienne |
| `EnqueteDuJourRepository` | Définit les opérations de persistance quotidienne |
| `EnqueteDuJourPersistenceAdapter` | Implémente la persistance et le verrouillage |
 
##### Invariants
 
- Une seule enquête quotidienne peut être enregistrée par date.
- Tous les joueurs consultant une même instance de l'application accèdent à la même enquête quotidienne enregistrée.
- Chaque enquête possède exactement une solution.
- Les contraintes métier de la v0.1.0 restent respectées.
- Chaque enquête quotidienne comporte quatre suspects distincts.
- La distance de Jaccard appartient à l'intervalle [0, 1].
- Les candidats acceptés respectent le seuil de diversité par rapport aux enquêtes des 30 jours précédents.
- Le nombre de tentatives de génération est limité à 100.
- Les candidats rejetés ne sont pas persistés.
- La solution secrète et la graine ne sont pas directement exposées par l'API.
- La génération d'une enquête d'entraînement ne modifie pas l'enquête quotidienne.
 
#### Algorithme
 
##### Principe
 
La génération quotidienne repose sur cinq mécanismes :
 
1. La sélection quotidienne de quatre suspects parmi un catalogue de dix.
2. Une graine pseudo-aléatoire dérivée de la date et d'un secret.
3. La génération sous contraintes de la v0.1.0.
4. La comparaison des enquêtes par distance de Jaccard.
5. Le rejet des candidats ne respectant pas le seuil de diversité.
 
Quand une enquête quotidienne est demandée, le système vérifie s'il en existe déjà une pour la date courante, dans le fuseau horaire `Europe/Paris`. Si oui, il la retourne directement.
 
Sinon, il prend un verrou transactionnel et vérifie une seconde fois l'existence de l'enquête, au cas où une autre requête l'aurait créée entre-temps. Il consulte ensuite les enquêtes des 30 jours précédents et génère un candidat.
 
Un candidat trop similaire à une enquête de l'historique est rejeté, et le système recommence. Le premier candidat qui respecte toutes les contraintes est enregistré et retourné. Après 100 tentatives infructueuses, la génération échoue explicitement.
 
##### Distance de Jaccard
 
La distance de Jaccard entre deux ensembles A et B est définie par :
 
```text
dJ(A, B) = 1 - |A ∩ B| / |A ∪ B|
```
 
Une distance de 0 correspond à deux ensembles identiques, une distance de 1 à deux ensembles disjoints. Par convention, la distance entre deux ensembles vides est égale à 0.
 
Chaque enquête est représentée par un ensemble de quatre caractéristiques typées issues de sa solution :
 
- Coupable.
- Lieu.
- Horaire.
- Moyen d'accès.
 
Exemple de signature :
 
```text
COUPABLE:Thomas
LIEU:Salle informatique
HORAIRE:DIX_HEURES
ACCES:BADGE
```
 
Le typage des caractéristiques évite les confusions entre les différentes variables.
 
##### Choix du seuil de diversité
 
Nous avions d'abord envisagé un seuil de 0,5. Les essais ont montré qu'il était trop restrictif, vu la taille des domaines et les contraintes métier.
 
Pour deux signatures contenant chacune quatre caractéristiques, si k caractéristiques sont différentes, la distance vaut :
 
```text
dJ = 2k / (4 + k)
```
 
| Caractéristiques différentes | Distance de Jaccard |
| ---------------------------: | ------------------: |
|                            0 |                   0 |
|                            1 |                 0,4 |
|                            2 |               0,667 |
|                            3 |               0,857 |
|                            4 |                   1 |
 
Un seuil de 0,5 impose donc au minimum deux caractéristiques différentes.
 
Or, le moyen d'accès est déterminé par le lieu. Deux solutions partageant le même lieu et le même horaire ne peuvent différer que par leur coupable.
 
Avec trois lieux et trois horaires, il existe au maximum neuf couples lieu-horaire distincts. Il est donc impossible de maintenir 31 enquêtes mutuellement compatibles avec un seuil de 0,5 dans ces conditions.
 
Le seuil retenu est de **0,4**.
 
Avec ce seuil, une solution acceptée diffère d'au moins une caractéristique de chacune des solutions de l'historique. La même solution ne peut donc pas revenir pendant la fenêtre de comparaison, mais les récits peuvent rester proches.
 
##### Extension du catalogue de suspects
 
Le catalogue initial de quatre suspects permettait seulement 19 solutions respectant les contraintes métier.
 
C'était trop peu pour proposer une solution différente chaque jour en tenant compte des 30 jours précédents. Le catalogue quotidien est donc passé à dix suspects :
 
| Suspect | Autorisations spécifiques | Horaires de présence |
| ------- | ------------------------- | -------------------- |
| Alice   | Clé                       | 9 h, 10 h            |
| Thomas  | Badge                     | 10 h, 11 h           |
| Emma    | Clé, badge                | 9 h, 10 h, 11 h      |
| Lucas   | Aucune                    | 9 h, 11 h            |
| Sarah   | Clé                       | 9 h, 10 h, 11 h      |
| Hugo    | Badge                     | 9 h, 10 h, 11 h      |
| Chloé   | Clé, badge                | 9 h, 10 h, 11 h      |
| Nathan  | Clé                       | 9 h, 11 h            |
| Julie   | Badge                     | 9 h, 10 h            |
| Adam    | Clé, badge                | 9 h, 10 h, 11 h      |
 
Les lieux en accès libre restent accessibles sans autorisation spécifique.
 
Le catalogue global permet 57 solutions respectant les contraintes métier.
 
Chaque jour, quatre suspects sont sélectionnés sans remise à partir d'un mélange pseudo-aléatoire déterminé par la date.
 
Le nombre de groupes distincts possibles est :
 
```text
C(10, 4) = 210
```
 
Ces 210 groupes ne correspondent pas nécessairement à 210 solutions différentes.
 
Les suspects changent ainsi d'un jour à l'autre, et l'enquête garde une taille adaptée au joueur.
 
##### Sécurisation de la graine quotidienne
 
Si la graine dépendait uniquement de la date, qui est publique, un joueur pourrait reproduire la génération. Pour limiter ce risque, nous la calculons avec HMAC-SHA256.
 
```text
empreinte = HMAC-SHA256(secret, "PROCTOR:" + date)
 
graine = 64 premiers bits de l'empreinte
```
 
Cette graine initialise un générateur pseudo-aléatoire produisant les graines successives des candidats.
 
Le secret peut être fourni par la variable d'environnement :
 
```text
CLUEDO_DAILY_SECRET
```
 
Lorsqu'aucun secret n'est configuré, un secret aléatoire est utilisé.
 
En production, un secret stable doit être configuré afin de conserver la reproductibilité de la génération à configuration et historique identiques.
 
Cette protection empêche de reproduire directement la génération à partir de la date. Ce n'est pas une garantie cryptographique complète, en particulier parce que la génération des candidats repose ensuite sur `java.util.Random`.
 
##### Pseudo-code
 
```text
obtenirEnqueteDuJour():
 
    date <- dateCourante(Europe/Paris)
 
    Si une enquête existe pour cette date :
        Retourner cette enquête
 
    Acquérir le verrou transactionnel
 
    date <- dateCourante(Europe/Paris)
 
    Si une enquête existe pour cette date :
        Retourner cette enquête
 
    historique <- enquêtes de [date - 30 jours, date[
 
    suspects <- sélectionnerQuatreSuspects(date)
 
    graine <- HMAC_SHA256(secret, date)
 
    alea <- initialiserGenerateur(graine)
 
    Pour tentative de 0 à 99 :
 
        graineCandidate <- alea.nextLong()
 
        candidat <- genererAffaire(
            suspects,
            lieux,
            horaires,
            moyensAcces,
            graineCandidate
        )
 
        Si candidat existe :
 
            Si pour toute enquête de historique,
               distanceJaccard(candidat, enquête) >= 0,4 :
 
                Enregistrer candidat pour la date
 
                Retourner candidat
 
    Lever une erreur de génération
```
 
La génération, le contrôle de diversité et l'enregistrement sont coordonnés au sein d'une transaction.
 
##### Exemple
 
Enquête A :
 
- Coupable : Thomas.
- Lieu : Salle informatique.
- Horaire : 10 h.
- Moyen d'accès : Badge.
 
Enquête B :
 
- Coupable : Thomas.
- Lieu : Salle informatique.
- Horaire : 11 h.
- Moyen d'accès : Badge.
 
Les deux enquêtes partagent trois caractéristiques et leur union contient cinq caractéristiques.
 
```text
dJ(A, B) = 1 - 3/5 = 0,4
```
 
Avec le seuil retenu de 0,4, l'enquête B est acceptable par rapport à A.
 
Elle doit également respecter ce seuil par rapport à toutes les autres enquêtes présentes dans l'historique.
 
##### Complexité
 
Soit :
 
- m : nombre de caractéristiques par enquête.
- h : nombre d'enquêtes dans l'historique.
- t : nombre maximal de tentatives.
- G : coût de génération d'une affaire, comprenant le CSP, la génération des indices et la vérification d'unicité.
 
Avec des ensembles de hachage, le calcul de la distance de Jaccard coûte O(m) en moyenne.
 
La comparaison d'un candidat avec l'historique coûte O(h × m).
 
La complexité temporelle de la génération par rejet est donc :
 
```text
O(t × (G + h × m))
```
 
Dans notre implémentation :
 
```text
m = 4
h <= 30
t <= 100
```
 
Le coût de comparaison est borné. Le coût algorithmique principal reste celui de la génération sous contraintes et de la vérification d'unicité.
 
Cette analyse ne comprend pas les entrées-sorties de la base de données ni le temps d'attente éventuel du verrou transactionnel.
 
##### Structures de données
 
- Ensembles de hachage pour les caractéristiques.
- Listes pour les domaines et les enquêtes historiques.
- `LocalDate` pour identifier la date quotidienne.
- `Random` pour la génération pseudo-aléatoire des candidats.
- HMAC-SHA256 pour la dérivation de la graine.
- UUID pour identifier chaque enquête.
 
##### Alternatives écartées
 
- Génération purement aléatoire : aucune garantie de diversité entre les enquêtes acceptées.
- Comparaison des identifiants : deux enquêtes possédant des UUID différents peuvent avoir une solution identique.
- Comparaison avec tout l'historique : coût croissant et risque d'épuisement des combinaisons.
- Seuil de 0,5 : trop restrictif avec les domaines actuels.
- Affichage quotidien des dix suspects : augmentation de la taille des enquêtes et du nombre d'indices.
- Graine calculée uniquement à partir de la date : reproduction potentiellement accessible aux joueurs.
 
#### Impact sur les couches
 
##### Base de données
 
La migration Flyway `V10__generation_enquete_du_jour.sql` introduit deux tables.
 
| Table                         | Rôle                                             |
| ----------------------------- | ------------------------------------------------ |
| `generation_enquete_du_jour`  | Association unique entre une date et une enquête |
| `generation_verrou_quotidien` | Support du verrou transactionnel                 |
 
La date est la clé primaire de la première table.
 
L'identifiant de l'enquête est une clé étrangère vers `generation_enquete`, avec une contrainte d'unicité.
 
L'historique est récupéré sur l'intervalle :
 
```text
[date courante - 30 jours, date courante[
```
 
Le verrouillage repose sur une lecture `SELECT FOR UPDATE`.
 
La transaction utilise le niveau d'isolation `READ_COMMITTED`.
 
Une seconde vérification après acquisition du verrou permet de récupérer une enquête éventuellement créée par une requête concurrente.
 
##### Backend
 
- Implémentation de la distance de Jaccard.
- Extraction des signatures des solutions.
- Sélection quotidienne des suspects.
- Génération pseudo-aléatoire sécurisée par une graine dérivée avec HMAC-SHA256.
- Réutilisation du générateur CSP existant.
- Contrôle de diversité par génération et rejet.
- Persistance de l'enquête quotidienne.
- Gestion transactionnelle des accès concurrents.
- Gestion explicite des échecs de génération.
 
L'architecture hexagonale de la v0.1.0 est conservée.
 
##### API REST
 
| Méthode | Endpoint                   | Fonction                           |
| ------- | -------------------------- | ---------------------------------- |
| POST    | `/api/v1/enquetes`         | Générer une enquête d'entraînement |
| GET     | `/api/v1/enquetes/{id}`    | Consulter une enquête existante    |
| GET     | `/api/v1/enquetes/du-jour` | Obtenir l'enquête quotidienne      |
 
Le nouvel endpoint retourne un statut HTTP 200 lorsque l'enquête est disponible.
 
La première consultation peut déclencher sa génération et son enregistrement.
 
L'en-tête `Cache-Control: no-store` empêche la conservation d'une réponse quotidienne obsolète par les caches HTTP.
 
La réponse contient les suspects, les lieux, les horaires, les moyens d'accès et les indices.
 
La solution et la graine ne sont pas directement retournées.
 
##### Frontend
 
L'interface Angular de génération propose deux modes :
 
- Enquête du jour.
- Entraînement.
 
Le mode quotidien permet de consulter l'affaire commune aux joueurs.
 
Le mode entraînement permet de générer de nouvelles affaires indépendamment de l'enquête quotidienne.
 
L'interface affiche les domaines, les suspects et leurs autorisations, ainsi que les indices.
 
Les états de chargement et les erreurs sont pris en charge.
 
Les boutons sont désactivés pendant une requête afin d'éviter les appels simultanés depuis le composant.
 
#### Critères d'acceptation
 
- Une enquête quotidienne peut être générée.
- Deux demandes pour la même date retournent la même enquête enregistrée.
- Une seule enquête est enregistrée par date.
- La distance de Jaccard est correctement calculée.
- Les enquêtes des 30 jours précédents sont comparées.
- Les candidats trop similaires sont rejetés.
- Le nombre de tentatives est limité.
- Un échec de génération est correctement géré.
- Chaque enquête générée possède une solution unique.
- Quatre suspects distincts sont sélectionnés parmi dix.
- La solution secrète et la graine ne sont pas directement exposées.
- L'enquête quotidienne est persistée en base H2.
- L'enquête quotidienne est accessible par l'API.
- L'enquête quotidienne est affichée dans Angular.
- Les modes quotidien et entraînement sont indépendants.
- Les accès concurrents sont testés.
- Les tests existants restent fonctionnels.
- *(non vérifié)* La persistance et la concurrence sont validées sur PostgreSQL.
- *(non vérifié)* L'enquête quotidienne est intégrée au parcours de déduction et de score collectif.
 
#### Limites connues
 
- La diversité est mesurée sur la solution et non sur la totalité du récit.
- Le seuil de 0,4 garantit au minimum une caractéristique différente, mais ne garantit pas une diversité importante entre toutes les affaires.
- Une solution peut être proposée à nouveau après sa sortie de la fenêtre historique.
- La génération peut échouer après épuisement des 100 tentatives.
- Les résultats de simulation ne constituent pas une preuve de réussite pour toutes les dates et toutes les graines.
- La difficulté des enquêtes n'est pas encore contrôlée.
- Les indices sont actuellement affichés simultanément et permettent une résolution relativement directe par élimination.
- La génération quotidienne est déclenchée à la première consultation et non par une tâche planifiée.
- La création initiale par une requête GET est un effet de bord à traiter quand l'API évoluera.
- Un secret stable doit être configuré en production.
- La validation de la persistance et du verrouillage sur PostgreSQL reste à effectuer.
- L'intégration avec les modules de déduction et de score nécessite une harmonisation des modèles de données et des identifiants.
 
### 2. Bilan
 
#### Expérimentations
 
Nous avons testé plusieurs configurations sur 365 jours.
 
| Configuration       | Seuil | Jours générés | Taux de réussite |
| ------------------- | ----: | ------------: | ---------------: |
| 4 suspects parmi 10 |   0,5 |       108/365 |          29,59 % |
| 5 suspects parmi 10 |   0,5 |       108/365 |          29,59 % |
| 4 suspects parmi 10 |   0,4 |       365/365 |            100 % |
| 5 suspects parmi 10 |   0,4 |       365/365 |            100 % |
| 10 suspects         |   0,4 |       365/365 |            100 % |
 
La configuration retenue est celle de quatre suspects parmi dix, avec un seuil de 0,4.
 
Une simulation automatisée supplémentaire sur 3 650 jours consécutifs a été réalisée avec une graine dérivée d'un secret de test fixe.
 
| Indicateur                                        | Résultat |
| ------------------------------------------------- | -------: |
| Nombre de jours simulés                           |    3 650 |
| Enquêtes générées                                 |    3 650 |
| Échecs                                            |        0 |
| Taux de réussite observé                          |    100 % |
| Distance minimale observée                        |      0,4 |
| Répétitions interdites dans la fenêtre historique |        0 |
 
 
 
#### Tests
 
Les tests couvrent :
 
| Composant                            | Vérifications                                                              |
| ------------------------------------ | -------------------------------------------------------------------------- |
| `DistanceJaccard`                    | Ensembles identiques, disjoints, intersection partielle et ensembles vides |
| `SignatureEnquete`                   | Extraction et comparaison des caractéristiques                             |
| `GenerateurEnqueteDuJour`            | Diversité, rejet, reproductibilité et limites de génération                |
| `CatalogueEnqueteDuJour`             | Sélection de quatre suspects distincts                                     |
| `GraineQuotidienne`                  | Stabilité, influence de la date et du secret                               |
| `SimulationDiversiteTest`            | Simulation de 3 650 jours                                                  |
| `ServiceGenerationEnqueteDuJourTest` | Orchestration, historique, verrouillage et gestion des erreurs             |
| Persistance                          | Enregistrement, consultation et contraintes d'unicité                      |
| Concurrence                          | Dix demandes simultanées et annulation transactionnelle                    |
| API REST                             | Consultation quotidienne, stabilité et absence de solution exposée         |
| Angular                              | Affichage, chargement, erreurs et indépendance des modes                   |
 
##### Résultats globaux
 
Les tests complets du projet ont été exécutés le 11 décembre 2026.
 
| Indicateur    | Backend Java | Frontend Angular |
| ------------- | -----------: | ---------------: |
| Tests réussis |          269 |               29 |
| Échecs        |            0 |                0 |
| Erreurs       |            0 |                0 |
 
Au total, 298 tests ont été exécutés avec succès.
 
Ces chiffres concernent l'ensemble du projet et non uniquement F1.
 
Les tests d'intégration backend utilisent une base H2.
 
##### Validation fonctionnelle
 
Nous avons aussi vérifié le comportement à la main, avec Spring Boot et Angular. Trois consultations successives de l'enquête quotidienne ont retourné le même identifiant, puis trois générations d'entraînement ont produit trois identifiants distincts. Une nouvelle consultation de l'enquête quotidienne a ensuite retourné l'identifiant quotidien initial : les deux modes sont bien indépendants pendant l'exécution de l'application.
 
#### Couverture JaCoCo
 
Le rapport de couverture a été généré à partir de l'exécution complète des tests Java.
 
##### Couverture globale du projet
 
| Indicateur                               | Couverture |
| ---------------------------------------- | ---------: |
| Instructions                             |       96 % |
| Branches                                 |       87 % |
| Classes couvertes au moins partiellement |    109/109 |
 
##### Couverture du module generation
 
| Package                              | Instructions | Branches |
| ------------------------------------ | -----------: | -------: |
| `generation.domain`                  |         97 % |     91 % |
| `generation.application.service`     |         96 % |    100 % |
| `generation.adapter.out.persistence` |         99 % |    100 % |
| `generation.adapter.in.web`          |         92 % |    100 % |
| `generation.config`                  |         88 % |     50 % |
 
Ces résultats concernent le module de génération dans son ensemble, incluant les fonctionnalités des versions v0.1.0 et v0.2.0.
 
Une couverture élevée ne prouve toutefois pas l'absence de défauts.
 
#### Part IA / part humaine
 
L'IA a servi d'assistant pour l'implémentation,
la rédaction des tests et le débogage.
 
Les décisions techniques, les expérimentations,
les exécutions locales et les validations fonctionnelles
ont été contrôlées par un humain.
 
Les pourcentages suivants correspondent aux estimations
de contribution IA pour la fonctionnalité F1 v0.2.0.
 
| Compétence | Part IA | Plafond |
|---|---:|---:|
| Idéation | 25 % | 30 % |
| Conception | 30 % | 30 % |
| Spécification | 40 % | 40 % |
| Algorithmique | 30 % | 30 % |
| Validation | 10 % | 20 % |
| Code | 70 % | 70 % |
| Tests | 50 % | 60 % |
| CI/CD | 0 % | 80 % |
| Rédaction | 70 % | 70 % |
| Débogage | 70 % | 70 % |
 
La contribution moyenne estimée de l'IA est de :
 
- 27 % pour les compétences de haut niveau.
- 52 % pour les compétences de bas niveau.
 
![Part IA : F1 v0.2.0](part-ia/f1-enquete-du-jour.svg)
 
#### Diagramme de classes
 
Diagramme de classes : voir la fiche `doc/features/v0.2.0-F1-enquete-du-jour.md`, affichée sur GitHub.
 
Il donne une vue simplifiée des principaux composants introduits ou réutilisés pour la génération quotidienne.
 
#### Perspectives
 
Pour la suite, nous envisageons :
 
- L'intégration de l'enquête quotidienne avec les modules de déduction et de score.
- La consultation progressive des indices.
- La validation de l'accusation finale.
- Le contrôle de la difficulté des enquêtes.
- L'enrichissement des caractéristiques utilisées pour mesurer la diversité.
 
 
 
## F2 : Évaluation de la difficulté (v0.2.0)
 
Fiche : `doc/features/v0.2.0-F2-evaluation-difficulte.md`.
 
| | |
|---|---|
| Version | v0.2.0 |
| Responsable | Rafael RODRIGUES (`@rdsrafa`) |
| Algorithme(s) | Calcul de la profondeur d'un arbre de preuve logique (propagation AC-3 avec traçage des dépendances) |
 
### 1. Idéation
 
#### Besoin
Un joueur qui ouvre une affaire ne sait pas si elle est à sa portée, et un enseignant qui écrit une enquête ne sait pas si elle est trop facile ou trop difficile. À la main, c'est difficile à juger : le nombre d'indices ne suffit pas, car trois indices en chaîne (chacun ne servant qu'après le précédent) sont plus durs à exploiter que dix indices indépendants.
 
L'outil rejoue la déduction comme le ferait un joueur, par rondes : à chaque ronde, il retire toutes les valeurs devenues impossibles d'après un indice et les retraits précédents. Il mesure la longueur de la plus longue chaîne de retraits dépendants (la profondeur de la preuve) et en déduit un niveau : FACILE, MOYENNE ou DIFFICILE. Il conserve la liste des étapes avec leurs dépendances, pour pouvoir expliquer la déduction plus tard (v1.0.0).
 
Le niveau se déduit de la profondeur de la preuve : 
 
- FACILE : une profondeur de 0 à 2;
- MOYENNE : une profondeur de 3 à 4;
- DIFFICILE : une profondeur de 5 et plus.
 
Ces seuils sont provisoires.
 
#### Scénarios d'usage
 
- *En tant que joueur ou joueuse*, je veux connaître la difficulté d'une enquête **afin de choisir une affaire adaptée à mon niveau**.
- *En tant qu'enseignant*, je veux évaluer l'enquête que j'ai écrite **afin de savoir si elle est trop facile ou trop difficile avant de la distribuer**.
 
 
#### Modèle
 
- **Étape de preuve** : le retrait d'une valeur du domaine d'une variable. Elle porte la variable, la valeur retirée, son niveau (le numéro de la ronde), sa cause (l'indice ou la contrainte qui la justifie) et la liste des étapes dont elle dépend.
- **Niveau d'une étape** : 1 si elle ne s'appuie que sur des indices ; sinon 1 + le plus grand niveau des étapes dont elle dépend. Si une valeur peut être retirée de plusieurs façons, on retient le niveau le plus bas.
- **Profondeur de la preuve** : le plus grand niveau de toutes les étapes (0 si aucune valeur n'est retirée).
- **Évaluation de difficulté** : le résultat renvoyé, avec la profondeur, le niveau de difficulté (FACILE, MOYENNE, DIFFICILE), un indicateur « hypothèses nécessaires » et la liste des étapes.
 
Invariants :
 
- une étape n'a que des étapes de niveau strictement inférieur comme dépendances ;
- le niveau d'une étape est supérieur ou égal à 1 ;
- les listes (dépendances, étapes) sont copiées et non modifiables ;
- l'évaluation ne modifie pas l'enquête reçue.
 
#### Algorithme
 
**Principe.** On rejoue la propagation de contraintes (AC-3) par « rondes » synchrones. Dans une ronde, on repère toutes les valeurs qui n'ont plus de support d'après les domaines du début de la ronde, puis on les retire toutes en même temps. Le niveau d'un retrait est le numéro de la ronde où il a lieu. La profondeur de la preuve est le numéro de la dernière ronde qui a retiré quelque chose. Contrairement à AC-3 avec sa file d'arcs, le résultat ne dépend pas de l'ordre de traitement : une valeur est retirée à la première ronde où elle le peut, donc à son niveau minimal.
 
**Règle de niveau.** Un retrait qui ne s'appuie que sur des indices est de niveau 1. Un retrait qui n'est possible qu'à cause d'autres retraits est de niveau 1 + le plus grand niveau de ces retraits. Si une valeur peut être retirée de plusieurs façons, on garde le niveau le plus bas.
 
**Données.**
 
- `domaines` : copie de travail des domaines (l'enquête reçue n'est jamais modifiée).
- `etapes` : liste d'étapes, une par valeur retirée. Chaque étape contient la variable, la valeur, le niveau, la cause (l'indice d'exclusion, ou la contrainte dont l'arc a échoué) et la liste de ses dépendances (les étapes dont elle découle).
- `etapeDe` : table (variable, valeur) vers étape, pour retrouver une dépendance rapidement.
 
**Pseudo-code.**
 
    evaluer(variables, exclusions, contraintes):
        domaines <- copie des domaines complets des variables
        etapes <- liste vide
        arcs <- chaque contrainte, dans les deux sens (c et son inverse)
        ronde <- 0
 
        repeter:
            ronde <- ronde + 1
            aRetirer <- liste vide          // on ne modifie PAS domaines pendant la ronde
 
            // 1. retraits dus aux exclusions (seulement à la ronde 1)
            si ronde = 1:
                pour chaque exclusion (variable x, valeur v):
                    si v est dans domaines[x]:
                        ajouter (x, v, cause = « x ne peut pas être v », dependances = vide) à aRetirer
 
            // 2. retraits dus au manque de support
            pour chaque arc c (x -> y):
                pour chaque valeur v dans domaines[x]:
                    si aucune valeur w dans domaines[y] ne satisfait c(v, w):
                        dependances <- les étapes de etapes portant sur y (donc retirées aux rondes
                                       précédentes) dont la valeur w' vérifie c(v, w')
                        si (x, v) n'est pas déjà dans aRetirer:
                            ajouter (x, v, cause = c, dependances) à aRetirer
 
            // 3. application simultanée
            si aRetirer est vide: sortir de la boucle
            pour chaque retrait de aRetirer:
                retirer la valeur de domaines
                créer l'étape (niveau = ronde) et l'ajouter à etapes
 
        profondeur <- ronde - 1          // la dernière ronde n'a rien retiré
 
        si un domaine est vide:
            erreur 422 (aucune solution)
        si tous les domaines sont de taille 1:
            niveau <- FACILE si profondeur <= 2 ; MOYENNE si <= 4 ; DIFFICILE sinon
            résultat (profondeur, niveau, hypothèses = faux, etapes)
        sinon:                                         // la propagation seule ne conclut pas
            remettre dans les variables les domaines réduits
            n <- compterSolutions(variables, contraintes)   // retour arrière, plafond 2
            si n = 1: résultat (profondeur, niveau = DIFFICILE, hypothèses = vrai, etapes)
            sinon:    erreur 422 (aucune ou plusieurs solutions)
 
 
**Pourquoi les dépendances sont justes.** Si une valeur v est sans support à la ronde k, elle en avait encore un à la ronde k-1. Au moins un des supports retirés à la ronde k-1 est donc la cause, et le niveau de v vaut bien 1 + le plus grand niveau de ses dépendances. La profondeur est la longueur de la plus longue chaîne d'étapes dépendantes.
 
**Complexité.** On note V le nombre total de valeurs dans les domaines de départ, C le nombre de contraintes et d la taille maximale d'un domaine. Chaque ronde qui continue retire au moins une valeur, donc il y a au plus V rondes. Une ronde parcourt chaque arc (deux par contrainte) et, pour chacun, jusqu'à d² couples de valeurs, soit O(C·d²). Au total, O(V·C·d²) dans le pire cas : pour l'enquête de référence (V = 6, C = 3, d = 3), cela fait au plus quelques centaines d'opérations, et en pratique 4 rondes. C'est très suffisant pour des enquêtes de campus. La phase de comptage des solutions n'a lieu que si la propagation ne conclut pas.
 
**Alternatives écartées.** Garder la file d'arcs d'AC-3 et calculer le niveau au fil du retrait : le résultat dépend de l'ordre de traitement. Compter le nombre d'indices ou d'étapes : trois indices en chaîne sont plus durs que dix indices indépendants.
 
**Un indice = un arc.** Chaque indice est une contrainte binaire distincte : le moteur vérifie le support arc par arc et ne combine jamais plusieurs indices en une seule étape. Un raisonnement qu'un humain fait d'un coup (« personne n'a accès au serveur ») compte donc pour plusieurs étapes.
 
**Décisions de seuils et de cas limites.**
 
- Seuils provisoires : profondeur 1 à 2 = FACILE ; 3 à 4 = MOYENNE ; 5 et plus = DIFFICILE (à calibrer sur des cas réels). Profondeur 0 (domaines déjà réduits à une valeur) = FACILE.
- Propagation insuffisante mais solution unique : DIFFICILE.
- Zéro solution ou plusieurs solutions : erreur 422.
 
**Exemple déroulé (enquête de référence).** Coupable = {Alice, Bob, Chloé}, Lieu = {salle, imprimante, serveur}. Indices : le lieu n'est pas la salle ; Alice n'a accès qu'à la salle ; Chloé n'a accès qu'à la salle ; Bob n'a accès qu'à l'imprimante.
 
- Ronde 1 : `salle` est retiré (exclusion). Niveau 1. Aucun autre retrait : chaque indice pris seul laisse un support à `serveur`.
- Ronde 2 : Alice et Chloé n'ont plus de lieu compatible (leur seul lieu a disparu). Niveau 2, dépendance : l'étape `salle`.
- Ronde 3 : il ne reste que Bob, et son indice exclut `serveur`. `serveur` est retiré au niveau 3, avec Alice et Chloé pour dépendances.
- Ronde 4 : rien à retirer. Fin.
- Profondeur 3, niveau MOYENNE. Résultat : Coupable = {Bob}, Lieu = {imprimante}.
 
Sans l'indice de Bob (3 indices), Bob garde deux lieux possibles : la propagation ne conclut pas, le retour arrière compte 2 solutions, et l'API répond 422.
 
 
**Démonstration (API).** Avec le back lancé (`./gradlew bootRun --args='--spring.profiles.active=h2,demo'`), cette requête évalue l'enquête de référence :
 
```bash
curl -s -X POST http://localhost:8080/api/v1/deduction/difficulte \
  -H 'Content-Type: application/json' \
  -d '{"variables":{"Coupable":["Alice","Bob","Chloé"],"Lieu":["salle","imprimante","serveur"]},
       "indices":[{"type":"EXCLUSION","variable":"Lieu","valeur":"salle"},
                  {"type":"IMPLICATION","variableX":"Coupable","valeurX":"Alice","variableY":"Lieu","valeursAutoriseesY":["salle"]},
                  {"type":"IMPLICATION","variableX":"Coupable","valeurX":"Chloé","variableY":"Lieu","valeursAutoriseesY":["salle"]},
                  {"type":"IMPLICATION","variableX":"Coupable","valeurX":"Bob","variableY":"Lieu","valeursAutoriseesY":["imprimante"]}]}'
```
 
Réponse (200) : `profondeur` vaut 3, `niveau` vaut `MOYENNE`, `hypothesesNecessaires` vaut `false`. Les quatre étapes sont `Lieu=salle` (niveau 1), `Coupable=Alice` et `Coupable=Chloé` (niveau 2, dépendance `Lieu=salle`), puis `Lieu=serveur` (niveau 3, dépendances `Coupable=Alice` et `Coupable=Chloé`). C'est le déroulé calculé à la main ci-dessus.
 
#### Impact sur les couches
 
- **BD** : aucune migration (le calcul est sans état).
- **Back** : module `solveur`. Domain : modèle de preuve (`EtapePreuve`, `EvaluationDifficulte`, `NiveauDifficulte`) et algorithme (`EvaluateurProfondeur`). Application : port `EvaluerDifficulteUseCase` et `EvaluerDifficulteService`. Adapters : `DifficulteController`, `DifficulteResponse`, `EtapeDto`. Config : bean dans `SolveurConfiguration`.
- **API** : `POST /api/v1/deduction/difficulte`, avec le même corps que `/api/v1/deduction/resoudre`. Réponses : 200 (profondeur, niveau, hypothèses nécessaires, étapes), 400 (variable ou type d'indice inconnu), 422 (aucune ou plusieurs solutions).
- **Front** : non livré dans la v0.2.0, reporté à la v1.0.0 ; la feature se démontre par l'API.
 
#### Critères d'acceptation
 
- L'enquête de référence à 4 indices a une profondeur de 3 (niveau MOYENNE) et 4 étapes.
- La même enquête sans l'indice de Bob (plusieurs solutions) répond 422.
- Deux enquêtes de 3 indices ont des profondeurs différentes (3 en chaîne, 1 pour des indices indépendants).
- Une enquête sans solution (domaine vide) répond 422.
- Une variable inconnue ou un type d'indice inconnu répond 400.
- Une enquête que la propagation ne résout pas mais qui a une solution unique est classée DIFFICILE, avec `hypothesesNecessaires` à vrai.
- L'évaluation ne modifie pas les domaines de l'enquête reçue.
- Chaque étape de niveau supérieur à 1 dépend d'étapes de niveau strictement inférieur.
 
#### Limites connues
 
- Seuils provisoires (FACILE jusqu'à 2, MOYENNE 3 à 4, DIFFICILE à partir de 5), à calibrer sur des enquêtes réelles.
- Un indice = un arc : la profondeur dépend de la façon de découper les indices, car le solveur ne combine pas plusieurs indices en une seule étape.
- Une seule preuve est suivie (le niveau le plus bas par valeur), pas toutes les preuves possibles.
- Contraintes binaires et exclusions uniquement ; pas d'évaluation des hypothèses en profondeur (le cas « hypothèses nécessaires » est classé DIFFICILE sans mesurer la profondeur du retour arrière).
- L'enquête est saisie dans le corps de la requête : l'écran utilise une enquête fixe, sans formulaire de saisie (même limite que F2 v0.1.0). Le branchement sur l'enquête générée par le module `generation` (lecture par identifiant) et le stockage des enquêtes par niveau sont prévus pour la v1.0.0.
 
### 2. Bilan 
 
#### Tests
 
- **Unitaires du domaine** : 28 tests (algorithme : 11 dans `EvaluateurProfondeurTest` ; modèle : 9 dans `EtapePreuveTest`, 4 dans `EvaluationDifficulteTest` et 4 dans `NiveauDifficulteTest`).
- **Unitaires du service** : 4 tests (`EvaluerDifficulteServiceTest`).
- **Intégration de l'API** : 7 tests (`DifficulteControllerIT`, avec Spring et MockMvc).
- **Total** : 43 tests, tous verts.
 
Propriétés vérifiées :
 
- l'enquête de référence a une profondeur de 3 (niveau MOYENNE) et 4 étapes ;
- deux enquêtes avec le même nombre d'indices peuvent avoir des profondeurs différentes (3 contre 1) ;
- une chaîne de trois déductions donne la profondeur 3, avec les bonnes dépendances ;
- une enquête à plusieurs solutions ou sans solution est refusée (422) ;
- une enquête que la propagation ne résout pas mais qui a une solution unique est classée DIFFICILE ;
- une variable ou un type d'indice inconnu est refusé (400) ;
- l'évaluation ne modifie pas les domaines reçus ;
- les seuils de niveau (bornes 2/3 et 4/5) et les invariants du modèle (niveau, dépendances, listes non modifiables).
 
Couverture (JaCoCo) : 99 % pour `EvaluateurProfondeur`, 100 % pour `EtapePreuve`, `NiveauDifficulte` et `EvaluationDifficulte`, et 100 % pour le package `application.service`.
 
#### Part IA / part humaine
 
| Compétence | Part IA | Plafond |
|---|---|---|
| Idéation | 30% | 30 % |
| Conception | 45% | 30 % |
| Spécification | 35% | 40 % |
| Algorithmique | 40% | 30 % |
| Validation | 20% | 20 % |
| Code | 65% | 70 % |
| Tests | 45% | 60 % |
| CI/CD | 0% | 80 % |
| Rédaction | 70% | 70 % |
| Débogage | 65% | 70 % |
 
Dépassement de plafond : 
 
- __Algorithmique (40 % au lieu de 30 %)__ : L'idée générale et le squelette de la solution provenaient de Claude, mais j'ai conçu l'algorithme. Claude a ensuite apporté des corrections et des améliorations ponctuelles.
- __Conception (40 % au lieu de 30 %)__ :  Je me suis appuyé sur l'IA pour réfléchir à l'architecture et au découpage du problème en classes. Elle m'a aussi fourni un squelette de base pour structurer ces classes.
 
En revanche, j'ai écrit l'intégralité du code moi-même. J'ai d'abord cherché à résoudre les problèmes et à déboguer seul, et je demandais de l'aide à l'IA sur certaines corrections quand j'étais bloqué.
 
J'ai aussi beaucoup travaillé de mon côté pour comprendre le fonctionnement des classes et les choix de conception retenus.
 
### Annexe : araignée « part IA / part humaine » de F2
 
![Part IA par compétence : F2 Evaluation Difficulté ](part-ia/f2-evaluation-difficulte.svg)
 
## F3 : Campus du jour (v0.2.0)
 
Fiche : `doc/features/v0.2.0-F3-campus-du-jour.md`.
 
| | |
|---|---|
| Version | v0.2.0 |
| Responsable | Ilies HAMADENE (`@Deep0315`) |
| Algorithme(s) | Arbre couvrant aléatoire (Kruskal avec Union-Find) |
 
### 1. Idéation
 
#### Besoin
 
Avec un seul campus fixe, toutes les enquêtes utiliseraient les mêmes bâtiments et les mêmes trajets. Le jeu manquerait de variété, et un joueur qui aurait mémorisé les chemins d'une enquête à l'autre aurait un avantage injuste en compétition.
 
#### Scénarios d'usage
 
- *En tant que joueur, je souhaite découvrir un campus différent chaque jour afin de ne pas refaire les mêmes trajets.*
- *En tant que joueur, je souhaite sélectionner les bâtiments de l'enquête dans une liste afin de ne plus avoir à saisir leurs codes manuellement.*
 
#### Modèle
 
- `Batiment` et `Connexion` : réutilisés de la v0.1.0.
- `NiveauCampus` : FACILE, MOYENNE, DIFFICILE.
- `CampusGenere` : niveau, date, bâtiments et connexions.
- Noms des bâtiments : sélectionnés dans une liste fixe de noms (ex. « Amphi A », « Bibliothèque », « Labo info », « Cafétéria »…), puis attribués aux bâtiments selon la graine aléatoire. La liste contient au moins 24 noms, pour couvrir le niveau difficile.
 
Nombre de bâtiments selon le niveau :
 
| Niveau | Profondeur | Nombre de bâtiments |
|---|---:|---:|
| FACILE | 0 à 2 | 6 |
| MOYENNE | 3 à 4 | 14 |
| DIFFICILE | 5 et plus | 24 |
 
**Invariants (règles toujours vraies) :**
 
- Le campus doit être fortement connexe : chaque bâtiment doit pouvoir être rejoint depuis n'importe quel autre bâtiment. Les connexions sont donc présentes dans les deux sens.
- Le nombre de bâtiments doit correspondre au niveau choisi.
- Chaque connexion doit avoir une durée comprise entre 1 et 15 minutes.
- Une même date et un même niveau doivent toujours produire exactement le même campus.
 
#### Algorithme
 
**Principe :**
 
Le campus est généré à partir de la date du jour et du niveau de difficulté, qui servent à construire une graine aléatoire.
 
On commence par créer les bâtiments, puis toutes les paires possibles de bâtiments pouvant être reliées. Les chemins sont mélangés aléatoirement.
 
On utilise ensuite l'algorithme de Kruskal avec Union-Find pour construire un arbre couvrant : chaque chemin reliant deux groupes différents est conservé, puis les groupes sont fusionnés. Les chemins qui relient des bâtiments déjà dans le même groupe sont ignorés afin d'éviter les cycles.
 
Une fois que tous les bâtiments sont reliés, on ajoute des chemins supplémentaires pour rendre le campus plus varié.
 
**Exemple de déroulement avec 4 bâtiments :**
 
Au départ, les groupes sont `{A}`, `{B}`, `{C}`, `{D}`.
 
| Chemin | Décision | Équipes après le chemin |
|---|---|---|
| A–C | Gardé : deux groupes différents | {A,C}, {B}, {D} |
| B–D | Gardé : deux groupes différents | {A,C}, {B,D} |
| C–A | Ignoré : même groupe, cela créerait un cycle | {A,C}, {B,D} |
| A–B | Gardé : deux groupes différents | {A,B,C,D} |
 
Les trois chemins conservés sont donc A–C, B–D et A–B. Tous les bâtiments sont maintenant reliés.
 
**Chemins supplémentaires :**
 
Après l'arbre couvrant, on ajoute un chemin supplémentaire pour deux bâtiments, arrondi au supérieur :
 
- FACILE : 3 chemins supplémentaires.
- MOYENNE : 7 chemins supplémentaires.
- DIFFICILE : 12 chemins supplémentaires.
 
Ces chemins sont choisis parmi les paires qui ne sont pas encore reliées.
 
Chaque chemin reçoit une durée aléatoire comprise entre 1 et 15 minutes.
 
**Complexité :**
 
Avec V bâtiments et E chemins candidats :
 
- La génération des paires de bâtiments nécessite O(V²) opérations.
- Le mélange des chemins nécessite O(E).
- Kruskal avec Union-Find (avec compression de chemin) : O(E × log V) au pire, quasi linéaire en pratique.
- La mémoire utilisée est O(V + E).
 
E = V(V − 1) / 2
 
La génération complète est donc dominée par O(V²), puisque toutes les paires possibles sont considérées.
 
**Alternatives écartées :**
 
- Graphe totalement aléatoire : il pourrait produire des bâtiments isolés, sans chemin pour rejoindre les autres.
- BSP (Binary Space Partitioning) : cette méthode est plutôt adaptée à la création de cartes découpées en zones. Elle est moins adaptée à notre besoin de garantir directement la connexité du réseau de bâtiments.
 
#### Impact sur les couches
 
- **BD** : aucune migration. Le campus est entièrement déterminé par la date et le niveau : il est recalculé à chaque demande (quelques millisecondes), le stocker serait redondant.
- **Back** : module `campus` : `domain/generation` (NiveauCampus, UnionFind, GenerateurCampus, CampusGenere), port `CampusDuJourUseCase` et service `CampusDuJourService` ; Dijkstra de la v0.1.0 réutilisé.
- **API** : `GET /api/v1/campus/du-jour?niveau=…&date=…` (le campus du jour) et `GET /api/v1/campus/du-jour/trajets/verification?niveau=…&depart=…&arrivee=…&duree=…` ; codes 200, 400 (niveau inconnu, temps négatif) et 404 (bâtiment inconnu). La date est facultative : jour courant à Paris par défaut.
- **Front** : écran `/trajets` : choix du niveau, listes déroulantes des bâtiments du campus du jour, verdict du trajet.
 
#### Critères d'acceptation
 
- Le campus généré contient exactement 6 bâtiments au niveau facile.
- Le campus généré contient exactement 14 bâtiments au niveau moyen.
- Le campus généré contient exactement 24 bâtiments au niveau difficile.
- Tous les bâtiments peuvent être rejoints depuis n'importe quel autre bâtiment.
- Les durées de toutes les connexions sont comprises entre 1 et 15 minutes.
- Une même date et un même niveau produisent toujours le même campus.
- Deux dates différentes produisent des campus différents (vérifié sur un échantillon de dates).
- Le campus contient exactement (V − 1) + ⌈V / 2⌉ liaisons, chacune présente dans les deux sens, sans doublon ni boucle.
- Le joueur peut consulter et sélectionner les bâtiments dans une liste sans saisir leurs codes manuellement.
 
#### Limites connues
 
- Les bâtiments générés ne possèdent pas encore de position géographique réelle sur le campus.
- Il n'y a pas encore de représentation graphique ou de dessin du campus.
- Les durées des connexions sont fictives et générées aléatoirement.
- La génération repose sur la date et le niveau, et non sur un plan réel de campus.
 
### 2. Bilan
 
#### Tests
 
12 tests pour la feature, tous verts :
 
- 8 tests du générateur (`GenerateurCampusTest`) : tailles des trois niveaux, déterminisme, dates différentes, durées, nombre de liaisons, forte connexité vérifiée avec le Dijkstra de la v0.1.0 sur toutes les paires de bâtiments, et un test de propriétés sur 270 campus (90 dates × 3 niveaux).
- 4 tests d'intégration de l'API (`CampusDuJourApiIT`) : 200 avec le bon nombre de bâtiments et de connexions, 400 pour un niveau inconnu, 404 pour un bâtiment inconnu, trajet sur le même lieu toujours possible.
 
Cassage volontaire exécuté : des durées tirées jusqu'à 16 ne sont pas détectées par le test sur un seul campus (aucune durée à 16 ce jour-là), mais le sont par le test de propriétés (688 durées à 16 sur 270 campus).
 
#### Part IA / part humaine
 
| Compétence | Part IA | Plafond | Constat |
|---|---:|---:|---|
| Idéation | **60 %** | 30 % | **Dépassement assumé.** Besoin (variété, équité en compétition), tailles par niveau et connexité définis par l'auteur ; idée de départ de la feature (campus généré par Kruskal) proposée par l'IA dans une période de surcharge. |
| Conception | **35 %** | 30 % | **Dépassement assumé.** Tailles, durées, graine et noms tirés d'une liste choisis par l'auteur ; absence de stockage en base et contrat de l'API proposés par l'IA, puis validés. |
| Spécification | 25 % | 40 % | Conforme : fiche et critères d'acceptation rédigés par l'auteur ; retouches et rubriques Impact et Tests rédigées avec l'IA. |
| Algorithmique | 25 % | 30 % | Conforme : Union-Find et générateur écrits par l'auteur, qui a repéré seul le cas des paires non examinées ; choix de Kruskal et compression de chemin suggérés par l'IA. |
| Validation | **35 %** | 20 % | **Dépassement assumé.** Critères définis et cassage volontaire exécuté par l'auteur ; idée du test de propriétés et du cassage proposée par l'IA. |
| Code | 70 % | 70 % | Conforme : domaine de la génération, service et listes de l'écran écrits par l'auteur ; port, contrôleur, réponse JSON, configuration et logique Angular générés par l'IA, puis relus. |
| Tests | 35 % | 60 % | Conforme : 9 tests sur 12 écrits par l'auteur, dont le test de propriétés ; premier test de chaque fichier fourni par l'IA. |
| CI/CD | 0 % | 80 % | Conforme : chaîne existante utilisée sans modification. |
| Rédaction | 25 % | 70 % | Conforme : fiche rédigée par l'auteur ; bilan des tests et impact rédigés avec l'IA. |
| Débogage | 40 % | 70 % | Conforme : test mal placé dans src/main trouvé par l'auteur ; port occupé, service mal rangé et configuration oubliée signalés par l'IA. |
 
### Annexe : araignée « part IA / part humaine » de F3 (v0.2.0)
 
![Part IA par compétence : F3 Campus du jour](part-ia/f3-campus-du-jour.svg)
 
## F4 : Score comparé au meilleur score possible (v0.2.0)
 
Fiche : `doc/features/v0.2.0-F4-score-optimal.md`.
 
* **Responsable :** @neullaffroy (Nathan EULLAFFROY)
 
* **Version visée :** v0.2.0
 
* **Domaine :** `joueur` (`fr.miage.cluedo.joueur`)
 
* **Dépendance :** uniquement la feature `v0.1.0-F4` (`SolveurFiltrageBacktracking`, `EnqueteFiltrage`, tables `joueur_*` de `V5`)
 
### 1. Besoin et scénario d'usage
 
Dans le cadre de **« L'enquête du jour »**, le joueur cherche à résoudre l'affaire en activant le moins d'indices possible avant de soumettre son accusation finale (suspect, lieu, objet).
 
En tant que joueur ou joueuse, une fois que j'ai soumis mon accusation finale avec les indices que j'ai utilisés, l'application vérifie si mon hypothèse est exacte et calcule le **plus petit nombre d'indices qui suffisait** pour identifier de manière unique la solution, afin de comparer mon score au meilleur coup possible (ex. : *« Tu as résolu l'enquête en 5 indices ; le meilleur score possible était 3 »*) et d'enregistrer ma partie.
 
### 2. Modélisation mathématique et algorithme
 
#### 2.1. Définition formelle du problème
 
Soit une enquête $\mathit{E} = (\mathit{X}, \mathit{D}, \mathit{I})$ issue de `v0.1.0`, composée de :
 
* $n$ variables $\mathit{X} = (X_0, \dots, X_{n-1})$ de domaines finis non vides $D_0, \dots, D_{n-1}$ ;
 
* un ensemble ordonné de $m$ indices $\mathit{I} = \{I_0, I_1, \dots, I_{m-1}\}$, où chaque indice $I_j$ porte une clause logique $C_j$.
 
Pour tout sous-ensemble d'indices $S \subseteq \mathit{I}$, on note $N(S) \in \mathbb{N}$ le nombre de scénarios compatibles avec les clauses de $S$ et une hypothèse vide, calculé par l'oracle `SolveurFiltrageBacktracking` de `v0.1.0` :
 
$$
N(S) = \text{filtrer}(\mathit{E},\ \{C_j \mid I_j \in S\},\ \emptyset).\text{totalScenariosCompatibles}
$$
 
* **Critère d'identifiabilité unique :** un sous-ensemble $S \subseteq \mathit{I}$ suffit à résoudre logiquement l'enquête si et seulement si $N(S) = 1$.
 
* **Score optimal (meilleur score possible) :**
 
$$
k^* = \min \{ |S| \;|\; S \subseteq \mathit{I} \text{ et } N(S) = 1 \}
$$
 
Un sous-ensemble $S^* \subseteq \mathit{I}$ tel que $|S^*| = k^*$ et $N(S^*) = 1$ est une combinaison optimale d'indices.
 
#### 2.2. Algorithme choisi : Parcours en largeur (BFS) sur le treillis des sous-ensembles
 
L'espace des sous-ensembles $\mathit{P}(\mathit{I})$ forme un graphe orienté acyclique (le treillis booléen ordonné par inclusion), structuré en niveaux $k = 0, 1, \dots, m$ correspondant au cardinal $|S| = k$.
 
Pour explorer chaque sous-ensemble **au plus une fois** et garantir l'arrêt dès le premier sous-ensemble de cardinal minimal :
 
1. Chaque état de la file FIFO est un sous-ensemble $S$ représenté par un masque binaire sur $m$ bits (`int masque`, pour $m \le 12$) accompagné de l'indice maximum `dernierIndex` ajouté ($\max(S)$, ou $-1$ si $S = \emptyset$).
 
2. Lorsqu'on défile un état `(masque, dernierIndex)` :
 
   * On calcule $N(S)$ via `SolveurFiltrageBacktracking`.
 
   * Si $N(S) = 1$, on s'arrête immédiatement et on renvoie $S^* = S$ et $k^* = |S|$.
 
   * Sinon ($N(S) > 1$), on génère les successeurs en ajoutant uniquement les indices $j \in \{ \text{dernierIndex} + 1, \dots, m - 1 \}$ : `masque | (1 << j)`.
 
3. **Invariant de correction et d'optimalité :**
 
   * *Unicité de génération (absence de table `visites`) :* tout sous-ensemble $\{I_{j_1}, \dots, I_{j_k}\}$ avec $j_1 < \dots < j_k$ possède un unique chemin depuis $\emptyset$ (en ajoutant $I_{j_1}$, puis $I_{j_2}$, ..., puis $I_{j_k}$). Le graphe parcouru est un arbre : aucun état n'est jamais enfilé deux fois.
 
   * *Ordre BFS :* la file FIFO traite intégralement le niveau $k$ (les $\mathrm{C}(m, k)$ sous-ensembles de taille $k$) avant d'aborder le niveau $k+1$. Le premier état vérifiant $N(S) = 1$ a donc nécessairement le cardinal minimum $k^*$.
 
#### 2.3. Pseudocode
 
```
CONSTANTE MAX_INDICES_BFS = 12
 
ALGORITHME CalculerScoreOptimalBFS(enquete, solveur) :
  indices <- enquete.indices()
  m <- taille(indices)
  SI m > MAX_INDICES_BFS ALORS
    LEVER EnqueteInvalideException("Trop d'indices pour le calcul exact du score optimal (max=" + MAX_INDICES_BFS + ", reçu=" + m + ")")
 
  // Pré-contrôle : l'enquête complète doit admettre exactement une solution
  totalComplet <- solveur.filtrer(enquete, toutesLesClauses(indices), HypotheseJoueur.aucune()).totalScenariosCompatibles()
  SI totalComplet != 1 ALORS
    LEVER EnqueteInvalideException("L'enquête complète n'a pas une solution unique (total=" + totalComplet + ")")
 
  file <- nouvelle FileFIFO()
  enfiler(file, Etat(masque = 0, dernierIndex = -1, taille = 0))
  etatsExplores <- 0
 
  TANT QUE nonVide(file) FAIRE
    courant <- defiler(file)
    etatsExplores <- etatsExplores + 1
    clauses <- extraireClauses(indices, courant.masque)
    compatibles <- solveur.filtrer(enquete, clauses, HypotheseJoueur.aucune()).totalScenariosCompatibles()
 
    SI compatibles == 1 ALORS
      RETOURNER ResultatOptimal(
        meilleurScorePossible = courant.taille,
        indicesOptimauxIds = extraireIds(indices, courant.masque),
        etatsExploresBfs = etatsExplores
      )
 
    POUR j DE courant.dernierIndex + 1 À m - 1 FAIRE
      enfiler(file, Etat(
        masque = courant.masque | (1 << j),
        dernierIndex = j,
        taille = courant.taille + 1
      ))
 
  LEVER IllegalStateException("Inaccessible : totalComplet == 1 garantit une solution au niveau m")
```
 
#### 2.4. Exemple chiffré déroulé à la main
 
Soit l'enquête à $n = 2$ variables (`SUSPECT` $\in \{A, B\}$, `LIEU` $\in \{X, Y\}$, soit $2 \times 2 = 4$ scénarios) et $m = 3$ indices :
 
* $I_0$ (`id=1`) : $\text{SUSPECT} \ne A$
 
* $I_1$ (`id=2`) : $\text{LIEU} \ne X$
 
* $I_2$ (`id=3`) : $(\text{SUSPECT} \ne A) \lor (\text{LIEU} \ne X)$
 
Déroulement du BFS :
 
1. **Pré-contrôle :** $N(\{I_0, I_1, I_2\}) = 1$ (unique scénario $(B, Y)$).
 
2. **Niveau** $k = 0$ **:**
 
   * Défile $\emptyset$ (`masque = 000`) $\to N(\emptyset) = 4 \ne 1$. Enfile $\{I_0\}, \{I_1\}, \{I_2\}$.
 
3. **Niveau** $k = 1$ **:**
 
   * Défile $\{I_0\}$ (`masque = 001`) $\to$ scénarios $(B, X), (B, Y) \implies N = 2 \ne 1$. Enfile $\{I_0, I_1\}, \{I_0, I_2\}$.
 
   * Défile $\{I_1\}$ (`masque = 010`) $\to$ scénarios $(A, Y), (B, Y) \implies N = 2 \ne 1$. Enfile $\{I_1, I_2\}$.
 
   * Défile $\{I_2\}$ (`masque = 100`) $\to$ scénarios $(A, Y), (B, X), (B, Y) \implies N = 3 \ne 1$. Aucun indice $> 2$.
 
4. **Niveau** $k = 2$ **:**
 
   * Défile $\{I_0, I_1\}$ (`masque = 011`) $\to$ scénario $(B, Y) \implies \mathbf{N = 1}$ !
 
   * **Arrêt immédiat :** $k^* = 2$, $S^* = [1, 2]$, `etatsExploresBfs = 5` (sur $2^3 = 8$ sous-ensembles possibles ; $\{I_0, I_2\}$, $\{I_1, I_2\}$ et $\{I_0, I_1, I_2\}$ ne sont jamais évalués).
 
#### 2.5. Complexité et garde-fou
 
En notant :
 
* $m = |\mathit{I}|$ le nombre total d'indices de l'enquête,
 
* $k^*$ le cardinal minimal d'un sous-ensemble résolvant l'enquête,
 
* $n = |\mathit{X}|$ le nombre de variables,
 
* $d = \max_{0 \le i < n} |D_i|$ la taille maximale d'un domaine,
 
* $r = \max_{C \in \mathit{I}} |C|$ le nombre maximal de littéraux dans une clause (arité maximale d'une clause) :
 
* **Complexité en temps :** le BFS explore au plus $\sum_{j \le k^*} \mathrm{C}(m, j) \le 2^m$ états. Chaque état déclenche un appel au solveur CSP de coût $O(d^n \cdot (n + m \cdot r))$, soit un coût total au pire cas de :
 
$$
O(\min(2^m,\ \sum_{j \le k^*} \mathrm{C}(m, j)) \cdot d^n \cdot (n + m \cdot r))
$$
 
* **Complexité en espace :** la file FIFO contient au plus deux niveaux consécutifs du treillis, soit $O(\mathrm{C}(m, \lfloor m/2 \rfloor))$ états de taille constante (deux entiers `masque` et `dernierIndex`), sans structure `visites`.
 
* **Garde-fou (**$m \le 12$**) :** afin de borner strictement le temps de réponse synchrone de l'API HTTP, le nombre d'indices est plafonné à $m \le 12$ (soit au pire $2^{12} = 4\,096$ sous-ensembles, contre $2^{20} \approx 10^6$ qui dépasserait un délai acceptable). Toute enquête dépassant $12$ indices lève immédiatement une `EnqueteInvalideException` (HTTP `400`).
 
#### 2.6. Alternatives écartées
 
* **Approche gloutonne par gain d'information (entropie de Shannon) :** écartée pour deux raisons : (1) elle ne garantit pas de trouver le minimum global $k^*$ (un choix localement maximal en entropie peut nécessiter davantage d'indices au total), et (2) elle recouvre la feature d'un autre groupe.
 
* **Parcours en profondeur (DFS) sur les sous-ensembles :** oblige à parcourir l'intégralité des $2^m$ sous-ensembles pour garantir le minimum global, alors que le BFS s'arrête dès le premier niveau $k^*$ atteint.
 
#### 2.7. Limites connues (`v0.2.0`)
 
* **Résolution par chance (`coupDeChance`) :** le calcul de $k^*$ mesure l'identifiabilité logique sans hypothèse ($N(S) = 1$). Un joueur peut trouver la bonne solution par hasard alors que les indices $U$ qu'il a cochés laissent encore plusieurs scénarios compatibles ($N(U) > 1$), que $|U| < k^*$ ou même $|U| \ge k^*$ (si les indices cochés sont redondants). Le résultat indique explicitement `coupDeChance = true` dans ce cas et applique la pénalité définie à la section 3.
 
* **Indices optimaux visibles :** la réponse et l'historique exposent une combinaison optimale, même après une accusation fausse ; un joueur peut donc s'en servir à la partie suivante. À restreindre avec les comptes joueurs (`v1.0.0`).
 
* **Classement et Elo :** la cote Elo des joueurs et le classement général sont reportés en `v1.0.0`.
 
### 3. Règles métier et validation
 
* **Accusation finale complète :** `hypotheseFinale` doit fixer exactement une valeur valide pour **chacune** des $n$ variables de l'enquête (sinon `EnqueteInvalideException` $\to$ HTTP `400`).
 
* **Validation des indices utilisés :** tous les identifiants de `indicesUtilisesIds` doivent appartenir à l'enquête (sinon `EnqueteInvalideException` $\to$ HTTP `400`).
 
* **Enquête résoluble et bornée :** $m \le 12$ et $N(\mathit{I}) = 1$ (sinon `EnqueteInvalideException` $\to$ HTTP `400`).
 
* **Calcul du verdict, du coup de chance et du score :**
 
  * `resolu = true` si et seulement si l'accusation finale est compatible avec toutes les clauses de l'enquête ($N(\mathit{I} \cup \{\text{hypotheseFinale}\}) = 1$).
 
  * `coupDeChance = resolu && (N(indicesUtilises) > 1)` (vrai dès que le joueur trouve la solution alors que son sous-ensemble d'indices utilisés ne suffisait pas à éliminer toutes les ambiguïtés, quel que soit $|U|$).
 
  * **Décision de conception sur la pénalisation du coup de chance :** un pari aveugle ne doit pas rapporter autant qu'une déduction complète. Mais un joueur qui a éliminé la majorité des pistes a pris un risque calculé, et il mérite plus que les `0` point d'une accusation fausse. En cas de `coupDeChance = true`, le score est donc **plafonné à `50` points** (`scorePoints = 50`), tandis qu'une résolution logiquement déduite (`N(indicesUtilises) == 1`) rapporte jusqu'à `100` points.
 
  * Formule complète :
 
    * Si `resolu = false` : `scorePoints = 0`, `ecart = null`, `coupDeChance = false`, tout en retournant `meilleurScorePossible` ($k^*$).
 
    * Si `resolu = true` et `coupDeChance = true` : `ecart = nbIndicesUtilises - meilleurScorePossible` et `scorePoints = 50`.
 
    * Si `resolu = true` et `coupDeChance = false` (`N(indicesUtilises) == 1`) : `ecart = nbIndicesUtilises - meilleurScorePossible` et `scorePoints = max(0, min(100, 100 - 15 * max(0, ecart)))`.
 
### 4. Architecture hexagonale (module `joueur`)
 
* **`domain`** :
 
  * `CalculateurScoreOptimalBfs` : implémente le BFS sur les masques d'indices ($m \le 12$) en s'appuyant sur `SolveurFiltrageBacktracking`.
 
  * `ResultatOptimal` : `meilleurScorePossible`, `indicesOptimauxIds`, `etatsExploresBfs`.
 
  * `ScorePartie` : `id`, `enqueteId`, `pseudoJoueur`, `resolu`, `nbIndicesUtilises`, `meilleurScorePossible`, `ecart`, `scorePoints`, `coupDeChance`, `indicesOptimauxIds`, `etatsExploresBfs`.
 
* **`application`** :
 
  * Port d'entrée `EvaluerScoreEnqueteUseCase` : `ScorePartie evaluerEtEnregistrer(long enqueteId, String pseudoJoueur, Set<Long> indicesUtilisesIds, HypotheseJoueur hypotheseFinale)`.
 
  * Port d'entrée `ConsulterScoresUseCase` : historique paginé et consultation d'une partie (séparé de l'évaluation : interfaces petites et ciblées).
 
  * Port de sortie `ScorePartieRepositoryPort` : `enregistrer`, `listerParEnquete(enqueteId, page, taille)` et `trouver(enqueteId, scoreId)`.
 
  * Service `EvaluationScoreEnqueteService` : charge l'enquête via `EnqueteRepositoryPort`, valide l'accusation complète, exécute `CalculateurScoreOptimalBfs`, évalue `N(indicesUtilises)` et `resolu`, persiste et retourne le `ScorePartie`.
 
* **`adapter.in.web`** :
 
  * Extension de `JoueurController` avec `POST /api/v1/joueur/enquetes/{id}/scores` et `GET /api/v1/joueur/enquetes/{id}/scores`.
 
* **`adapter.out.persistence`** :
 
  * Entité `ScorePartieJpa`, dépôt `ScorePartieJpaRepository` et adaptateur `ScorePartiePersistenceAdapter`.
 
### 5. Impact sur les couches techniques
 
* **BD (`V9__score_optimal.sql`)** : création de la table `joueur_score_indice_optimal` (indices d'une combinaison optimale) et de la table `joueur_score_partie` (`id`, `enquete_id` FK vers `joueur_enquete` avec `ON DELETE CASCADE`, `pseudo_joueur`, `resolu`, `coup_de_chance`, `nb_indices_utilises`, `meilleur_score_possible`, `score_points`, `etats_explores_bfs`, `cree_le`). *(Numéro `V9` réservé à Nathan en `v0.2.0` selon la convention de l'équipe.)*
 
* **API REST** :
 
  * `POST /api/v1/joueur/enquetes/{id}/scores` : reçoit `{ "pseudoJoueur": "Nathan", "indicesUtilisesIds": [1, 2, 3, 4, 5], "hypotheseFinale": { "SUSPECT": "...", "LIEU": "...", "OBJET": "..." } }` et renvoie **`201 Created`** avec l'en-tête **`Location: /api/v1/joueur/enquetes/{id}/scores/{scoreId}`** et le corps JSON (`id`, `resolu`, `coupDeChance`, `nbIndicesUtilises`, `meilleurScorePossible`, `ecart`, `scorePoints`, `indicesOptimauxIds`, `etatsExploresBfs`).
 
  * `GET /api/v1/joueur/enquetes/{id}/scores` : retourne l'historique des tentatives enregistrées sur l'enquête (`200 OK`, `404 Not Found`), paginé (`page`, `taille` de 1 à 100).
 
  * `GET /api/v1/joueur/enquetes/{id}/scores/{scoreId}` : la ressource désignée par `Location` (`200 OK`, `404 Not Found`).
 
* **Front (Angular, `front/src/app/filtrage-enquete`)** :
 
  * Ajout d'un panneau **« Soumettre mon accusation finale »** sur l'écran `/enquetes/:id` (champ pseudo et bouton de soumission actif dès que toutes les variables sont renseignées), affichant le verdict (résolution confirmée ou échec, badge éventuel de coup de chance avec score plafonné à 50 pts, comparaison `nbIndicesUtilises` vs `meilleurScorePossible`, mise en évidence des indices optimaux et historique des scores de l'enquête).
 
### 6. Critères d'acceptation et tests prévus
 
1. **Cas de référence calculé à la main (**$m = 3$**,** $k^* = 2$**)** : sur l'enquête $2 \times 2$ de la section 2.4, le BFS renvoie `meilleurScorePossible = 2`, `indicesOptimauxIds = [1, 2]` et `etatsExploresBfs = 5` (< $2^3 = 8$).
 
2. **Indice unique suffisant (**$k^* = 1$**)** : si un seul indice suffit à fixer toutes les variables, le BFS s'arrête dès le niveau $1$ (`meilleurScorePossible = 1`).
 
3. **Tous les indices nécessaires (**$k^* = m$**)** : si aucun sous-ensemble strict ne suffit, le BFS atteint le niveau $m$ et renvoie `meilleurScorePossible = m`.
 
4. **Pré-contrôle d'unicité (**$N(\mathit{I}) > 1$**)** : une enquête dont les indices laissent plusieurs solutions ($I_0$ et $I_2$ seuls sur l'exemple 2.4, $N = 2$) lève immédiatement `EnqueteInvalideException` au pré-contrôle, avec `0` état BFS exploré et HTTP `400`.
 
5. **Oracle exhaustif sur instances aléatoires à graine fixe (**$n = 3, m \le 6$**)** : sur 30 instances aléatoires générées avec graine fixe (`new Random(graine)` pour `graine = 1..30`) et résolubles de manière unique, $k^*$ retourné par le BFS est strictement égal au minimum calculé sur les $2^m$ sous-ensembles.
 
6. **Garde-fou** $m > 12$ : une enquête contenant $13$ indices lève immédiatement `EnqueteInvalideException` (HTTP `400`).
 
7. **Comparaison joueur vs optimal, coup de chance et cas d'erreur** :
 
   * Accusation exacte avec $k_{\text{joueur}} = k^*$ et $N(U) = 1$ $\to$ `resolu = true`, `coupDeChance = false`, `ecart = 0`, `scorePoints = 100`.
 
   * Accusation exacte avec $k_{\text{joueur}} = k^* + 2$ et $N(U) = 1$ $\to$ `resolu = true`, `coupDeChance = false`, `ecart = 2`, `scorePoints = 70`.
 
   * **Coup de chance (`coupDeChance = true`)** : accusation exacte alors que les indices utilisés laissent encore plusieurs scénarios possibles ($N(U) > 1$), testé à la fois avec $|U| < k^*$ et avec $|U| \ge k^*$ (indices redondants) $\to$ `resolu = true`, `coupDeChance = true`, `scorePoints = 50`.
 
   * Accusation fausse $\to$ `resolu = false`, `coupDeChance = false`, `scorePoints = 0`, `meilleurScorePossible` renseigné.
 
   * Accusation incomplète (une variable manquante) ou indice inconnu $\to$ `EnqueteInvalideException` (`400`).
 
8. **Persistance et API (`ScorePartiePersistenceAdapterIT`, `ScoreApiIT`)** : migration `V9` appliquée sur H2, `POST .../scores` renvoyant `201 Created` avec l'en-tête `Location`, puis `GET .../scores` (`200 OK`) restituant l'historique.
 
### 7. Part IA / part humaine
 
* **Protocole équipe :** le plan des features `v0.2.0` / `v1.0.0` a été retravaillé avec l'équipe pour recentrer le projet sur *« L'enquête du jour »* et ne plus recouvrir le travail d'un autre groupe.
 
| Catégorie | Axe | Part IA | Plafond équipe | Constat |
|---|---|---:|---:|---|
| Haut niveau | Idéation | 25 % | 30 % | Conforme : la comparaison au meilleur score et la pénalité du coup de chance sont des choix de l'auteur. |
| Haut niveau | Conception | 35 % | 30 % | **Léger dépassement (+5 %)** : architecture hexagonale reprise de `v0.1.0` et règles métier définies par l'auteur ; ports secondaires (`ConsulterScoresUseCase`) et contrats REST affinés avec l'IA. |
| Haut niveau | Spécification | 45 % | 40 % | **Léger dépassement (+5 %)** : besoin, cas d'erreur HTTP et critères d'acceptation fixés par l'auteur ; pseudocode et mise en forme de la fiche assistés par l'IA. |
| Haut niveau | Algorithmique | 30 % | 30 % | Conforme : choix du BFS par cardinal croissant et preuve d'optimalité réalisés par l'auteur ; formalisation du masque binaire vérifiée avec l'IA. |
| Haut niveau | Validation | 25 % | 20 % | **Léger dépassement (+5 %)** : trace manuelle sur l'exemple à 3 indices et jeu d'instances aléatoires à graine fixe vérifiés par l'auteur ; scénarios bout en bout complétés avec l'IA. |
| Bas niveau | Code | 58 % | 70 % | Conforme : la boucle BFS (`CalculateurScoreOptimalBfs`) et le service métier (`EvaluationScoreEnqueteService`) sont écrits par l'auteur ; squelettes JPA, contrôleur et composant Angular assistés par l'IA. |
| Bas niveau | Tests | 62 % | 60 % | **Léger dépassement (+2 %)** : tests unitaires du BFS et oracle exhaustif écrits par l'auteur ; squelettes d'intégration MockMvc et Vitest générés avec l'IA. |
| Bas niveau | CI/CD | 72 % | 80 % | Conforme : pipeline GitHub Actions existant réutilisé ; `Dockerfile` et `compose.yaml` rédigés avec l'IA puis validés localement. |
| Bas niveau | Rédaction | 68 % | 70 % | Conforme : contenu technique produit par l'auteur ; reformulation de la fiche, de l'issue et de la PR assistée par l'IA. |
| Bas niveau | Débogage | 45 % | 70 % | Conforme : diagnostic d'environnement assisté par l'IA ; correction des tests et vérification de bout en bout réalisées par l'auteur. |
 
![Part IA par compétence : F4 Score optimal](part-ia/f4-score-optimal.svg)
 
# Architecture
 
PROCTOR a une architecture trois tiers :
un front-end, un back-end exposant une API REST et une
base de données relationnelle.
 
## Front-end : Angular
 
L'interface du jeu est développée avec Angular. Les joueurs
pourront y explorer des scénarios, consulter des indices et
formuler des hypothèses pour avancer dans leurs enquêtes.
 
## Back-end : Java avec Spring Boot
 
Le back-end contient les algorithmes : génération des enquêtes,
vérification de leur solution unique, résolution par déduction
logique et évaluation de la difficulté.
 
Il pourra aussi proposer des indices adaptés, expliquer les
raisonnements étape par étape et vérifier les enquêtes
personnalisées créées par les enseignants.
 
Il communique avec Angular par une API REST, en HTTP et JSON.
 
## Base de données : PostgreSQL
 
PostgreSQL stocke les enquêtes, les suspects, les lieux,
les indices, les solutions et les scores. La progression
des joueurs viendra s'y ajouter.
 
Java y accède avec Spring Data JPA.
 
## Organisation du développement
 
Nous développons d'abord le back-end Java, avec ses
algorithmes, puis l'API REST et le front-end Angular.
 
Cette séparation aide à travailler à plusieurs et à tester
les algorithmes à part.
 
## Schéma de l'architecture
 
| Couche | Choix | Remarques |
|------|--------------|--------------|
| Front | Angular | Interface d'enquête : scénarios, indices, hypothèses et progression |
| API REST | Spring Boot | Échanges HTTP/JSON entre Angular et Java |
| Back | Java / Spring Boot | Algorithmes de génération, déduction, vérification de solution unique et difficulté |
| BD | PostgreSQL | Stockage des enquêtes, suspects, indices, solutions et joueurs |
 
![Architecture de PROCTOR : front Angular, API REST, back hexagonal et base de données](img/architecture.svg)
 
## Conteneurisation
 
`docker compose --profile app up --build -d` démarre trois conteneurs : PostgreSQL 17, l'API (construite par le JDK 21 puis exécutée par un JRE, sans les droits root) et le front Angular servi par nginx. Sans le profil `app`, seule la base démarre, pour le développement. La CI construit et démarre les trois conteneurs, puis vérifie que l'API répond et que le front est servi.
 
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
 
Nous utilisons l'IA comme assistant : elle suggère des solutions, explique des notions et relit le code. L'équipe reste responsable de ses choix techniques et de l'ensemble du code intégré au projet. Chaque membre doit être capable d'expliquer le code qu'il soumet, notamment lors de la soutenance.
 
| Activité | Ce que fait l'IA | Ce que fait l'humain |
|----------|------------------|----------------------|
| Idéation et conception | Aide à approfondir les idées et à proposer des pistes d'amélioration. | Imagine les fonctionnalités, définit les besoins et choisit les solutions à développer. |
| Algorithme (cœur de la feature) | Suggère des algorithmes et explique leur fonctionnement. | Choisit l'algorithme adapté, vérifie sa logique et comprend son fonctionnement. |
| Code technique (API, front, configuration) | Génère des exemples de code et propose des implémentations. | Adapte le code à l'architecture du projet, le vérifie et l'intègre. |
| Tests | Propose des cas de test et peut aider à analyser des résultats. | Exécute les tests, analyse les résultats et vérifie que la fonctionnalité répond aux besoins. |
| Documentation | Aide à rédiger les commentaires, les descriptions et la documentation technique. | Vérifie l'exactitude des informations et valide la documentation finale. |
| Débogage | Analyse les erreurs et suggère des corrections possibles. | Identifie la cause du problème, teste les corrections et valide la solution retenue. |
 
## Règles et interdictions :
 
Personne n'intègre de code généré par l'IA sans l'avoir vérifié et compris. Il est interdit de tenir ses réponses pour toujours correctes ou de lui déléguer les décisions techniques finales. Les membres doivent aussi éviter de lui transmettre des secrets, des mots de passe ou des informations confidentielles.
 
## Traçabilité :
 
Chaque pull request comporte une section « Usage de l'IA » précisant les tâches réalisées avec son aide et les vérifications effectuées par le développeur. Pour chaque livrable, une représentation en araignée de la répartition entre les contributions humaines et celles de l'IA est produite à partir des estimations de l'équipe.
 
## Utilisation pour le présent dossier :
 
Pour la rédaction de cette section, l'IA a été utilisée comme aide à la formulation et à la structuration des idées. Le contenu final est relu et validé par le membre responsable.
 
# Annexe : part IA et part humaine
 
## Dossier de lancement
 
![Part IA par compétence](part-ia/dossier-lancement.png)
 
## Version v0.1.0
 
![Part IA par compétence de l'équipe, v0.1.0](part-ia.svg)
 
Chiffres obtenus en faisant la moyenne des estimations des quatre features (F1 à F4), déclarées dans leurs fiches.
 
Le seul dépassement concerne le Code (73 % pour un plafond de 70 %). Il s'explique par le code technique (persistance JPA, API REST, écrans Angular), généré avec l'IA puis relu, pour livrer les quatre features de bout en bout dans le délai ; le détail par feature figure dans chaque fiche. Le haut niveau reste sous ses plafonds, avec 27 % en moyenne pour 30 % autorisés : l'idéation, la conception et l'algorithmique sont restées principalement humaines.
 
## Version v0.2.0
 
![Part IA par compétence de l'équipe, v0.2.0](part-ia/equipe-v0.2.0.svg)
 
Chiffres obtenus en faisant la moyenne des estimations des quatre features (F1 à F4), déclarées dans leurs fiches.
 
La part de l'IA dans le code passe de 73 % en v0.1.0 à 66 % en v0.2.0, et tous les axes du bas niveau restent sous leurs plafonds. En revanche, quatre axes du haut niveau dépassent leur plafond : l'idéation (35 % pour 30 %), la conception (37 % pour 30 %), l'algorithmique (32 % pour 30 %) et la validation (23 % pour 20 %). Ils s'expliquent par le changement de direction demandé en cours de projet : l'équipe a dû repenser vite ses fonctionnalités et s'est davantage appuyée sur l'IA pour chercher des idées. Le détail par feature figure dans chaque fiche. Pour la v1.0.0, l'équipe vise à ramener ces axes sous leurs plafonds.
 