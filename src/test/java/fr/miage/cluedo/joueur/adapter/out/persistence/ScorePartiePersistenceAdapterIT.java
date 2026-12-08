package fr.miage.cluedo.joueur.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import fr.miage.cluedo.joueur.domain.ScorePartie;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("demo")
@TestPropertySource(properties = "spring.datasource.url=jdbc:h2:mem:score_persistence_it;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DEFAULT_NULL_ORDERING=HIGH")
@Import(ScorePartiePersistenceAdapter.class)
class ScorePartiePersistenceAdapterIT {

    @Autowired
    private ScorePartiePersistenceAdapter adapter;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void aller_retour_conserve_tous_les_champs_et_l_ordre_des_indices() {
        ScorePartie enregistre = adapter.enregistrer(partie("Nathan"));

        ScorePartie relu = adapter.trouver(2L, enregistre.id()).orElseThrow();

        assertThat(relu).isEqualTo(enregistre);
        assertThat(relu.indicesOptimauxIds()).containsExactly(10L, 11L, 12L, 13L);
        assertThat(relu.ecart()).isEqualTo(1);
    }

    @Test
    void liste_de_la_plus_recente_a_la_plus_ancienne_et_paginee() {
        adapter.enregistrer(partie("premier"));
        adapter.enregistrer(partie("second"));

        assertThat(adapter.listerParEnquete(2L, 0, 20))
                .extracting(ScorePartie::pseudoJoueur).containsExactly("second", "premier");
        assertThat(adapter.listerParEnquete(2L, 1, 1))
                .extracting(ScorePartie::pseudoJoueur).containsExactly("premier");
        assertThat(adapter.listerParEnquete(1L, 0, 20)).isEmpty();
    }

    @Test
    void un_score_d_une_autre_enquete_n_est_pas_trouve() {
        ScorePartie enregistre = adapter.enregistrer(partie("Nathan"));

        assertThat(adapter.trouver(1L, enregistre.id())).isEmpty();
    }

    @Test
    void la_base_refuse_un_score_hors_bornes_et_un_coup_de_chance_non_resolu() {
        String insertion = "INSERT INTO joueur_score_partie (enquete_id, pseudo_joueur, resolu, coup_de_chance, "
                + "nb_indices_utilises, meilleur_score_possible, score_points, etats_explores_bfs, cree_le) "
                + "VALUES (2, 'x', ?, ?, 1, 1, ?, 1, CURRENT_TIMESTAMP)";

        assertThatThrownBy(() -> jdbc.update(insertion, true, false, 101))
                .isInstanceOf(DataIntegrityViolationException.class);
        assertThatThrownBy(() -> jdbc.update(insertion, false, true, 50))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void supprimer_l_enquete_supprime_ses_scores_en_cascade() {
        adapter.enregistrer(partie("Nathan"));
        adapter.listerParEnquete(2L, 0, 1); // force l'écriture avant le DELETE SQL

        jdbc.update("DELETE FROM joueur_enquete WHERE id = 2");

        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM joueur_score_partie", Integer.class)).isZero();
        assertThat(jdbc.queryForObject("SELECT COUNT(*) FROM joueur_score_indice_optimal", Integer.class)).isZero();
    }

    private static ScorePartie partie(String pseudo) {
        return new ScorePartie(null, 2L, pseudo, true, false, 5, 4, 85, List.of(10L, 11L, 12L, 13L), 163,
                Instant.parse("2026-12-08T10:00:00Z"));
    }
}
