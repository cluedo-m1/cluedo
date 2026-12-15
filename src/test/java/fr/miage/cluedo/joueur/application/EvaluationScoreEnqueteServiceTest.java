package fr.miage.cluedo.joueur.application;

import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.A;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.B;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.LIEU;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.SUSPECT;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.X;
import static fr.miage.cluedo.joueur.domain.EnquetesDeTest.Y;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import fr.miage.cluedo.joueur.application.port.out.ScorePartieRepositoryPort;
import fr.miage.cluedo.joueur.application.service.ConsultationScoresService;
import fr.miage.cluedo.joueur.application.service.EvaluationScoreEnqueteService;
import fr.miage.cluedo.joueur.domain.CalculateurScoreOptimalBfs;
import fr.miage.cluedo.joueur.domain.EnqueteFiltrage;
import fr.miage.cluedo.joueur.domain.EnqueteInvalideException;
import fr.miage.cluedo.joueur.domain.EnquetesDeTest;
import fr.miage.cluedo.joueur.domain.HypotheseJoueur;
import fr.miage.cluedo.joueur.domain.ScorePartie;
import fr.miage.cluedo.joueur.domain.SolveurFiltrageBacktracking;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.junit.jupiter.api.Test;

/** Le service avec de faux adaptateurs en mémoire : ni base de données ni Spring. */
class EvaluationScoreEnqueteServiceTest {

    private static final Instant MAINTENANT = Instant.parse("2026-12-08T10:00:00Z");
    private static final HypotheseJoueur BONNE = new HypotheseJoueur(Map.of(SUSPECT, B, LIEU, Y));
    private static final HypotheseJoueur FAUSSE = new HypotheseJoueur(Map.of(SUSPECT, A, LIEU, Y));

    private final FauxScores scores = new FauxScores();

    private EvaluationScoreEnqueteService service(EnqueteFiltrage enquete) {
        SolveurFiltrageBacktracking solveur = new SolveurFiltrageBacktracking();
        return new EvaluationScoreEnqueteService(
                id -> id == 1L ? Optional.of(enquete) : Optional.empty(),
                scores,
                new CalculateurScoreOptimalBfs(solveur),
                solveur,
                Clock.fixed(MAINTENANT, ZoneOffset.UTC));
    }

    private ScorePartie jouer(EnqueteFiltrage enquete, Set<Long> indices, HypotheseJoueur accusation) {
        return service(enquete).evaluerEtEnregistrer(1L, "Nathan", indices, accusation);
    }

    @Test
    void deduction_optimale_vaut_100() {
        ScorePartie score = jouer(EnquetesDeTest.exempleDeLaFiche(), Set.of(1L, 2L), BONNE);

        assertThat(score.resolu()).isTrue();
        assertThat(score.coupDeChance()).isFalse();
        assertThat(score.ecart()).isZero();
        assertThat(score.scorePoints()).isEqualTo(100);
        assertThat(score.meilleurScorePossible()).isEqualTo(2);
        assertThat(score.creeLe()).isEqualTo(MAINTENANT);
        assertThat(scores.enregistres).hasSize(1);
        assertThat(score.id()).isEqualTo(1L);
    }

    @Test
    void deux_indices_en_trop_valent_70() {
        ScorePartie score = jouer(EnquetesDeTest.avecIndices(4), Set.of(1L, 2L, 3L, 4L), BONNE);

        assertThat(score.ecart()).isEqualTo(2);
        assertThat(score.scorePoints()).isEqualTo(70);
    }

    @Test
    void sept_indices_en_trop_ne_donnent_pas_de_score_negatif() {
        ScorePartie score = jouer(
                EnquetesDeTest.avecIndices(12), Set.of(1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L), BONNE);

        assertThat(score.scorePoints()).isZero();
    }

    @Test
    void coup_de_chance_avec_moins_d_indices_que_le_minimum() {
        ScorePartie score = jouer(EnquetesDeTest.exempleDeLaFiche(), Set.of(1L), BONNE);

        assertThat(score.resolu()).isTrue();
        assertThat(score.coupDeChance()).isTrue();
        assertThat(score.ecart()).isEqualTo(-1);
        assertThat(score.scorePoints()).isEqualTo(50);
    }

    @Test
    void coup_de_chance_avec_des_indices_redondants() {
        // 1 et 4 disent la même chose : deux indices cochés, mais le lieu reste inconnu
        ScorePartie score = jouer(EnquetesDeTest.avecIndices(4), Set.of(1L, 4L), BONNE);

        assertThat(score.coupDeChance()).isTrue();
        assertThat(score.scorePoints()).isEqualTo(50);
    }

    @Test
    void accusation_fausse_vaut_0_et_renvoie_quand_meme_le_minimum() {
        ScorePartie score = jouer(EnquetesDeTest.exempleDeLaFiche(), Set.of(1L, 2L), FAUSSE);

        assertThat(score.resolu()).isFalse();
        assertThat(score.coupDeChance()).isFalse();
        assertThat(score.ecart()).isNull();
        assertThat(score.scorePoints()).isZero();
        assertThat(score.meilleurScorePossible()).isEqualTo(2);
    }

    @Test
    void accusation_incomplete_valeur_hors_domaine_ou_indice_inconnu_refuses_sans_enregistrer() {
        EnqueteFiltrage enquete = EnquetesDeTest.exempleDeLaFiche();

        assertThatThrownBy(() -> jouer(enquete, Set.of(1L), new HypotheseJoueur(Map.of(SUSPECT, B))))
                .isInstanceOf(EnqueteInvalideException.class);
        assertThatThrownBy(() -> jouer(enquete, Set.of(1L), new HypotheseJoueur(Map.of(SUSPECT, X, LIEU, Y))))
                .isInstanceOf(EnqueteInvalideException.class);
        assertThatThrownBy(() -> jouer(enquete, Set.of(99L), BONNE))
                .isInstanceOf(EnqueteInvalideException.class);
        assertThat(scores.enregistres).isEmpty();
    }

    @Test
    void enquete_inconnue() {
        EvaluationScoreEnqueteService service = service(EnquetesDeTest.exempleDeLaFiche());

        assertThatThrownBy(() -> service.evaluerEtEnregistrer(9L, "Nathan", Set.of(), BONNE))
                .isInstanceOf(EnqueteIntrouvableException.class);
    }

    @Test
    void historique_d_une_enquete_inconnue_et_score_absent() {
        ConsultationScoresService consultation = new ConsultationScoresService(id -> Optional.empty(), scores);

        assertThatThrownBy(() -> consultation.lister(9L, 0, 20)).isInstanceOf(EnqueteIntrouvableException.class);
        assertThatThrownBy(() -> consultation.consulter(1L, 42L)).isInstanceOf(ScoreIntrouvableException.class);
    }

    private static final class FauxScores implements ScorePartieRepositoryPort {

        private final List<ScorePartie> enregistres = new ArrayList<>();

        @Override
        public ScorePartie enregistrer(ScorePartie s) {
            ScorePartie avecId = new ScorePartie((long) enregistres.size() + 1, s.enqueteId(), s.pseudoJoueur(),
                    s.resolu(), s.coupDeChance(), s.nbIndicesUtilises(), s.meilleurScorePossible(), s.scorePoints(),
                    s.indicesOptimauxIds(), s.etatsExploresBfs(), s.creeLe());
            enregistres.add(avecId);
            return avecId;
        }

        @Override
        public List<ScorePartie> listerParEnquete(long enqueteId, int page, int taille) {
            return enregistres.reversed();
        }

        @Override
        public Optional<ScorePartie> trouver(long enqueteId, long scoreId) {
            return enregistres.stream().filter(s -> s.id() == scoreId && s.enqueteId() == enqueteId).findFirst();
        }
    }
}
