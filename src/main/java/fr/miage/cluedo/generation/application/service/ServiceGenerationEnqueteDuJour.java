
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

        // 1. Recuperer la date du jour
        LocalDate date = LocalDate.now(clock);

        // 2. Verifier si une enquete existe deja
        Optional<Enquete> existante =
                repository.trouverParDate(date);

        if (existante.isPresent()) {
            return existante.get();
        }

        // 3. Recuperer les 30 derniers jours
        List<Enquete> historique =
                repository.trouverHistorique(
                        date.minusDays(HISTORIQUE_JOURS),
                        date);

        // 4. Selectionner quatre suspects
        List<Suspect> suspects =
                CatalogueEnqueteDuJour
                        .selectionnerSuspects(date);

        // 5. Generer une enquete suffisamment differente
        Enquete enquete = generateur.generer(
                date,
                suspects,
                CatalogueEnquete.lieux(),
                CatalogueEnquete.horaires(),
                CatalogueEnquete.moyensAcces(),
                historique
        ).orElseThrow(() ->
                new GenerationImpossibleException(
                    "Impossible de generer une enquete "
                    + "suffisamment differente pour le " + date
                ));

        // 6. Sauvegarder l'enquete quotidienne
        repository.sauvegarder(date, enquete);

        // 7. Retourner l'enquete
        return enquete;
    }
}
