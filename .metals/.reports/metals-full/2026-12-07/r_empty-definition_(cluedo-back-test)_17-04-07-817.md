error id: file://<WORKSPACE>/src/test/java/fr/miage/cluedo/solveur/application/service/EvaluerDifficulteServiceTest.java:fr/miage/cluedo/solveur/application/service/EvaluerDifficulteServiceTest#assertThat#
file://<WORKSPACE>/src/test/java/fr/miage/cluedo/solveur/application/service/EvaluerDifficulteServiceTest.java
empty definition using pc, found symbol in pc: fr/miage/cluedo/solveur/application/service/EvaluerDifficulteServiceTest#assertThat#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 989
uri: file://<WORKSPACE>/src/test/java/fr/miage/cluedo/solveur/application/service/EvaluerDifficulteServiceTest.java
text:
```scala
package fr.miage.cluedo.solveur.application.service;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.Test;

import fr.miage.cluedo.solveur.domain.model.EvaluationDifficulte;
class EvaluerDifficulteServiceTest {

    private final EvaluerDifficulteService service = new EvaluerDifficulteService();

    // test 1
    @Test
    void devraitEvaluerLEnqueteDeReference() {
        Map<String, Set<String>> domaines = domainesDeReference();
        List<Indice> indices = List.of(
            new Exlusion("Lieu","salle"),
            new Implication("Coupable","Alice","Lieu",Set.of("salle")),
            new Implication("Coupable","Chloé","Lieu",Set.of("salle")),
            new Implication("Coupable","Bob","Lieu",Set.of("imprimante"))
        );
        service.evaluer(domaines,indices);
        EvaluationDifficulte resultats = service.evaluer(domaines, indices);
        @@assertThat(resultats.profondeur()).isEqualTo(3);
        asserThat(resul)

        //   - domaines = domainesDeReference()
        //   - indices : Exclusion("Lieu", "salle")
        //               Implication("Coupable", "Alice", "Lieu", Set.of("salle"))
        //               Implication("Coupable", "Chloé", "Lieu", Set.of("salle"))
        //               Implication("Coupable", "Bob", "Lieu", Set.of("imprimante"))
        // TODO : agir -> service.evaluer(domaines, indices)
        // TODO : vérifier
        //   - profondeur == 3
        //   - niveau == NiveauDifficulte.MOYENNE
        //   - hypothesesNecessaires est false
        //   - etapes() a 4 éléments (preuve que l'exclusion a bien été transmise à l'évaluateur)
    }

    // test 2
    @Test
    void devraitRefuserUneExclusionSurUneVariableInconnue() {
        // TODO : domaines = domainesDeReference() ;
        //        indices = List.of(new Exclusion("Arme", "x")) ("Arme" n'existe pas)
        // TODO : assertThatThrownBy(() -> service.evaluer(domaines, indices))
        //            .isInstanceOf(EnqueteInvalideException.class);
    }

    // test 3
    @Test
    void devraitRefuserUneImplicationSurUneVariableInconnue() {
        // TODO : une Implication dont variableX existe ("Coupable") mais dont variableY n'existe pas.
        // TODO : attendre EnqueteInvalideException.
        // BONUS : un deuxième cas où c'est variableX qui est inconnue.
    }

    // test 4
    @Test
    void devraitRefuserUneEnqueteAvecPlusieursSolutions() {
        // TODO : le cas de référence SANS l'implication de Bob.
        // TODO : attendre EnqueteIncoherenteException.
    }

    // --- aides ---

    private static Map<String, Set<String>> domainesDeReference() {
        Map<String, Set<String>> domaines = new LinkedHashMap<>();
        domaines.put("Coupable", new LinkedHashSet<>(List.of("Alice", "Bob", "Chloé")));
        domaines.put("Lieu", new LinkedHashSet<>(List.of("salle", "imprimante", "serveur")));
        return domaines;
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: fr/miage/cluedo/solveur/application/service/EvaluerDifficulteServiceTest#assertThat#