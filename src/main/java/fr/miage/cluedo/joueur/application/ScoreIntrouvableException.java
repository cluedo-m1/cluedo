package fr.miage.cluedo.joueur.application;

/** Aucun score de cette enquête ne porte cet identifiant (l'adaptateur web la traduira en 404). */
public class ScoreIntrouvableException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ScoreIntrouvableException(long enqueteId, long scoreId) {
        super("Score " + scoreId + " introuvable pour l'enquête " + enqueteId);
    }
}
