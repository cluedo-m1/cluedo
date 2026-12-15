package fr.miage.cluedo.joueur.domain;

import java.util.List;

/**
 * Plus petit ensemble d'indices qui laisse un seul scénario.
 *
 * @param meilleurScorePossible taille de cet ensemble (k*)
 * @param indicesOptimauxIds    les indices qui le composent, dans l'ordre de l'enquête
 * @param etatsExploresBfs      nombre de sous-ensembles évalués avant de trouver (mesure de l'arrêt anticipé)
 */
public record ResultatOptimal(int meilleurScorePossible, List<Long> indicesOptimauxIds, long etatsExploresBfs) {

    public ResultatOptimal {
        indicesOptimauxIds = indicesOptimauxIds == null ? List.of() : List.copyOf(indicesOptimauxIds);
        if (meilleurScorePossible != indicesOptimauxIds.size()) {
            throw new EnqueteInvalideException("Le meilleur score doit être le nombre d'indices optimaux");
        }
        if (etatsExploresBfs < 1) {
            throw new EnqueteInvalideException("Le parcours évalue au moins l'ensemble vide");
        }
    }
}
