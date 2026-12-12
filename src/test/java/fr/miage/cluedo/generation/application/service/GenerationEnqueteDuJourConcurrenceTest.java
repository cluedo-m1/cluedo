
package fr.miage.cluedo.generation.application.service;

import fr.miage.cluedo.generation.application.port.in.GenererEnqueteDuJourUseCase;
import fr.miage.cluedo.generation.application.port.out.EnqueteDuJourRepository;
import fr.miage.cluedo.generation.domain.Enquete;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import fr.miage.cluedo.generation.domain.*;


import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:concurrence;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DEFAULT_NULL_ORDERING=HIGH"
})
class GenerationEnqueteDuJourConcurrenceTest {

    @Autowired
    private PlatformTransactionManager transactionManager;

    @Autowired
    private GenererEnqueteDuJourUseCase service;

    @Autowired
    private EnqueteDuJourRepository repository;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void doitRetournerLaMemeEnquetePourDixJoueurs()
            throws Exception {

        int nombreJoueurs = 10;

        LocalDate date = LocalDate.now(
                ZoneId.of("Europe/Paris"));

        assertTrue(repository.trouverParDate(date).isEmpty(),
                "Le test doit commencer sans enquete du jour");

        ExecutorService executor =
                Executors.newFixedThreadPool(nombreJoueurs);

        CountDownLatch joueursPrets =
                new CountDownLatch(nombreJoueurs);

        CountDownLatch depart = new CountDownLatch(1);

        List<Future<Enquete>> resultats =
                new ArrayList<>();

        try {

            for (int i = 0; i < nombreJoueurs; i++) {

                resultats.add(executor.submit(() -> {

                    joueursPrets.countDown();

                    if (!depart.await(30, TimeUnit.SECONDS)) {
                        throw new IllegalStateException(
                                "Delai de depart depasse");
                    }

                    return service.obtenirEnqueteDuJour();
                }));
            }

            assertTrue(joueursPrets.await(
                    30, TimeUnit.SECONDS));

            depart.countDown();

            Set<UUID> identifiants = new HashSet<>();

            for (Future<Enquete> resultat : resultats) {

                Enquete enquete =
                        resultat.get(60, TimeUnit.SECONDS);

                assertNotNull(enquete);

                identifiants.add(enquete.id());
            }

            assertEquals(1, identifiants.size());

            Integer nombreEnquetes = jdbc.queryForObject("""
                    SELECT COUNT(*)
                    FROM generation_enquete_du_jour
                    WHERE date_enquete = ?
                    """,
                    Integer.class,
                    date);

            assertEquals(1, nombreEnquetes);

            Enquete sauvegardee =
                    repository.trouverParDate(date)
                            .orElseThrow();

            assertTrue(
                    identifiants.contains(sauvegardee.id()));

        } finally {

            depart.countDown();
            executor.shutdownNow();
            executor.awaitTermination(
                    30, TimeUnit.SECONDS);
        }
    }

@Test
void doitAnnulerLaSauvegardeEnCasErreur() {

    LocalDate date = LocalDate.of(2099, 12, 31);

    Enquete enquete = new GenerateurAffaire().generer(
            CatalogueEnquete.suspects(),
            CatalogueEnquete.lieux(),
            CatalogueEnquete.horaires(),
            CatalogueEnquete.moyensAcces(),
            42L
    ).orElseThrow();

    TransactionTemplate transaction =
            new TransactionTemplate(transactionManager);

    assertThrows(IllegalStateException.class, () ->
            transaction.executeWithoutResult(status -> {

                repository.verrouillerGeneration();

                repository.sauvegarder(date, enquete);

                assertTrue(
                        repository.trouverParDate(date)
                                .isPresent());

                throw new IllegalStateException(
                        "Erreur simulee apres sauvegarde");
            })
    );

    assertTrue(repository.trouverParDate(date).isEmpty());

    Integer nombreEnquetes = jdbc.queryForObject("""
            SELECT COUNT(*)
            FROM generation_enquete
            WHERE id = ?
            """,
            Integer.class,
            enquete.id());

    assertEquals(0, nombreEnquetes);
}

}
