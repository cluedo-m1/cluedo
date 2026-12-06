error id: file://<WORKSPACE>/src/test/java/fr/miage/cluedo/solveur/domain/algo/EvaluateurProfondeurTest.java:_empty_/EvaluationDifficulte#etapes#stream#filter#map#toList#
file://<WORKSPACE>/src/test/java/fr/miage/cluedo/solveur/domain/algo/EvaluateurProfondeurTest.java
empty definition using pc, found symbol in pc: _empty_/EvaluationDifficulte#etapes#stream#filter#map#toList#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 2596
uri: file://<WORKSPACE>/src/test/java/fr/miage/cluedo/solveur/domain/algo/EvaluateurProfondeurTest.java
text:
```scala
package fr.miage.cluedo.solveur.domain.algo;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import fr.miage.cluedo.solveur.domain.model.Exclusion;
import fr.miage.cluedo.solveur.domain.model.Variable;

class EvaluateurProfondeurTest {

    // test 1
    @Test
    void devraitCalculerUneProfondeurDeDeuxPourLeCasDeReference() {
        Variable coupable = new Variable("Coupable", Set.of("Alice", "Bob", "Chloé"));
        Variable lieu = new Variable("Lieu", Set.of("salle", "imprimante", "serveur"));
        List<Variable> variables = List.of(coupable, lieu);

        Exclusion pasLaSalle = new Exclusion("Lieu", "salle");

        Contrainte alice = new Contrainte(coupable, lieu,
                (c, l) -> !c.equals("Alice") || l.equals("salle"),
                "Alice n'a accès qu'à la salle");
        Contrainte chloe = new Contrainte(coupable, lieu,
                (c, l) -> !c.equals("Chloé") || l.equals("salle"),
                "Chloé n'a accès qu'à la salle");
        Contrainte bob = new Contrainte(coupable, lieu,
                (c, l) -> !c.equals("Bob") || l.equals("imprimante"),
                "Bob n'a accès qu'à l'imprimante");

        // Agir
        EvaluationDifficulte resultat = EvaluateurProfondeur.evaluer(
                variables, List.of(pasLaSalle), List.of(alice, chloe, bob));

        // Vérifier
        assertThat(resultat.profondeur()).isEqualTo(2);
        assertThat(resultat.niveau()).isEqualTo(NiveauDifficulte.FACILE);
        assertThat(resultat.hypothesesNecessaires()).isFalse();

        assertThat(etapesDeNiveau(resultat, 1))
                .containsExactlyInAnyOrder("Lieu=salle", "Lieu=serveur");
        assertThat(etapesDeNiveau(resultat, 2))
                .containsExactlyInAnyOrder("Coupable=Alice", "Coupable=Chloé");

        // l'étape d'Alice dépend de l'étape « salle »
        EtapePreuve etapeAlice = resultat.etapes().stream()
                .filter(e -> e.variable().equals("Coupable") && e.valeur().equals("Alice"))
                .findFirst()
                .orElseThrow();
        assertThat(etapeAlice.dependances())
                .extracting(d -> d.variable() + "=" + d.valeur())
                .containsExactly("Lieu=salle");
    }

    /** Les étapes d'un niveau donné, sous la forme "Variable=valeur". */
    private static List<String> etapesDeNiveau(EvaluationDifficulte resultat, int niveau) {
        return resultat.etapes().stream()
                .filter(e -> e.niveau() == niveau)
                .map(e -> e.variable() + "=" + e.valeur())
                .toLi@@st();
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/EvaluationDifficulte#etapes#stream#filter#map#toList#