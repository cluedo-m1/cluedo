
package fr.miage.cluedo.generation.adapter.out.persistence;

import fr.miage.cluedo.generation.domain.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class EnqueteDuJourPersistenceAdapterTest {

    @Autowired
    private EnqueteDuJourPersistenceAdapter repository;

    private final LocalDate date =
            LocalDate.of(2099, 12, 8);

    private Enquete creerEnquete(long seed) {
        return new GenerateurAffaire().generer(
                List.of(
                    new Suspect("Alice",
                        Set.of(MoyenAcces.CLE),
                        Set.of(Horaire.values())),
                    new Suspect("Lucas",
                        Set.of(),
                        Set.of(Horaire.values()))
                ),
                List.of(
                    new Lieu("Bibliothèque",
                        MoyenAcces.ACCES_LIBRE),
                    new Lieu("Secrétariat",
                        MoyenAcces.CLE)
                ),
                List.of(Horaire.values()),
                List.of(MoyenAcces.values()),
                seed
        ).orElseThrow();
    }

    @Test
    void doitSauvegarderEtRetrouverUneEnqueteParDate() {

        Enquete enquete = creerEnquete(42L);

        repository.sauvegarder(date, enquete);

        Enquete retrouvee = repository
                .trouverParDate(date)
                .orElseThrow();

        assertEquals(enquete, retrouvee);
    }

    @Test
    void doitRetournerVidePourUneDateInconnue() {

        assertTrue(
                repository.trouverParDate(date).isEmpty()
        );
    }

    @Test
    void doitRetrouverLaMemeEnquetePourUneMemeDate() {

        Enquete enquete = creerEnquete(42L);

        repository.sauvegarder(date, enquete);

        Enquete premiere = repository
                .trouverParDate(date).orElseThrow();

        Enquete seconde = repository
                .trouverParDate(date).orElseThrow();

        assertEquals(premiere, seconde);
        assertEquals(premiere.id(), seconde.id());
    }

    @Test
    void doitRecupererHistoriqueDesTrenteDerniersJours() {

        Enquete ancienne = creerEnquete(1L);
        Enquete limite = creerEnquete(2L);
        Enquete recente = creerEnquete(3L);
        Enquete actuelle = creerEnquete(4L);

        repository.sauvegarder(
                date.minusDays(31), ancienne);

        repository.sauvegarder(
                date.minusDays(30), limite);

        repository.sauvegarder(
                date.minusDays(1), recente);

        repository.sauvegarder(date, actuelle);

        List<Enquete> historique =
                repository.trouverHistorique(
                        date.minusDays(30), date);

        assertEquals(List.of(limite, recente), historique);
    }

    @Test
    void doitRetournerUnHistoriqueVide() {

        List<Enquete> historique =
                repository.trouverHistorique(
                        date.minusDays(30), date);

        assertTrue(historique.isEmpty());
    }

    @Test
    void doitRefuserDeuxEnquetesPourUneMemeDate() {

        Enquete premiere = creerEnquete(42L);
        Enquete seconde = creerEnquete(43L);

        repository.sauvegarder(date, premiere);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> repository.sauvegarder(date, seconde)
        );
    }

    @Test
    void doitRefuserUneMemeEnquetePourDeuxDates() {

        Enquete enquete = creerEnquete(42L);

        repository.sauvegarder(date, enquete);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> repository.sauvegarder(
                        date.plusDays(1), enquete)
        );
    }

    @Test
    void doitConserverLaSolutionSecrete() {

        Enquete enquete = creerEnquete(42L);

        repository.sauvegarder(date, enquete);

        Enquete retrouvee = repository
                .trouverParDate(date).orElseThrow();

        assertEquals(
                enquete.solution(),
                retrouvee.solution()
        );
    }
}
