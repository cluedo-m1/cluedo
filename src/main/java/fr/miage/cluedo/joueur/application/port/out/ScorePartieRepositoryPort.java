package fr.miage.cluedo.joueur.application.port.out;

import fr.miage.cluedo.joueur.domain.ScorePartie;
import java.util.List;
import java.util.Optional;

/** Conservation des parties notées. */
public interface ScorePartieRepositoryPort {

    /** @return la partie enregistrée, avec son identifiant */
    ScorePartie enregistrer(ScorePartie score);

    /** De la plus récente à la plus ancienne. */
    List<ScorePartie> listerParEnquete(long enqueteId, int page, int taille);

    Optional<ScorePartie> trouver(long enqueteId, long scoreId);
}
