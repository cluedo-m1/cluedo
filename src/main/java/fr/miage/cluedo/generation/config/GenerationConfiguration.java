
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

import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.Clock;
import java.time.ZoneId;
import java.util.Objects;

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
            EnqueteDuJourRepository repository,
            PlatformTransactionManager transactionManager) {

        ServiceGenerationEnqueteDuJour service =
                new ServiceGenerationEnqueteDuJour(
                        generateur,
                        repository,
                        Clock.system(ZoneId.of("Europe/Paris")));

        TransactionTemplate transaction =
                new TransactionTemplate(transactionManager);

        transaction.setIsolationLevel(
                TransactionDefinition.ISOLATION_READ_COMMITTED);

        return () -> Objects.requireNonNull(
                transaction.execute(
                        status -> service.obtenirEnqueteDuJour()));
    }
}
