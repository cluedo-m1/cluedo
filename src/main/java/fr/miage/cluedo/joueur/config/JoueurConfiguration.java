package fr.miage.cluedo.joueur.config;

import fr.miage.cluedo.joueur.application.port.in.ConsulterEnqueteUseCase;
import fr.miage.cluedo.joueur.application.port.in.ConsulterScoresUseCase;
import fr.miage.cluedo.joueur.application.port.in.EvaluerScoreEnqueteUseCase;
import fr.miage.cluedo.joueur.application.port.in.FiltrerHypothesesUseCase;
import fr.miage.cluedo.joueur.application.port.out.EnqueteRepositoryPort;
import fr.miage.cluedo.joueur.application.port.out.ScorePartieRepositoryPort;
import fr.miage.cluedo.joueur.application.service.ConsultationEnqueteService;
import fr.miage.cluedo.joueur.application.service.ConsultationScoresService;
import fr.miage.cluedo.joueur.application.service.EvaluationScoreEnqueteService;
import fr.miage.cluedo.joueur.application.service.FiltrageHypothesesService;
import fr.miage.cluedo.joueur.domain.CalculateurScoreOptimalBfs;
import fr.miage.cluedo.joueur.domain.SolveurFiltrageBacktracking;
import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Assemblage du module « joueur » : le domaine et l'application n'ont aucune annotation Spring. */
@Configuration
class JoueurConfiguration {

    @Bean
    SolveurFiltrageBacktracking solveurFiltrageBacktracking() {
        return new SolveurFiltrageBacktracking();
    }

    @Bean
    FiltrerHypothesesUseCase filtrerHypothesesUseCase(
            EnqueteRepositoryPort enquetes, SolveurFiltrageBacktracking solveur) {
        return new FiltrageHypothesesService(enquetes, solveur);
    }

    @Bean
    ConsulterEnqueteUseCase consulterEnqueteUseCase(EnqueteRepositoryPort enquetes) {
        return new ConsultationEnqueteService(enquetes);
    }

    @Bean
    CalculateurScoreOptimalBfs calculateurScoreOptimalBfs(SolveurFiltrageBacktracking solveur) {
        return new CalculateurScoreOptimalBfs(solveur);
    }

    @Bean
    EvaluerScoreEnqueteUseCase evaluerScoreEnqueteUseCase(
            EnqueteRepositoryPort enquetes,
            ScorePartieRepositoryPort scores,
            CalculateurScoreOptimalBfs calculateur,
            SolveurFiltrageBacktracking solveur) {
        return new EvaluationScoreEnqueteService(enquetes, scores, calculateur, solveur, Clock.systemUTC());
    }

    @Bean
    ConsulterScoresUseCase consulterScoresUseCase(EnqueteRepositoryPort enquetes, ScorePartieRepositoryPort scores) {
        return new ConsultationScoresService(enquetes, scores);
    }
}
