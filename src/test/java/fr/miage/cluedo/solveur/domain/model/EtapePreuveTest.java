
package fr.miage.cluedo.solveur.domain.model;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

class EtapePreuveTest {

    @Test
    void devraitAccepterUneEtapeDeNiveau1SansDependance() {
        EtapePreuve etape = new EtapePreuve(
                "Coupable",
                "Alice",
                1,
                "Indice initial",
                List.of()
        );

        assertThat(etape.variable()).isEqualTo("Coupable");
        assertThat(etape.valeur()).isEqualTo("Alice");
        assertThat(etape.niveau()).isEqualTo(1);
        assertThat(etape.cause()).isEqualTo("Indice initial");
        assertThat(etape.dependances()).isEmpty();
    }

    @Test
    void devraitAccepterUneDependanceDeNiveauInferieur() {
        EtapePreuve dependance = new EtapePreuve(
                "Lieu",
                "Salle",
                1,
                "Indice initial",
                List.of()
        );

        EtapePreuve etape = new EtapePreuve(
                "Coupable",
                "Alice",
                2,
                "Déduction",
                List.of(dependance)
        );

        assertThat(etape.dependances())
                .containsExactly(dependance);
    }

    @Test
    void devraitRefuserUnNiveauZero() {
        assertThatThrownBy(() -> new EtapePreuve(
                "Coupable",
                "Alice",
                0,
                "Indice initial",
                List.of()
        )).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void devraitRefuserUneDependanceDeNiveauEgalOuSuperieur() {
        EtapePreuve dependanceNiveauDeux = new EtapePreuve(
                "Lieu",
                "Salle",
                2,
                "Déduction précédente",
                List.of()
        );

        assertThatThrownBy(() -> new EtapePreuve(
                "Coupable",
                "Alice",
                2,
                "Déduction",
                List.of(dependanceNiveauDeux)
        )).isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new EtapePreuve(
                "Coupable",
                "Alice",
                1,
                "Déduction",
                List.of(dependanceNiveauDeux)
        )).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void devraitCopierEtRendreImmuableLaListeDesDependances() {
        EtapePreuve dependance = new EtapePreuve(
                "Lieu",
                "Salle",
                1,
                "Indice initial",
                List.of()
        );

        List<EtapePreuve> dependances = new ArrayList<>();
        dependances.add(dependance);

        EtapePreuve etape = new EtapePreuve(
                "Coupable",
                "Alice",
                2,
                "Déduction",
                dependances
        );

        dependances.clear();

        assertThat(etape.dependances())
                .containsExactly(dependance);

        assertThatThrownBy(() -> etape.dependances().add(dependance))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void devraitRefuserUneVariableNull() {
        assertThatThrownBy(() -> new EtapePreuve(
                null,
                "Alice",
                1,
                "Indice initial",
                List.of()
        )).isInstanceOf(NullPointerException.class);
    }

    @Test
    void devraitRefuserUneValeurNull() {
        assertThatThrownBy(() -> new EtapePreuve(
                "Coupable",
                null,
                1,
                "Indice initial",
                List.of()
        )).isInstanceOf(NullPointerException.class);
    }

    @Test
    void devraitRefuserUneCauseNull() {
        assertThatThrownBy(() -> new EtapePreuve(
                "Coupable",
                "Alice",
                1,
                null,
                List.of()
        )).isInstanceOf(NullPointerException.class);
    }

    @Test
    void devraitRefuserUneListeDeDependancesNull() {
        assertThatThrownBy(() -> new EtapePreuve(
                "Coupable",
                "Alice",
                1,
                "Indice initial",
                null
        )).isInstanceOf(NullPointerException.class);
    }
}
