package fr.miage.cluedo.generation.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GraineQuotidienneTest {

    private static final String SECRET =
            "secret-de-test-proctor-1234567890123456";

    private static final LocalDate DATE =
            LocalDate.of(2026, 12, 10);

    @Test
    void doitProduireLaMemeGrainePourLaMemeDate() {

        GraineQuotidienne graine =
                new GraineQuotidienne(SECRET);

        assertEquals(
                graine.calculer(DATE),
                graine.calculer(DATE));
    }

    @Test
    void doitEtreReproductibleEntreDeuxInstances() {

        assertEquals(
                new GraineQuotidienne(SECRET).calculer(DATE),
                new GraineQuotidienne(SECRET).calculer(DATE));
    }

    @Test
    void doitProduireDesGrainesDifferentesSelonLaDate() {

        GraineQuotidienne graine =
                new GraineQuotidienne(SECRET);

        assertNotEquals(
                graine.calculer(DATE),
                graine.calculer(DATE.plusDays(1)));
    }

    @Test
    void doitProduireDesGrainesDifferentesSelonLeSecret() {

        GraineQuotidienne premiere =
                new GraineQuotidienne(SECRET);

        GraineQuotidienne seconde =
                new GraineQuotidienne(SECRET + "-autre");

        assertNotEquals(
                premiere.calculer(DATE),
                seconde.calculer(DATE));
    }

    @Test
    void doitRefuserUnSecretTropCourt() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new GraineQuotidienne("123"));
    }

    @Test
    void doitRefuserUneDateNulle() {

        assertThrows(
                NullPointerException.class,
                () -> new GraineQuotidienne(SECRET)
                        .calculer(null));
    }

    @Test
    void doitReproduireLaMemeGrainePourLaMemeTentative() {

        GraineQuotidienne premiere =
                new GraineQuotidienne(SECRET);

        GraineQuotidienne seconde =
                new GraineQuotidienne(SECRET);

        assertEquals(
                premiere.calculer(DATE, 0),
                seconde.calculer(DATE, 0));
    }

    @Test
    void doitProduireDesGrainesDifferentesSelonLaTentative() {

        GraineQuotidienne graine =
                new GraineQuotidienne(SECRET);

        assertNotEquals(
                graine.calculer(DATE, 0),
                graine.calculer(DATE, 1));
    }

    @Test
    void doitProduireDesGrainesDeTentativeDifferentesSelonLaDate() {

        GraineQuotidienne graine =
                new GraineQuotidienne(SECRET);

        assertNotEquals(
                graine.calculer(DATE, 0),
                graine.calculer(DATE.plusDays(1), 0));
    }

    @Test
    void doitProduireDesGrainesDeTentativeDifferentesSelonLeSecret() {

        GraineQuotidienne premiere =
                new GraineQuotidienne(SECRET);

        GraineQuotidienne seconde =
                new GraineQuotidienne(SECRET + "-autre");

        assertNotEquals(
                premiere.calculer(DATE, 0),
                seconde.calculer(DATE, 0));
    }

    @Test
    void doitRefuserUneTentativeNegative() {

        GraineQuotidienne graine =
                new GraineQuotidienne(SECRET);

        assertThrows(
                IllegalArgumentException.class,
                () -> graine.calculer(DATE, -1));
    }

    @Test
    void doitRefuserUneDateNullePourUneTentative() {

        GraineQuotidienne graine =
                new GraineQuotidienne(SECRET);

        assertThrows(
                NullPointerException.class,
                () -> graine.calculer(null, 0));
    }
}