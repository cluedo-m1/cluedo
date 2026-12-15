
package fr.miage.cluedo.generation.application.port.out;

import fr.miage.cluedo.generation.domain.Enquete;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EnqueteDuJourRepository {

    Optional<Enquete> trouverParDate(LocalDate date);

    List<Enquete> trouverHistorique(
            LocalDate dateDebut,
            LocalDate dateFin
    );

    void sauvegarder(LocalDate date, Enquete enquete);
    void verrouillerGeneration();
}
