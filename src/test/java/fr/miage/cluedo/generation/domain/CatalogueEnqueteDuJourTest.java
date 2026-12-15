
package fr.miage.cluedo.generation.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CatalogueEnqueteDuJourTest {

    private static final LocalDate DATE =
            LocalDate.of(2026, 12, 10);

    @Test
    void doitContenirDixSuspects() {

        assertEquals(10,
                CatalogueEnqueteDuJour.catalogueGlobal().size());
    }

    @Test
    void doitContenirDixSuspectsDistincts() {

        long nombre = CatalogueEnqueteDuJour.catalogueGlobal()
                .stream()
                .map(Suspect::nom)
                .distinct()
                .count();

        assertEquals(10, nombre);
    }

    @Test
    void doitConserverLesSuspectsHistoriques() {

        assertTrue(
                CatalogueEnqueteDuJour.catalogueGlobal()
                        .containsAll(CatalogueEnquete.suspects()));
    }

    @Test
    void doitSelectionnerQuatreSuspects() {

        assertEquals(4,
                CatalogueEnqueteDuJour
                        .selectionnerSuspects(DATE).size());
    }

    @Test
    void doitSelectionnerDesSuspectsDistincts() {

        List<Suspect> suspects =
                CatalogueEnqueteDuJour.selectionnerSuspects(DATE);

        assertEquals(4, new HashSet<>(suspects).size());
    }

    @Test
    void doitSelectionnerLesSuspectsDuCatalogue() {

        assertTrue(
                CatalogueEnqueteDuJour.catalogueGlobal()
                        .containsAll(CatalogueEnqueteDuJour
                                .selectionnerSuspects(DATE)));
    }

    @Test
    void doitEtreReproductiblePourUneMemeDate() {

        assertEquals(
                CatalogueEnqueteDuJour.selectionnerSuspects(DATE),
                CatalogueEnqueteDuJour.selectionnerSuspects(DATE));
    }

    @Test
    void doitVarierLesGroupesAuFilDesJours() {

        Set<Set<Suspect>> groupes = new HashSet<>();

        for (int i = 0; i < 30; i++) {

            groupes.add(Set.copyOf(
                    CatalogueEnqueteDuJour.selectionnerSuspects(
                            DATE.plusDays(i))));
        }

        assertTrue(groupes.size() > 1);
    }

    @Test
    void doitConserverLeCatalogueClassique() {

        assertEquals(4, CatalogueEnquete.suspects().size());
    }

    @Test
    void doitRefuserUneDateNulle() {

        assertThrows(
                NullPointerException.class,
                () -> CatalogueEnqueteDuJour
                        .selectionnerSuspects(null));
    }
}
