
package fr.miage.cluedo.generation.domain;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class SignatureEnqueteTest {

    private static final double EPSILON = 0.000001;

    private final Suspect thomas = new Suspect(
            "Thomas",
            Set.of(MoyenAcces.BADGE),
            Set.of(Horaire.DIX_HEURES, Horaire.ONZE_HEURES)
    );

    private final Suspect sarah = new Suspect(
            "Sarah",
            Set.of(MoyenAcces.BADGE),
            Set.of(Horaire.DIX_HEURES)
    );

    private final Lieu salleInformatique = new Lieu(
            "Salle informatique",
            MoyenAcces.BADGE
    );

    private Solution solution(
            Suspect suspect,
            Horaire horaire
    ) {
        return new Solution(
                suspect,
                salleInformatique,
                horaire,
                MoyenAcces.BADGE
        );
    }

    private Enquete enquete(Solution solution, long seed) {
        return new Enquete(
                UUID.randomUUID(),
                List.of(thomas, sarah),
                List.of(salleInformatique),
                List.of(Horaire.DIX_HEURES, Horaire.ONZE_HEURES),
                List.of(MoyenAcces.BADGE),
                List.of(),
                solution,
                seed
        );
    }

    @Test
    void extraitLesQuatreCaracteristiques() {
        Solution solution = solution(
                thomas, Horaire.DIX_HEURES
        );

        assertEquals(
                Set.of(
                        "COUPABLE:Thomas",
                        "LIEU:Salle informatique",
                        "HORAIRE:DIX_HEURES",
                        "ACCES:BADGE"
                ),
                SignatureEnquete.extraire(solution)
        );
    }

    @Test
    void ignoreIdentifiantEtGraine() {
        Solution solution = solution(
                thomas, Horaire.DIX_HEURES
        );

        Enquete a = enquete(solution, 100L);
        Enquete b = enquete(solution, 200L);

        assertEquals(
                0.0,
                SignatureEnquete.distance(a, b),
                EPSILON
        );
    }

    @Test
    void detecteUnChangementHoraire() {
        Enquete a = enquete(
                solution(thomas, Horaire.DIX_HEURES), 1L
        );

        Enquete b = enquete(
                solution(thomas, Horaire.ONZE_HEURES), 2L
        );

        assertEquals(
                0.4,
                SignatureEnquete.distance(a, b),
                EPSILON
        );
    }

    @Test
    void detecteDeuxCaracteristiquesDifferentes() {
        Enquete a = enquete(
                solution(thomas, Horaire.ONZE_HEURES), 1L
        );

        Enquete b = enquete(
                solution(sarah, Horaire.DIX_HEURES), 2L
        );

        assertEquals(
                2.0 / 3.0,
                SignatureEnquete.distance(a, b),
                EPSILON
        );
    }

    @Test
    void refuseUneSolutionNulle() {
        assertThrows(
                NullPointerException.class,
                () -> SignatureEnquete.extraire((Solution) null)
        );
    }

    @Test
    void refuseUneEnqueteNulle() {
        assertThrows(
                NullPointerException.class,
                () -> SignatureEnquete.extraire((Enquete) null)
        );
    }
}
