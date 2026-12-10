
package fr.miage.cluedo.generation.application.service;

import fr.miage.cluedo.generation.application.port.in.GenererEnqueteDuJourUseCase;
import fr.miage.cluedo.generation.application.port.out.EnqueteDuJourRepository;
import fr.miage.cluedo.generation.domain.*;


import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class ServiceGenerationEnqueteDuJour
        implements GenererEnqueteDuJourUseCase {

    public static final int HISTORIQUE_JOURS = 30;

    private final GenerateurEnqueteDuJour generateur;
    private final EnqueteDuJourRepository repository;
    private final Clock clock;

    public ServiceGenerationEnqueteDuJour(
            GenerateurEnqueteDuJour generateur,
            EnqueteDuJourRepository repository,
            Clock clock) {

        this.generateur = Objects.requireNonNull(generateur);
        this.repository = Objects.requireNonNull(repository);
        this.clock = Objects.requireNonNull(clock);
    }

    @Override
   
    public Enquete obtenirEnqueteDuJour() {

        LocalDate date = LocalDate.now(clock);

        // 1. Rechercher une enquete existante
        Optional<Enquete> existante =
                repository.trouverParDate(date);

        if (existante.isPresent()) {
            return existante.get();
        }

        // 2. Obtenir le verrou transactionnel
        repository.verrouillerGeneration();

        // 3. Recalculer la date apres une eventuelle attente
        LocalDate dateGeneration = LocalDate.now(clock);

        // 4. Verifier de nouveau apres le verrouillage
        existante = repository.trouverParDate(dateGeneration);

        if (existante.isPresent()) {
            return existante.get();
        }

        // 5. Recuperer les 30 derniers jours
        List<Enquete> historique =
                repository.trouverHistorique(
                        dateGeneration.minusDays(HISTORIQUE_JOURS),
                        dateGeneration);

        // 6. Selectionner quatre suspects
        List<Suspect> suspects =
                CatalogueEnqueteDuJour
                        .selectionnerSuspects(dateGeneration);

        // 7. Generer une enquete suffisamment differente
        Enquete enquete = generateur.generer(
                dateGeneration,
                suspects,
                CatalogueEnquete.lieux(),
                CatalogueEnquete.horaires(),
                CatalogueEnquete.moyensAcces(),
                historique
        ).orElseThrow(() ->
                new GenerationImpossibleException(
                    "Impossible de generer une enquete "
                    + "suffisamment differente pour le "
                    + dateGeneration
                ));

        // 8. Sauvegarder l'enquete
        repository.sauvegarder(dateGeneration, enquete);

        return enquete;
    }
}
