package fr.miage.cluedo.solveur.domain.model;

import java.util.List;
import java.util.Objects;

/**
 * Résultat de l'évaluation : profondeur de la preuve, niveau, et la liste des
 * étapes
 * (réutilisée en v1.0.0 pour l'explication pas à pas).
 *
 * @param hypothesesNecessaires true si la propagation seule ne conclut pas et
 *                              qu'il a fallu
 *                              essayer des hypothèses (retour arrière) ; le
 *                              niveau est alors DIFFICILE
 *                              Ces différents commentaires m'ont permis de
 *                              mieux comprendre les paramètres que l'IA m'a
 *                              fournit et pouvoir remplir les différents TODO
 *                              associés a cette classe
 */
public record EvaluationDifficulte(int profondeur, NiveauDifficulte niveau,
        boolean hypothesesNecessaires, List<EtapePreuve> etapes) {

    public EvaluationDifficulte {
        Objects.requireNonNull(niveau, "Attention : Le niveau de difficulté ne peut pas être null");
        Objects.requireNonNull(etapes, "Attention : La liste des étapes ne peut pas être null");
        if (profondeur < 0) {
            throw new IllegalArgumentException("la profondeur ne peut pas être négative");
        }
        etapes = List.copyOf(etapes);
    }
}