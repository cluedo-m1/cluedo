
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
import org.springframework.beans.factory.annotation.Value;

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
public GenerateurEnqueteDuJour generateurEnqueteDuJour(
        @Value("${cluedo.daily.secret:}") String secret) {

    if (secret.isBlank()) {
        return new GenerateurEnqueteDuJour();
    }

    return new GenerateurEnqueteDuJour(
            GenerateurEnqueteDuJour.SEUIL_PAR_DEFAUT,
            GenerateurEnqueteDuJour.MAX_TENTATIVES_PAR_DEFAUT,
            secret);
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
