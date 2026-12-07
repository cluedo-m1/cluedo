package fr.miage.cluedo.solveur.domain.model;

package fr.miage.cluedo.solveur.domain.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class EvaluationDifficulteTest {

    @Test
    void devraitAccepterUneEvaluationValide() {
        // TODO : new EvaluationDifficulte(2, NiveauDifficulte.FACILE, false, List.of())
        //        puis vérifier profondeur(), niveau(), hypothesesNecessaires() et etapes() vide
    }

    @Test
    void devraitRefuserUneProfondeurNegative() {
        // TODO : profondeur -1 -> IllegalArgumentException
    }

    @Test
    void devraitRefuserUnNiveauNull() {
        // TODO : niveau null -> NullPointerException
    }

    @Test
    void devraitCopierEtRendreImmuableLaListeDesEtapes() {
        // TODO : créer une ArrayList avec une EtapePreuve de niveau 1, construire l'évaluation,
        //        vider la liste d'origine, vérifier que etapes() contient toujours l'étape,
        //        et que etapes().add(...) lève UnsupportedOperationException
    }
}