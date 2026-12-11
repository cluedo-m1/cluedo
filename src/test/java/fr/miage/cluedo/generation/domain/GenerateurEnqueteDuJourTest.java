
package fr.miage.cluedo.generation.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GenerateurEnqueteDuJourTest {

    private static final String SECRET =
            "secret-de-test-proctor-1234567890123456";

    private static final double SEUIL =
            GenerateurEnqueteDuJour.SEUIL_PAR_DEFAUT;

    private final LocalDate date =
            LocalDate.of(2026, 12, 8);

    private final List<Horaire> horaires =
            List.of(Horaire.values());

    private final List<MoyenAcces> moyensAcces =
            List.of(MoyenAcces.values());

    private final List<Suspect> suspects = List.of(
            new Suspect("Thomas",
                    Set.copyOf(moyensAcces),
                    Set.copyOf(horaires)),
            new Suspect("Sarah",
                    Set.copyOf(moyensAcces),
                    Set.copyOf(horaires)),
            new Suspect("Lucas",
                    Set.copyOf(moyensAcces),
                    Set.copyOf(horaires)),
            new Suspect("Emma",
                    Set.copyOf(moyensAcces),
                    Set.copyOf(horaires))
    );

    private final List<Lieu> lieux = List.of(
            new Lieu("Salle informatique", MoyenAcces.BADGE),
            new Lieu("Salle des enseignants", MoyenAcces.CLE),
            new Lieu("Bibliothèque", MoyenAcces.ACCES_LIBRE)
    );

    private final GenerateurEnqueteDuJour generateur =
            new GenerateurEnqueteDuJour(
                    SEUIL,
                    GenerateurEnqueteDuJour.MAX_TENTATIVES_PAR_DEFAUT,
                    SECRET);

    private Enquete generer(
            LocalDate date,
            List<Enquete> historique
    ) {
        return generateur.generer(
                date, suspects, lieux,
                horaires, moyensAcces, historique
        ).orElseThrow();
    }

    @Test
    void genereUneEnqueteSansHistorique() {
        Enquete enquete = generer(date, List.of());

        assertNotNull(enquete.solution());
        assertFalse(enquete.indices().isEmpty());
    }

    @Test
    void memeDateMemeSolution() {
        Enquete a = generer(date, List.of());
        Enquete b = generer(date, List.of());

        assertEquals(a.solution(), b.solution());
        assertEquals(a.seed(), b.seed());
    }

    @Test
    void rejetteUneEnqueteIdentique() {
        Enquete enquete = generer(date, List.of());

        assertFalse(
                generateur.estSuffisammentDifferent(
                        enquete, List.of(enquete))
        );
    }

    @Test
    void accepteUnHistoriqueVide() {
        Enquete enquete = generer(date, List.of());

        assertTrue(
                generateur.estSuffisammentDifferent(
                        enquete, List.of())
        );
    }

    @Test
    void genereUneEnqueteDifferenteDeLaPrecedente() {
        Enquete precedente = generer(
                date.minusDays(1), List.of());

        Enquete nouvelle = generer(
                date, List.of(precedente));

        assertTrue(
                SignatureEnquete.distance(
                        precedente, nouvelle) >= SEUIL
        );

        assertNotEquals(
                precedente.solution(),
                nouvelle.solution());
    }

    @Test
    void rejetteLePremierCandidatEtRetente() {
        Enquete premier = generer(date, List.of());

        Enquete nouveau = generer(
                date, List.of(premier));

        assertTrue(
                SignatureEnquete.distance(
                        premier, nouveau) >= SEUIL
        );

        assertNotEquals(
                premier.solution(),
                nouveau.solution());

        assertNotEquals(
                premier.seed(),
                nouveau.seed());
    }

    @Test
    void conserveUneSolutionUnique() {
        Enquete enquete = generer(date, List.of());

        int nombreSolutions =
                new VerificateurUnicite().compterSolutions(
                        enquete.suspects(),
                        enquete.lieux(),
                        enquete.horaires(),
                        enquete.moyensAcces(),
                        enquete.indices()
                );

        assertEquals(1, nombreSolutions);
    }

    @Test
    void retourneUnEchecApresLaDerniereTentative() {

        Enquete premier = generer(date, List.of());

        GenerateurEnqueteDuJour limite =
                new GenerateurEnqueteDuJour(
                        SEUIL, 1, SECRET);

        assertTrue(
                limite.generer(
                        date, suspects, lieux,
                        horaires, moyensAcces,
                        List.of(premier)
                ).isEmpty()
        );
    }

    @Test
    void refuseUnSeuilInvalide() {
        assertThrows(IllegalArgumentException.class,
                () -> new GenerateurEnqueteDuJour(
                        -0.1, 100, SECRET));

        assertThrows(IllegalArgumentException.class,
                () -> new GenerateurEnqueteDuJour(
                        1.1, 100, SECRET));
    }

    @Test
    void refuseUnNombreDeTentativesInvalide() {
        assertThrows(IllegalArgumentException.class,
                () -> new GenerateurEnqueteDuJour(
                        SEUIL, 0, SECRET));
    }
}
