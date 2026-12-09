package fr.miage.cluedo.joueur.application.port.in;

import fr.miage.cluedo.joueur.application.EnqueteIntrouvableException;
import fr.miage.cluedo.joueur.domain.EnqueteInvalideException;
import fr.miage.cluedo.joueur.domain.HypotheseJoueur;
import fr.miage.cluedo.joueur.domain.ScorePartie;
import java.util.Set;

/** Cas d'utilisation : noter l'accusation finale face au meilleur score possible, et garder la partie. */
public interface EvaluerScoreEnqueteUseCase {

    /**
     * @throws EnqueteIntrouvableException si l'enquête n'existe pas
     * @throws EnqueteInvalideException    si l'accusation est incomplète, si un indice est inconnu, ou si
     *                                     l'enquête ne permet pas de calculer un score optimal
     */
    ScorePartie evaluerEtEnregistrer(
            long enqueteId, String pseudoJoueur, Set<Long> indicesUtilisesIds, HypotheseJoueur hypotheseFinale);
}
