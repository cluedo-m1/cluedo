
package fr.miage.cluedo.campus.domain.generation;

import fr.miage.cluedo.campus.domain.algo.Dijkstra;
import fr.miage.cluedo.campus.domain.model.Batiment;
import fr.miage.cluedo.campus.domain.model.Graphe;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class GenerateurCampusTest {

    private static final LocalDate JOUR = LocalDate.of(2026, 12, 11);

    @Test
    void facile_contient6Batiments() {
        CampusGenere campus = GenerateurCampus.generer(NiveauCampus.FACILE, JOUR);

        assertEquals(6, campus.batiments().size());
    }

    @Test
    void moyenne_contient14_difficile_contient24() {
        CampusGenere moyenne = GenerateurCampus.generer(NiveauCampus.MOYENNE, JOUR);
        CampusGenere difficile = GenerateurCampus.generer(NiveauCampus.DIFFICILE, JOUR);

        assertEquals(14, moyenne.batiments().size());
        assertEquals(24, difficile.batiments().size());
    }

    @Test
    void memeDateEtMemeNiveau_memeCampus() {
        CampusGenere campus1 = GenerateurCampus.generer(NiveauCampus.FACILE, JOUR);
        CampusGenere campus2 = GenerateurCampus.generer(NiveauCampus.FACILE, JOUR);

        assertEquals(campus1, campus2);
    }

    @Test
    void datesDifferentes_campusDifferents() {
        CampusGenere campus1 = GenerateurCampus.generer(NiveauCampus.FACILE, JOUR);
        CampusGenere campus2 = GenerateurCampus.generer(NiveauCampus.FACILE, JOUR.plusDays(1));

        assertNotEquals(campus1, campus2);
    }

    @Test
    void dureesEntre1et15() {
        CampusGenere campus = GenerateurCampus.generer(NiveauCampus.FACILE, JOUR);

        for (var c : campus.connexions()) {
            assertTrue(c.duree() >= 1 && c.duree() <= 15);
        }
    }

    @Test
    void nombreDeConnexions() {
        CampusGenere facile = GenerateurCampus.generer(NiveauCampus.FACILE, JOUR);
        CampusGenere moyenne = GenerateurCampus.generer(NiveauCampus.MOYENNE, JOUR);
        CampusGenere difficile = GenerateurCampus.generer(NiveauCampus.DIFFICILE, JOUR);

        assertEquals(16, facile.connexions().size());
        assertEquals(40, moyenne.connexions().size());
        assertEquals(70, difficile.connexions().size());
    }

    @Test
    void campusFortementConnexe() {
        CampusGenere campus = GenerateurCampus.generer(NiveauCampus.DIFFICILE, JOUR);
        Graphe graphe = new Graphe(campus.connexions());

        for (Batiment a : campus.batiments()) {
            for (Batiment b : campus.batiments()) {
                var resultat = Dijkstra.dureeMinimale(graphe, a, b);

                assertTrue(
                        resultat.isPresent(),
                        "Aucun chemin trouvé entre " + a.code() + " et " + b.code()
                );
            }
        }
    }

    @Test
    void proprietes_sur90jours_et_3niveaux() {
        for (NiveauCampus niveau : NiveauCampus.values()) {
            for (int jour = 0; jour < 90; jour++) {
                LocalDate date = JOUR.plusDays(jour);
                CampusGenere campus = GenerateurCampus.generer(niveau, date);

                int n = niveau.nombreBatiments();
                int nombreConnexionsAttendu =
                        2 * ((n - 1) + niveau.nombreCheminsSupplementaires());

                // 1. Bon nombre de bâtiments
                assertEquals(n, campus.batiments().size());

                // 2. Bon nombre de connexions
                assertEquals(nombreConnexionsAttendu, campus.connexions().size());

                // 3. Déterminisme
                CampusGenere campusRegene = GenerateurCampus.generer(niveau, date);
                assertEquals(campus, campusRegene);

                // 4. Toutes les durées entre 1 et 15
                for (var c : campus.connexions()) {
                    assertTrue(c.duree() >= 1 && c.duree() <= 15,
                            "Durée hors limites : " + c.duree()
                                    + " le " + date + " (" + niveau + ")");
                }
            }
        }
    }
}
