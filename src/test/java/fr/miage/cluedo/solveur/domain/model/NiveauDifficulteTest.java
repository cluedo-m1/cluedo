package fr.miage.cluedo.solveur.domain.model;

import org.junit.jupiter.api.Test;
import fr.miage.cluedo.solveur.domain.model.NiveauDifficulte;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NiveauDifficulteTest {

    @Test
    void devraitRenvoyerFacilePourLesProfondeursZeroAUnEtDeux() {
        assertThat(NiveauDifficulte.depuisProfondeur(0)).isEqualTo(NiveauDifficulte.FACILE);
        assertThat(NiveauDifficulte.depuisProfondeur(1)).isEqualTo(NiveauDifficulte.FACILE);
        assertThat(NiveauDifficulte.depuisProfondeur(2)).isEqualTo(NiveauDifficulte.FACILE);
    }

    @Test
    void devraitRenvoyerMoyennePourLesProfondeursTroisEtQuatre() {
        assertThat(NiveauDifficulte.depuisProfondeur(3)).isEqualTo(NiveauDifficulte.MOYENNE);
        assertThat(NiveauDifficulte.depuisProfondeur(4)).isEqualTo(NiveauDifficulte.MOYENNE);
    }

    @Test
    void devraitRenvoyerDifficilePourCinqEtPlus() {
        assertThat(NiveauDifficulte.depuisProfondeur(5)).isEqualTo(NiveauDifficulte.DIFFICILE);
        assertThat(NiveauDifficulte.depuisProfondeur(6)).isEqualTo(NiveauDifficulte.DIFFICILE);
        assertThat(NiveauDifficulte.depuisProfondeur(20)).isEqualTo(NiveauDifficulte.DIFFICILE);
    }

    @Test
    void devraitRefuserUneProfondeurNegative() {
        assertThatThrownBy(() -> NiveauDifficulte.depuisProfondeur(-1)).isInstanceOf(IllegalArgumentException.class);
    }
}