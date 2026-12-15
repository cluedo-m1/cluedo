
package fr.miage.cluedo.generation.application.service;

import fr.miage.cluedo.generation.application.port.out.EnqueteDuJourRepository;
import fr.miage.cluedo.generation.domain.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

class ServiceGenerationEnqueteDuJourTest {

    private static final LocalDate DATE =
            LocalDate.of(2026, 12, 10);

    private EnqueteDuJourRepository repository;
    private GenerateurEnqueteDuJour generateur;
    private ServiceGenerationEnqueteDuJour service;

    @BeforeEach
    void initialiser() {

        repository = mock(EnqueteDuJourRepository.class);
        generateur = mock(GenerateurEnqueteDuJour.class);

        Clock clock = Clock.fixed(
                Instant.parse("2026-12-10T10:00:00Z"),
                ZoneId.of("Europe/Paris"));

        service = new ServiceGenerationEnqueteDuJour(
                generateur,
                repository,
                clock);
    }

    private Enquete creerEnquete() {

        return new GenerateurAffaire().generer(
                CatalogueEnqueteDuJour.selectionnerSuspects(DATE),
                CatalogueEnquete.lieux(),
                CatalogueEnquete.horaires(),
                CatalogueEnquete.moyensAcces(),
                42L
        ).orElseThrow();
    }

    private void preparerGeneration(Enquete enquete) {

        when(repository.trouverParDate(DATE))
                .thenReturn(Optional.empty());

        when(repository.trouverHistorique(
                DATE.minusDays(30), DATE))
                .thenReturn(List.of());

        when(generateur.generer(
                eq(DATE),
                anyList(),
                anyList(),
                anyList(),
                anyList(),
                anyList()))
                .thenReturn(Optional.of(enquete));
    }

    @Test
    void doitRetournerUneEnqueteExistante() {

        Enquete enquete = creerEnquete();

        when(repository.trouverParDate(DATE))
                .thenReturn(Optional.of(enquete));

        Enquete resultat = service.obtenirEnqueteDuJour();

        assertEquals(enquete, resultat);
    }

    @Test
    void neDoitPasRegenererUneEnqueteExistante() {

        when(repository.trouverParDate(DATE))
                .thenReturn(Optional.of(creerEnquete()));

        service.obtenirEnqueteDuJour();

        verifyNoInteractions(generateur);

        verify(repository, never())
                .sauvegarder(any(), any());

        verify(repository, never())
                .trouverHistorique(any(), any());
    }

    @Test
    void doitGenererUneEnqueteSiElleNExistePas() {

        Enquete enquete = creerEnquete();

        preparerGeneration(enquete);

        Enquete resultat = service.obtenirEnqueteDuJour();

        assertEquals(enquete, resultat);

        verify(generateur).generer(
                eq(DATE),
                anyList(),
                anyList(),
                anyList(),
                anyList(),
                anyList());
    }

    @Test
    void doitSauvegarderLaNouvelleEnquete() {

        Enquete enquete = creerEnquete();

        preparerGeneration(enquete);

        service.obtenirEnqueteDuJour();

        verify(repository, times(1))
                .sauvegarder(DATE, enquete);
    }

    @Test
    void doitConsulterLesTrenteDerniersJours() {

        preparerGeneration(creerEnquete());

        service.obtenirEnqueteDuJour();

        verify(repository).trouverHistorique(
                DATE.minusDays(30),
                DATE);
    }

    @Test
    void doitTransmettreHistoriqueAuGenerateur() {

        Enquete ancienne = creerEnquete();
        Enquete nouvelle = creerEnquete();

        List<Enquete> historique = List.of(ancienne);

        when(repository.trouverParDate(DATE))
                .thenReturn(Optional.empty());

        when(repository.trouverHistorique(
                DATE.minusDays(30), DATE))
                .thenReturn(historique);

        when(generateur.generer(
                eq(DATE),
                anyList(),
                anyList(),
                anyList(),
                anyList(),
                eq(historique)))
                .thenReturn(Optional.of(nouvelle));

        service.obtenirEnqueteDuJour();

        verify(generateur).generer(
                eq(DATE),
                anyList(),
                anyList(),
                anyList(),
                anyList(),
                eq(historique));
    }

    @Test
    void doitUtiliserLeCatalogueQuotidien() {

        preparerGeneration(creerEnquete());

        service.obtenirEnqueteDuJour();

        verify(generateur).generer(
                DATE,
                CatalogueEnqueteDuJour.selectionnerSuspects(DATE),
                CatalogueEnquete.lieux(),
                CatalogueEnquete.horaires(),
                CatalogueEnquete.moyensAcces(),
                List.of());
    }

    @Test
    void doitLeverUneExceptionSiGenerationImpossible() {

        when(repository.trouverParDate(DATE))
                .thenReturn(Optional.empty());

        when(repository.trouverHistorique(
                DATE.minusDays(30), DATE))
                .thenReturn(List.of());

        when(generateur.generer(
                eq(DATE),
                anyList(),
                anyList(),
                anyList(),
                anyList(),
                anyList()))
                .thenReturn(Optional.empty());

        assertThrows(
                GenerationImpossibleException.class,
                () -> service.obtenirEnqueteDuJour());

        verify(repository, never())
                .sauvegarder(any(), any());
    }

    @Test
    void doitRetournerLaMemeEnquetePourDeuxDemandes() {

        Enquete enquete = creerEnquete();

        preparerGeneration(enquete);

        when(repository.trouverParDate(DATE))
                .thenReturn(
                        Optional.empty(),
                        Optional.empty(),
                        Optional.of(enquete));

        Enquete premiere = service.obtenirEnqueteDuJour();
        Enquete seconde = service.obtenirEnqueteDuJour();

        assertEquals(premiere.id(), seconde.id());

        verify(repository, times(1))
                .sauvegarder(DATE, enquete);

        verify(generateur, times(1)).generer(
                eq(DATE),
                anyList(),
                anyList(),
                anyList(),
                anyList(),
                anyList());
    }

    @Test
    void doitRespecterLeFuseauHoraireDeParis() {

        Clock clock = Clock.fixed(
                Instant.parse("2026-12-09T23:30:00Z"),
                ZoneId.of("Europe/Paris"));

        ServiceGenerationEnqueteDuJour serviceParis =
                new ServiceGenerationEnqueteDuJour(
                        generateur,
                        repository,
                        clock);

        Enquete enquete = creerEnquete();

        when(repository.trouverParDate(DATE))
                .thenReturn(Optional.of(enquete));

        assertEquals(
                enquete,
                serviceParis.obtenirEnqueteDuJour());

        verify(repository).trouverParDate(DATE);
    }

@Test
void doitVerrouillerAvantDeGenerer() {

    Enquete enquete = creerEnquete();

    preparerGeneration(enquete);

    service.obtenirEnqueteDuJour();

    var ordre = inOrder(repository, generateur);

    ordre.verify(repository).trouverParDate(DATE);

    ordre.verify(repository).verrouillerGeneration();

    ordre.verify(repository).trouverParDate(DATE);

    ordre.verify(repository).trouverHistorique(
            DATE.minusDays(30), DATE);

    ordre.verify(generateur).generer(
            eq(DATE),
            anyList(),
            anyList(),
            anyList(),
            anyList(),
            anyList());

    ordre.verify(repository).sauvegarder(DATE, enquete);
}

@Test
void neDoitPasVerrouillerSiEnqueteExistante() {

    when(repository.trouverParDate(DATE))
            .thenReturn(Optional.of(creerEnquete()));

    service.obtenirEnqueteDuJour();

    verify(repository, never())
            .verrouillerGeneration();

    verifyNoInteractions(generateur);
}

@Test
void doitRetrouverUneEnqueteCreeePendantAttente() {

    Enquete enquete = creerEnquete();

    when(repository.trouverParDate(DATE))
            .thenReturn(
                    Optional.empty(),
                    Optional.of(enquete));

    Enquete resultat = service.obtenirEnqueteDuJour();

    assertEquals(enquete, resultat);

    verify(repository).verrouillerGeneration();

    verify(repository, times(2))
            .trouverParDate(DATE);

    verifyNoInteractions(generateur);

    verify(repository, never())
            .sauvegarder(any(), any());

    verify(repository, never())
            .trouverHistorique(any(), any());
}

@Test
void doitInterrompreGenerationSiVerrouImpossible() {

    when(repository.trouverParDate(DATE))
            .thenReturn(Optional.empty());

    doThrow(new IllegalStateException("Verrou indisponible"))
            .when(repository)
            .verrouillerGeneration();

    assertThrows(
            IllegalStateException.class,
            () -> service.obtenirEnqueteDuJour());

    verifyNoInteractions(generateur);

    verify(repository, never())
            .sauvegarder(any(), any());
}

}
