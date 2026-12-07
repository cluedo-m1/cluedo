error id: file://<WORKSPACE>/src/test/java/fr/miage/cluedo/solveur/domain/model/NiveauDifficulteTest.java:fr/miage/cluedo/solveur/domain/model/NiveauDifficulteTest#assertThat#
file://<WORKSPACE>/src/test/java/fr/miage/cluedo/solveur/domain/model/NiveauDifficulteTest.java
empty definition using pc, found symbol in pc: fr/miage/cluedo/solveur/domain/model/NiveauDifficulteTest#assertThat#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 258
uri: file://<WORKSPACE>/src/test/java/fr/miage/cluedo/solveur/domain/model/NiveauDifficulteTest.java
text:
```scala
package fr.miage.cluedo.solveur.domain.model;

import org.junit.jupiter.api.Test;
import fr.miage.cluedo.solveur.domain.model.NiveauDifficulte;
class NiveauDifficulteTest {

    @Test
    void devraitRenvoyerFacilePourLesProfondeursZeroAUnEtDeux() {
        @@assertThat(NiveauDifficulte.depuisProfondeur(0)).isEqualTo(NiveauDifficulte.FACILE);
        assertThat(NiveauDifficulte.depuisProfondeur(1)).isEqualTo(NiveauDifficulte.FACILE);
        assertThat(NiveauDifficulte.depuisProfondeur(2)).isEqualTo(NiveauDifficulte.FACILE);
    }

    @Test
    void devraitRenvoyerMoyennePourLesProfondeursTroisEtQuatre() {
        // TODO : depuisProfondeur(3), (4) -> MOYENNE
    }

    @Test
    void devraitRenvoyerDifficilePourCinqEtPlus() {
        // TODO : depuisProfondeur(5), (6), (20) -> DIFFICILE
    }

    @Test
    void devraitRefuserUneProfondeurNegative() {
        // TODO : depuisProfondeur(-1) lève IllegalArgumentException
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: fr/miage/cluedo/solveur/domain/model/NiveauDifficulteTest#assertThat#