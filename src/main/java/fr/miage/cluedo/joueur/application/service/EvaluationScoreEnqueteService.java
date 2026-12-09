package fr.miage.cluedo.joueur.application.service;

import fr.miage.cluedo.joueur.application.EnqueteIntrouvableException;
import fr.miage.cluedo.joueur.application.port.in.EvaluerScoreEnqueteUseCase;
import fr.miage.cluedo.joueur.application.port.out.EnqueteRepositoryPort;
import fr.miage.cluedo.joueur.application.port.out.ScorePartieRepositoryPort;
import fr.miage.cluedo.joueur.domain.CalculateurScoreOptimalBfs;
import fr.miage.cluedo.joueur.domain.ContrainteLogique;
import fr.miage.cluedo.joueur.domain.EnqueteFiltrage;
import fr.miage.cluedo.joueur.domain.HypotheseJoueur;
import fr.miage.cluedo.joueur.domain.IndiceEnquete;
import fr.miage.cluedo.joueur.domain.ResultatOptimal;
import fr.miage.cluedo.joueur.domain.ScorePartie;
import fr.miage.cluedo.joueur.domain.SolveurFiltrageBacktracking;
import java.time.Clock;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Set;

/** Orchestration : charger l'enquête, valider la saisie, calculer le minimum, noter, enregistrer. */
public class EvaluationScoreEnqueteService implements EvaluerScoreEnqueteUseCase {

    private final EnqueteRepositoryPort enquetes;
    private final ScorePartieRepositoryPort scores;
    private final CalculateurScoreOptimalBfs calculateur;
    private final SolveurFiltrageBacktracking solveur;
    private final Clock horloge;

    public EvaluationScoreEnqueteService(
            EnqueteRepositoryPort enquetes,
            ScorePartieRepositoryPort scores,
            CalculateurScoreOptimalBfs calculateur,
            SolveurFiltrageBacktracking solveur,
            Clock horloge) {
        this.enquetes = enquetes;
        this.scores = scores;
        this.calculateur = calculateur;
        this.solveur = solveur;
        this.horloge = horloge;
    }

    @Override
    public ScorePartie evaluerEtEnregistrer(
            long enqueteId, String pseudoJoueur, Set<Long> indicesUtilisesIds, HypotheseJoueur hypotheseFinale) {
        EnqueteFiltrage enquete = enquetes.trouverParId(enqueteId)
                .orElseThrow(() -> new EnqueteIntrouvableException(enqueteId));
        enquete.verifierAccusationComplete(hypotheseFinale);
        List<ContrainteLogique> clausesUtilisees = enquete.contraintesActives(indicesUtilisesIds);
        ResultatOptimal optimal = calculateur.calculer(enquete);

        List<ContrainteLogique> toutesClauses = enquete.indices().stream().map(IndiceEnquete::contrainte).toList();
        boolean resolu = compter(enquete, toutesClauses, hypotheseFinale) == 1;
        boolean indicesSuffisants = compter(enquete, clausesUtilisees, HypotheseJoueur.aucune()) == 1;

        ScorePartie score = ScorePartie.noter(
                enqueteId,
                pseudoJoueur,
                indicesUtilisesIds.size(),
                resolu,
                indicesSuffisants,
                optimal,
                horloge.instant().truncatedTo(ChronoUnit.MILLIS));
        return scores.enregistrer(score);
    }

    private long compter(EnqueteFiltrage enquete, List<ContrainteLogique> clauses, HypotheseJoueur hypothese) {
        return solveur.filtrer(enquete, clauses, hypothese).totalScenariosCompatibles();
    }
}
