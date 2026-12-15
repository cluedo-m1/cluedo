package fr.miage.cluedo.solveur.domain.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;


class EvaluationDifficulteTest {

    @Test
    void devraitAccepterUneEvaluationValide() {
        EvaluationDifficulte evaluation = new EvaluationDifficulte(
                2,
                NiveauDifficulte.FACILE,
                false,
                List.of()
        );

        assertThat(evaluation.profondeur()).isEqualTo(2);
        assertThat(evaluation.niveau()).isEqualTo(NiveauDifficulte.FACILE);
        assertThat(evaluation.hypothesesNecessaires()).isFalse();
        assertThat(evaluation.etapes()).isEmpty();
    }
    @Test
    void devraitRefuserUneProfondeurNegative() {
        assertThatThrownBy(() -> new EvaluationDifficulte(
                -1,
                NiveauDifficulte.FACILE,
                false,
                List.of()
        )).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void devraitRefuserUnNiveauNull() {
        assertThatThrownBy(() -> new EvaluationDifficulte(
                2,
                null,
                false,
                List.of()
        )).isInstanceOf(NullPointerException.class);
    }

    @Test
    void devraitCopierEtRendreImmuableLaListeDesEtapes() {
        EtapePreuve etape = new EtapePreuve(
                "Coupable",
                "Alice",
                1,
                "Exclusion directe",
                List.of()
        );

        List<EtapePreuve> etapes = new ArrayList<>();
        etapes.add(etape);

        EvaluationDifficulte evaluation = new EvaluationDifficulte(
                1,
                NiveauDifficulte.FACILE,
                false,
                etapes
        );

        // La modification de la liste d'origine ne doit pas affecter l'évaluation.
        etapes.clear();

        assertThat(evaluation.etapes())
                .hasSize(1)
                .containsExactly(etape);

        // La liste retournée doit être immuable.
        assertThatThrownBy(() -> evaluation.etapes().add(
                new EtapePreuve(
                        "Lieu",
                        "Salle",
                        1,
                        "Exclusion directe",
                        List.of()
                )
        )).isInstanceOf(UnsupportedOperationException.class);
    }
}