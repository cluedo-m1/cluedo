
package fr.miage.cluedo.generation.config;

import fr.miage.cluedo.generation.application.port.in.GenererEnqueteUseCase;
import fr.miage.cluedo.generation.application.port.in.GenererEnqueteDuJourUseCase;

import fr.miage.cluedo.generation.application.port.out.EnqueteRepository;
import fr.miage.cluedo.generation.application.port.out.EnqueteDuJourRepository;

import fr.miage.cluedo.generation.application.service.ServiceGenerationEnquete;
import fr.miage.cluedo.generation.application.service.ServiceGenerationEnqueteDuJour;

import fr.miage.cluedo.generation.domain.GenerateurAffaire;
import fr.miage.cluedo.generation.domain.GenerateurEnqueteDuJour;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;

@Configuration
public class GenerationConfiguration {

    @Bean
    public GenerateurAffaire generateurAffaire() {
        return new GenerateurAffaire();
    }

    @Bean
    public GenererEnqueteUseCase genererEnqueteUseCase(
            GenerateurAffaire generateur,
            EnqueteRepository repository) {

        return new ServiceGenerationEnquete(
                generateur, repository);
    }

    @Bean
    public GenerateurEnqueteDuJour generateurEnqueteDuJour() {
        return new GenerateurEnqueteDuJour();
    }

    @Bean
    public GenererEnqueteDuJourUseCase genererEnqueteDuJourUseCase(
            GenerateurEnqueteDuJour generateur,
            EnqueteDuJourRepository repository) {

        return new ServiceGenerationEnqueteDuJour(
                generateur,
                repository,
                Clock.system(ZoneId.of("Europe/Paris")));
    }
}
