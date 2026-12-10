package fr.miage.cluedo.joueur.domain;

import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.A;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.LIEU;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.SUSPECT;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.X;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.Y;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.enquete;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.est;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.indice;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.nEstPas;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.LongStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class CalculateurScoreOptimalBfsTest {

    private final CalculateurScoreOptimalBfs calculateur =
            new CalculateurScoreOptimalBfs(new SolveurFiltrageBacktracking());

    @Test
    void exemple_de_la_fiche_minimum_2_trouve_apres_5_etats() {
        ResultatOptimal resultat = calculateur.calculer(EnquetesDeTest.exempleDeLaFiche());

        assertThat(resultat.meilleurScorePossible()).isEqualTo(2);
        assertThat(resultat.indicesOptimauxIds()).containsExactly(1L, 2L);
        assertThat(resultat.etatsExploresBfs()).isEqualTo(5);
    }

    @Test
    void un_seul_indice_suffit() {
        // le premier indice n'élimine rien, le second suffit seul
        EnqueteFiltrage lieuSeul = new EnqueteFiltrage(2L, "Lieu à trouver",
                List.of(new VariableEnquete(LIEU, List.of(X, Y))),
                List.of(indice(1, est(LIEU, X), est(LIEU, Y)), indice(2, est(LIEU, Y))));

        ResultatOptimal resultat = calculateur.calculer(lieuSeul);

        assertThat(resultat.meilleurScorePossible()).isEqualTo(1);
        assertThat(resultat.indicesOptimauxIds()).containsExactly(2L);
    }

    @Test
    void tous_les_indices_sont_necessaires() {
        EnqueteFiltrage enquete = enquete(indice(1, nEstPas(SUSPECT, A)), indice(2, nEstPas(LIEU, X)));

        ResultatOptimal resultat = calculateur.calculer(enquete);

        assertThat(resultat.meilleurScorePossible()).isEqualTo(2);
        assertThat(resultat.etatsExploresBfs()).isEqualTo(4); // les 2^2 sous-ensembles
    }

    @Test
    void enquete_deja_resolue_sans_indice_vaut_zero() {
        EnqueteFiltrage enquete = new EnqueteFiltrage(3L, "Un seul scénario",
                List.of(new VariableEnquete(LIEU, List.of(X))), List.of());

        ResultatOptimal resultat = calculateur.calculer(enquete);

        assertThat(resultat.meilleurScorePossible()).isZero();
        assertThat(resultat.etatsExploresBfs()).isEqualTo(1);
    }

    @Test
    void solution_non_unique_refusee_au_pre_controle() {
        EnqueteFiltrage enquete = enquete(
                indice(1, nEstPas(SUSPECT, A)), indice(3, nEstPas(SUSPECT, A), nEstPas(LIEU, X)));

        assertThatThrownBy(() -> calculateur.calculer(enquete))
                .isInstanceOf(EnqueteInvalideException.class)
                .hasMessageContaining("total=2");
    }

    @Test
    void plus_de_12_indices_refuses() {
        assertThatThrownBy(() -> calculateur.calculer(EnquetesDeTest.avecIndices(13)))
                .isInstanceOf(EnqueteInvalideException.class)
                .hasMessageContaining("reçu=13");
    }

    @Test
    void douze_indices_acceptes() {
        assertThat(calculateur.calculer(EnquetesDeTest.avecIndices(12)).meilleurScorePossible()).isEqualTo(2);
    }

    /** Propriété : le BFS donne le même minimum qu'une recherche exhaustive indépendante du domaine. */
    @ParameterizedTest(name = "graine {0}")
    @MethodSource("graines")
    void meme_minimum_que_la_recherche_exhaustive(long graine) {
        EnqueteFiltrage enquete = enqueteAleatoireResoluble(new Random(graine));
        int m = enquete.indices().size();

        ResultatOptimal resultat = calculateur.calculer(enquete);

        int minimumExhaustif = Integer.MAX_VALUE;
        for (int masque = 0; masque < (1 << m); masque++) {
            if (compterExhaustivement(enquete, masque) == 1) {
                minimumExhaustif = Math.min(minimumExhaustif, Integer.bitCount(masque));
            }
        }
        assertThat(resultat.meilleurScorePossible()).isEqualTo(minimumExhaustif);
        assertThat(resultat.etatsExploresBfs()).isBetween(1L, 1L << m);
        // l'ensemble renvoyé suffit réellement
        int masqueRenvoye = 0;
        for (int i = 0; i < m; i++) {
            if (resultat.indicesOptimauxIds().contains(enquete.indices().get(i).id())) {
                masqueRenvoye |= 1 << i;
            }
        }
        assertThat(compterExhaustivement(enquete, masqueRenvoye)).isEqualTo(1);
    }

    static LongStream graines() {
        return LongStream.rangeClosed(1, 30);
    }

    /** 3 variables, au plus 6 indices, tous vrais pour un scénario caché ; on retire jusqu'à l'unicité. */
    private static EnqueteFiltrage enqueteAleatoireResoluble(Random alea) {
        while (true) {
            List<VariableEnquete> variables = new ArrayList<>();
            Map<VariableId, ValeurId> solution = new HashMap<>();
            for (int v = 0; v < 3; v++) {
                VariableId id = new VariableId("V" + v);
                List<ValeurId> domaine = new ArrayList<>();
                int taille = 2 + alea.nextInt(2);
                for (int d = 0; d < taille; d++) {
                    domaine.add(new ValeurId("d" + d));
                }
                variables.add(new VariableEnquete(id, domaine));
                solution.put(id, domaine.get(alea.nextInt(taille)));
            }
            List<IndiceEnquete> indices = new ArrayList<>();
            while (indices.size() < 6) {
                List<Litteral> litteraux = new ArrayList<>();
                int arite = 1 + alea.nextInt(2);
                for (int l = 0; l < arite; l++) {
                    VariableEnquete variable = variables.get(alea.nextInt(variables.size()));
                    ValeurId valeur = variable.domaine().get(alea.nextInt(variable.domaine().size()));
                    litteraux.add(new Litteral(variable.id(), valeur, alea.nextBoolean()));
                }
                if (litteraux.stream().anyMatch(l -> l.estVrai(solution.get(l.variable())))) {
                    indices.add(indice(indices.size() + 1L, litteraux.toArray(Litteral[]::new)));
                }
            }
            EnqueteFiltrage candidate = new EnqueteFiltrage(1L, "Aléatoire", variables, indices);
            if (compterExhaustivement(candidate, (1 << indices.size()) - 1) == 1) {
                return candidate;
            }
        }
    }

    private static long compterExhaustivement(EnqueteFiltrage enquete, int masque) {
        List<Map<VariableId, ValeurId>> scenarios = new ArrayList<>();
        scenarios.add(new HashMap<>());
        for (VariableEnquete variable : enquete.variables()) {
            List<Map<VariableId, ValeurId>> suivants = new ArrayList<>();
            for (Map<VariableId, ValeurId> partiel : scenarios) {
                for (ValeurId valeur : variable.domaine()) {
                    Map<VariableId, ValeurId> etendu = new HashMap<>(partiel);
                    etendu.put(variable.id(), valeur);
                    suivants.add(etendu);
                }
            }
            scenarios = suivants;
        }
        return scenarios.stream()
                .filter(scenario -> {
                    for (int i = 0; i < enquete.indices().size(); i++) {
                        boolean choisi = (masque & (1 << i)) != 0;
                        if (choisi && enquete.indices().get(i).contrainte().litteraux().stream()
                                .noneMatch(l -> l.estVrai(scenario.get(l.variable())))) {
                            return false;
                        }
                    }
                    return true;
                })
                .count();
    }
}
