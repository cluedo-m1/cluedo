package fr.miage.cluedo.joueur.domain;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * Parcours en largeur des sous-ensembles d'indices, par taille croissante.
 * Algorithme décrit dans doc/features/v0.2.0-F4-score-optimal.md, section 2.
 */
public final class CalculateurScoreOptimalBfs {

    /** Au-delà, les 2^m sous-ensembles ne tiennent plus dans le temps d'une requête HTTP. */
    public static final int MAX_INDICES_BFS = 12;

    private final SolveurFiltrageBacktracking solveur;

    public CalculateurScoreOptimalBfs(SolveurFiltrageBacktracking solveur) {
        this.solveur = solveur;
    }

    /**
     * @throws EnqueteInvalideException si l'enquête a plus de {@value #MAX_INDICES_BFS} indices, ou si la
     *                                  totalité de ses indices ne laisse pas exactement un scénario
     */
    public ResultatOptimal calculer(EnqueteFiltrage enquete) {
        List<IndiceEnquete> indices = enquete.indices();
        verifierResoluble(enquete, indices);

        Queue<Etat> file = new ArrayDeque<>();
        file.add(new Etat(0, -1));
        int etatsExplores = 0;

        while (!file.isEmpty()) {
            Etat courant = file.poll();
            etatsExplores++;

            List<IndiceEnquete> choisis = selectionner(indices, courant.masque());
            if (compterScenarios(enquete, choisis) == 1) {
                List<Long> ids = choisis.stream().map(IndiceEnquete::id).toList();
                return new ResultatOptimal(choisis.size(), ids, etatsExplores);
            }

            for (int j = courant.dernierIndex() + 1; j < indices.size(); j++) {
                file.add(new Etat(courant.masque() | (1 << j), j));
            }
        }

        throw new IllegalStateException("Impossible : l'enquête complète est résoluble, mais aucun sous-ensemble ne l'est");
    }

    private void verifierResoluble(EnqueteFiltrage enquete, List<IndiceEnquete> indices) {
        if (indices.size() > MAX_INDICES_BFS) {
            throw new EnqueteInvalideException("Trop d'indices pour le calcul exact du score optimal (max="
                    + MAX_INDICES_BFS + ", reçu=" + indices.size() + ")");
        }
        long total = compterScenarios(enquete, indices);
        if (total != 1) {
            throw new EnqueteInvalideException("L'enquête complète n'a pas une solution unique (total=" + total + ")");
        }
    }

    private long compterScenarios(EnqueteFiltrage enquete, List<IndiceEnquete> indices) {
        List<ContrainteLogique> clauses = indices.stream().map(IndiceEnquete::contrainte).toList();
        return solveur.filtrer(enquete, clauses, HypotheseJoueur.aucune()).totalScenariosCompatibles();
    }

    private static List<IndiceEnquete> selectionner(List<IndiceEnquete> indices, int masque) {
        List<IndiceEnquete> choisis = new ArrayList<>(Integer.bitCount(masque));
        for (int i = 0; i < indices.size(); i++) {
            if ((masque & (1 << i)) != 0) {
                choisis.add(indices.get(i));
            }
        }
        return choisis;
    }

    /** Un sous-ensemble en attente : ses indices (un bit par position) et la plus grande position ajoutée. */
    private record Etat(int masque, int dernierIndex) {
    }
}
