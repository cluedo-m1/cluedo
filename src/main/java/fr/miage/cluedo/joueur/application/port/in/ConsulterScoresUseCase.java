package fr.miage.cluedo.joueur.application.port.in;

import fr.miage.cluedo.joueur.application.EnqueteIntrouvableException;
import fr.miage.cluedo.joueur.application.ScoreIntrouvableException;
import fr.miage.cluedo.joueur.domain.ScorePartie;
import java.util.List;

/** Cas d'utilisation : relire les parties déjà notées d'une enquête. */
public interface ConsulterScoresUseCase {

    /** Les parties de l'enquête, de la plus récente à la plus ancienne, une page à la fois. */
    List<ScorePartie> lister(long enqueteId, int page, int taille) throws EnqueteIntrouvableException;

    /** @throws ScoreIntrouvableException si ce score n'existe pas pour cette enquête */
    ScorePartie consulter(long enqueteId, long scoreId);
}
