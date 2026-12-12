
package fr.miage.cluedo.generation.domain;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class DistanceJaccardTest {

    private static final double EPSILON = 0.000001;

    @Test
    void ensemblesIdentiques() {
        Set<String> a = Set.of("A", "B", "C", "D");

        assertEquals(0.0,
                DistanceJaccard.calculer(a, a), EPSILON);
    }

    @Test
    void ensemblesDisjoints() {
        Set<String> a = Set.of("A", "B");
        Set<String> b = Set.of("C", "D");

        assertEquals(1.0,
                DistanceJaccard.calculer(a, b), EPSILON);
    }

    @Test
    void uneCaracteristiqueDifferente() {
        Set<String> a = Set.of("A", "B", "C", "D");
        Set<String> b = Set.of("A", "B", "C", "E");

        assertEquals(0.4,
                DistanceJaccard.calculer(a, b), EPSILON);
    }

    @Test
    void deuxCaracteristiquesDifferentes() {
        Set<String> a = Set.of("A", "B", "C", "D");
        Set<String> b = Set.of("A", "B", "E", "F");

        assertEquals(2.0 / 3.0,
                DistanceJaccard.calculer(a, b), EPSILON);
    }

    @Test
    void troisCaracteristiquesDifferentes() {
        Set<String> a = Set.of("A", "B", "C", "D");
        Set<String> b = Set.of("A", "E", "F", "G");

        assertEquals(6.0 / 7.0,
                DistanceJaccard.calculer(a, b), EPSILON);
    }

    @Test
    void deuxEnsemblesVides() {
        assertEquals(0.0,
                DistanceJaccard.calculer(Set.of(), Set.of()),
                EPSILON);
    }

    @Test
    void unEnsembleVide() {
        assertEquals(1.0,
                DistanceJaccard.calculer(Set.of(), Set.of("A")),
                EPSILON);
    }

    @Test
    void distanceSymetrique() {
        Set<String> a = Set.of("A", "B", "C");
        Set<String> b = Set.of("A", "D");

        assertEquals(
                DistanceJaccard.calculer(a, b),
                DistanceJaccard.calculer(b, a),
                EPSILON);
    }

    @Test
    void ensembleNullRefuse() {
        assertThrows(NullPointerException.class,
                () -> DistanceJaccard.calculer(null, Set.of()));

        assertThrows(NullPointerException.class,
                () -> DistanceJaccard.calculer(Set.of(), null));
    }
}
