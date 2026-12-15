
package fr.miage.cluedo.generation.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class SimulationDiversiteTest {

    private static final int NOMBRE_JOURS = 3650;
    private static final int HISTORIQUE_JOURS = 30;

    private final GenerateurEnqueteDuJour generateur =
            new GenerateurEnqueteDuJour(
                    GenerateurEnqueteDuJour.SEUIL_PAR_DEFAUT,
                    GenerateurEnqueteDuJour.MAX_TENTATIVES_PAR_DEFAUT,
                    "secret-de-simulation-proctor-1234567890"
            );

    @Test
    void doitGenererDixAnsSansRepetitionSurTrenteJours() {

        LocalDate dateDebut = LocalDate.of(2026, 1, 1);

        Map<LocalDate, Enquete> historique =
                new LinkedHashMap<>();

        double distanceMinimale = 1.0;

        for (int jour = 0; jour < NOMBRE_JOURS; jour++) {

            LocalDate date = dateDebut.plusDays(jour);

            historique.keySet().removeIf(
                    ancienneDate -> ancienneDate.isBefore(
                            date.minusDays(HISTORIQUE_JOURS)));

            List<Enquete> anciennesEnquetes =
                    new ArrayList<>(historique.values());

            List<Suspect> suspects =
                    CatalogueEnqueteDuJour
                            .selectionnerSuspects(date);

            Enquete enquete = generateur.generer(
                    date,
                    suspects,
                    CatalogueEnquete.lieux(),
                    CatalogueEnquete.horaires(),
                    CatalogueEnquete.moyensAcces(),
                    anciennesEnquetes
            ).orElseThrow(() -> new AssertionError(
                    "Generation impossible pour le " + date));

            assertEquals(4, enquete.suspects().size());

            for (Enquete ancienne : anciennesEnquetes) {

                double distance =
                        SignatureEnquete.distance(
                                enquete, ancienne);

                assertTrue(
                        distance >= GenerateurEnqueteDuJour
                                .SEUIL_PAR_DEFAUT,
                        "Distance insuffisante le " + date);

                assertNotEquals(
                        SignatureEnquete.extraire(enquete),
                        SignatureEnquete.extraire(ancienne));

                distanceMinimale = Math.min(
                        distanceMinimale, distance);
            }

            historique.put(date, enquete);
        }

        System.out.println(
                "Nombre de jours valides : " + NOMBRE_JOURS);

        System.out.println(
                "Distance minimale : " + distanceMinimale);
    }
}
