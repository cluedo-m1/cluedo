error id: file://<WORKSPACE>/src/main/java/fr/miage/cluedo/solveur/application/service/EvaluerDifficulteService.java:_empty_/Map#
file://<WORKSPACE>/src/main/java/fr/miage/cluedo/solveur/application/service/EvaluerDifficulteService.java
empty definition using pc, found symbol in pc: _empty_/Map#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 577
uri: file://<WORKSPACE>/src/main/java/fr/miage/cluedo/solveur/application/service/EvaluerDifficulteService.java
text:
```scala
package fr.miage.cluedo.solveur.application.service;

public package fr.miage.cluedo.solveur.application.service;

import java.util.List;
import java.util.Map;
import java.util.Set;

import fr.miage.cluedo.solveur.application.port.in.EvaluerDifficulteUseCase;
import fr.miage.cluedo.solveur.domain.model.EvaluationDifficulte;
import fr.miage.cluedo.solveur.domain.model.Indice;

public class EvaluerDifficulteService implements EvaluerDifficulteUseCase {

    @Override
    public EvaluationDifficulte evaluer(Map<String, Set<String>> domaines, List<Indice> indices) {
        @@Map<String, 
        // TODO 1 : construire les Variable (comme dans ResoudreEnqueteService.resoudre).
        // TODO 2 : parcourir les indices :
        //          - Exclusion : NE PAS retirer la valeur ici ! La mettre dans une liste d'exclusions
        //            (c'est l'évaluateur qui la retire, au niveau 1) ; mais vérifier que la variable
        //            existe (sinon EnqueteInvalideException -> 400) ;
        //          - Implication : créer la Contrainte, exactement comme dans resoudre.
        // TODO 3 : return EvaluateurProfondeur.evaluer(variables, exclusions, contraintes);
        throw new UnsupportedOperationException("TODO");
    }
} {
    
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/Map#