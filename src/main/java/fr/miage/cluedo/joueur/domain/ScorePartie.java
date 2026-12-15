package fr.miage.cluedo.joueur.domain;

import java.time.Instant;
import java.util.List;

/**
 * Une accusation finale notée. Les règles de notation sont décrites dans la fiche, section 3.
 *
 * @param id            null tant que la partie n'est pas enregistrée
 * @param coupDeChance  bonne accusation alors que les indices utilisés laissaient plusieurs scénarios
 */
public record ScorePartie(
        Long id,
        long enqueteId,
        String pseudoJoueur,
        boolean resolu,
        boolean coupDeChance,
        int nbIndicesUtilises,
        int meilleurScorePossible,
        int scorePoints,
        List<Long> indicesOptimauxIds,
        long etatsExploresBfs,
        Instant creeLe) {

    public static final int LONGUEUR_MAX_PSEUDO = 50;

    private static final int POINTS_MAX = 100;
    private static final int PENALITE_PAR_INDICE_EN_TROP = 15;
    private static final int POINTS_COUP_DE_CHANCE = 50;

    public ScorePartie {
        if (pseudoJoueur == null || pseudoJoueur.isBlank() || pseudoJoueur.length() > LONGUEUR_MAX_PSEUDO) {
            throw new EnqueteInvalideException(
                    "Le pseudo est obligatoire et limité à " + LONGUEUR_MAX_PSEUDO + " caractères");
        }
        if (coupDeChance && !resolu) {
            throw new EnqueteInvalideException("Un coup de chance suppose une enquête résolue");
        }
        indicesOptimauxIds = indicesOptimauxIds == null ? List.of() : List.copyOf(indicesOptimauxIds);
    }

    /** Note une accusation : fausse = 0, coup de chance = 50, déduite = 100 moins 15 par indice en trop. */
    public static ScorePartie noter(
            long enqueteId,
            String pseudoJoueur,
            int nbIndicesUtilises,
            boolean resolu,
            boolean indicesSuffisants,
            ResultatOptimal optimal,
            Instant creeLe) {
        boolean coupDeChance = resolu && !indicesSuffisants;
        int points = calculerPoints(resolu, coupDeChance, nbIndicesUtilises - optimal.meilleurScorePossible());
        return new ScorePartie(null, enqueteId, pseudoJoueur, resolu, coupDeChance, nbIndicesUtilises,
                optimal.meilleurScorePossible(), points, optimal.indicesOptimauxIds(), optimal.etatsExploresBfs(),
                creeLe);
    }

    /** Indices en trop par rapport au minimum ; null si l'accusation est fausse (aucune comparaison). */
    public Integer ecart() {
        return resolu ? Integer.valueOf(nbIndicesUtilises - meilleurScorePossible) : null;
    }

    private static int calculerPoints(boolean resolu, boolean coupDeChance, int ecart) {
        if (!resolu) {
            return 0;
        }
        if (coupDeChance) {
            return POINTS_COUP_DE_CHANCE;
        }
        return Math.max(0, POINTS_MAX - PENALITE_PAR_INDICE_EN_TROP * Math.max(0, ecart));
    }
}
