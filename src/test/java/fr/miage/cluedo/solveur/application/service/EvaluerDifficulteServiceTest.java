package fr.miage.cluedo.solveur.application.service;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.Test;

import fr.miage.cluedo.solveur.domain.exception.EnqueteIncoherenteException;
import fr.miage.cluedo.solveur.domain.exception.EnqueteInvalideException;
import fr.miage.cluedo.solveur.domain.model.EvaluationDifficulte;
import fr.miage.cluedo.solveur.domain.model.Exclusion;
import fr.miage.cluedo.solveur.domain.model.Implication;
import fr.miage.cluedo.solveur.domain.model.Indice;
import fr.miage.cluedo.solveur.domain.model.NiveauDifficulte;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
class EvaluerDifficulteServiceTest {

    private final EvaluerDifficulteService service = new EvaluerDifficulteService();

    // test 1
    @Test
    void devraitEvaluerLEnqueteDeReference() {
        Map<String, Set<String>> domaines = domainesDeReference();
        List<Indice> indices = List.of(
            new Exclusion("Lieu","salle"),
            new Implication("Coupable","Alice","Lieu",Set.of("salle")),
            new Implication("Coupable","Chloé","Lieu",Set.of("salle")),
            new Implication("Coupable","Bob","Lieu",Set.of("imprimante"))
        );
        EvaluationDifficulte resultat = service.evaluer(domaines, indices);
        assertThat(resultat.profondeur()).isEqualTo(3);
        assertThat(resultat.niveau()).isEqualTo(NiveauDifficulte.MOYENNE);
        assertThat(resultat.hypothesesNecessaires()).isFalse();
        assertThat(resultat.etapes()).hasSize(4);
    }

    // test 2
    @Test
    void devraitRefuserUneExclusionSurUneVariableInconnue() {
        Map<String,Set<String>> domaines = domainesDeReference();
        List<Indice> indices = List.of(
            new Exclusion("Arme","pistolet")
        );
        assertThatThrownBy(() -> service.evaluer(domaines, indices)).isInstanceOf(EnqueteInvalideException.class);
    }

    // test 3
    @Test
    void devraitRefuserUneImplicationSurUneVariableInconnue() {
        Map<String, Set<String>> domaines = domainesDeReference();

        List<Indice> indicesVariableY = List.of(new Implication("Coupable", "Alice","Arme", Set.of("x")));

        List<Indice> indicesVariableX = List.of(new Implication("Arme", "pistolet","Lieu", Set.of("salle")));

        assertThatThrownBy(() ->
                service.evaluer(domaines, indicesVariableY)
        ).isInstanceOf(EnqueteInvalideException.class);

        assertThatThrownBy(() ->
                service.evaluer(domaines, indicesVariableX)
        ).isInstanceOf(EnqueteInvalideException.class);
        
    }

    // test 4
    @Test
    void devraitRefuserUneEnqueteAvecPlusieursSolutions() {
        Map<String, Set<String>> domaines = domainesDeReference();

        List<Indice> indices = List.of(
            new Exclusion("Lieu", "salle"),
            new Implication("Coupable", "Alice","Lieu", Set.of("salle")),
            new Implication("Coupable", "Chloé","Lieu", Set.of("salle"))
        );

        assertThatThrownBy(() -> service.evaluer(domaines, indices)).isInstanceOf(EnqueteIncoherenteException.class);
    }


    private static Map<String, Set<String>> domainesDeReference() {
        Map<String, Set<String>> domaines = new LinkedHashMap<>();
        domaines.put("Coupable", new LinkedHashSet<>(List.of("Alice", "Bob", "Chloé")));
        domaines.put("Lieu", new LinkedHashSet<>(List.of("salle", "imprimante", "serveur")));
        return domaines;
    }
}