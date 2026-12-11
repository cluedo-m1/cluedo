package fr.miage.cluedo.joueur.adapter.in.web;

import fr.miage.cluedo.joueur.domain.HypotheseJoueur;
import fr.miage.cluedo.joueur.domain.ScorePartie;
import fr.miage.cluedo.joueur.domain.ValeurId;
import fr.miage.cluedo.joueur.domain.VariableId;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * Corps du POST de score.
 *
 * @param pseudoJoueur       nom affiché dans l'historique
 * @param indicesUtilisesIds ids des indices consultés avant d'accuser (liste vide autorisée)
 * @param hypotheseFinale    accusation : variable (code) vers valeur (code), pour toutes les variables
 */
public record ScoreRequete(
        @NotBlank @Size(max = ScorePartie.LONGUEUR_MAX_PSEUDO) String pseudoJoueur,
        @NotNull Set<@NotNull Long> indicesUtilisesIds,
        @NotNull Map<@NotBlank String, @NotBlank String> hypotheseFinale) {

    HypotheseJoueur versHypothese() {
        Map<VariableId, ValeurId> valeursFixees = new LinkedHashMap<>();
        hypotheseFinale.forEach(
                (variable, valeur) -> valeursFixees.put(new VariableId(variable), new ValeurId(valeur)));
        return new HypotheseJoueur(valeursFixees);
    }
}
