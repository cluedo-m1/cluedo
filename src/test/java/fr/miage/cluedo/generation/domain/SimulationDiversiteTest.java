
package fr.miage.cluedo.generation.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SimulationDiversiteTest {

    private static final int NB_JOURS = 3650;

    @Test
    void doitGenererDixAnsSansRepetitionSurTrenteJours() {

        GenerateurEnqueteDuJour generateur =
                new GenerateurEnqueteDuJour();

        Map<LocalDate, Enquete> historique =
                new LinkedHashMap<>();

        LocalDate debut = LocalDate.of(2026, 1, 1);

        double distanceMinimale = 1.0;

        for (int i = 0; i < NB_JOURS; i++) {

            LocalDate date = debut.plusDays(i);

            historique.keySet().removeIf(
                    ancienne -> ancienne.isBefore(
                            date.minusDays(30)));

            List<Suspect> suspects =
                    CatalogueEnqueteDuJour
                            .selectionnerSuspects(date);

            Enquete enquete = generateur.generer(
                    date,
                    suspects,
                    CatalogueEnquete.lieux(),
                    CatalogueEnquete.horaires(),
                    CatalogueEnquete.moyensAcces(),
                    new ArrayList<>(historique.values())
            ).orElseThrow(() -> new AssertionError(
                    "Echec de generation pour le " + date));

            assertEquals(4, enquete.suspects().size());

            for (Enquete ancienne : historique.values()) {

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

        System.out.println("Jours valides : " + NB_JOURS);

        System.out.printf(
                "Distance minimale : %.3f%n",
                distanceMinimale);
    }
}
