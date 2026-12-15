package fr.miage.cluedo.joueur.adapter.in.web;

import fr.miage.cluedo.joueur.domain.ScorePartie;
import java.time.Instant;
import java.util.List;

/** Une partie notée telle que le front l'affiche ; {@code ecart} vaut null si l'accusation est fausse. */
public record ScoreReponse(
        long id,
        long enqueteId,
        String pseudoJoueur,
        boolean resolu,
        boolean coupDeChance,
        int nbIndicesUtilises,
        int meilleurScorePossible,
        Integer ecart,
        int scorePoints,
        List<Long> indicesOptimauxIds,
        long etatsExploresBfs,
        Instant creeLe) {

    static ScoreReponse depuis(ScorePartie score) {
        return new ScoreReponse(
                score.id(), score.enqueteId(), score.pseudoJoueur(), score.resolu(), score.coupDeChance(),
                score.nbIndicesUtilises(), score.meilleurScorePossible(), score.ecart(), score.scorePoints(),
                score.indicesOptimauxIds(), score.etatsExploresBfs(), score.creeLe());
    }
}
