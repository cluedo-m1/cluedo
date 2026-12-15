package fr.miage.cluedo.joueur.adapter.out.persistence;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.annotations.BatchSize;

/** Ligne de joueur_score_partie. Simple support de persistance : aucune règle métier ici. */
@Entity
@Table(name = "joueur_score_partie")
class ScorePartieJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "enquete_id", nullable = false)
    private long enqueteId;

    @Column(name = "pseudo_joueur", nullable = false)
    private String pseudoJoueur;

    @Column(nullable = false)
    private boolean resolu;

    @Column(name = "coup_de_chance", nullable = false)
    private boolean coupDeChance;

    @Column(name = "nb_indices_utilises", nullable = false)
    private int nbIndicesUtilises;

    @Column(name = "meilleur_score_possible", nullable = false)
    private int meilleurScorePossible;

    @Column(name = "score_points", nullable = false)
    private int scorePoints;

    @Column(name = "etats_explores_bfs", nullable = false)
    private long etatsExploresBfs;

    @Column(name = "cree_le", nullable = false)
    private Instant creeLe;

    // @BatchSize : l'historique charge les indices de toute une page en une requête (pas de N+1)
    @ElementCollection
    @CollectionTable(name = "joueur_score_indice_optimal", joinColumns = @JoinColumn(name = "score_id"))
    @OrderColumn(name = "ordre")
    @Column(name = "indice_id", nullable = false)
    @BatchSize(size = 100)
    private List<Long> indicesOptimauxIds = new ArrayList<>();

    protected ScorePartieJpa() {
        // requis par JPA
    }

    ScorePartieJpa(long enqueteId, String pseudoJoueur, boolean resolu, boolean coupDeChance, int nbIndicesUtilises,
            int meilleurScorePossible, int scorePoints, long etatsExploresBfs, Instant creeLe,
            List<Long> indicesOptimauxIds) {
        this.enqueteId = enqueteId;
        this.pseudoJoueur = pseudoJoueur;
        this.resolu = resolu;
        this.coupDeChance = coupDeChance;
        this.nbIndicesUtilises = nbIndicesUtilises;
        this.meilleurScorePossible = meilleurScorePossible;
        this.scorePoints = scorePoints;
        this.etatsExploresBfs = etatsExploresBfs;
        this.creeLe = creeLe;
        this.indicesOptimauxIds = new ArrayList<>(indicesOptimauxIds);
    }

    Long getId() {
        return id;
    }

    long getEnqueteId() {
        return enqueteId;
    }

    String getPseudoJoueur() {
        return pseudoJoueur;
    }

    boolean isResolu() {
        return resolu;
    }

    boolean isCoupDeChance() {
        return coupDeChance;
    }

    int getNbIndicesUtilises() {
        return nbIndicesUtilises;
    }

    int getMeilleurScorePossible() {
        return meilleurScorePossible;
    }

    int getScorePoints() {
        return scorePoints;
    }

    long getEtatsExploresBfs() {
        return etatsExploresBfs;
    }

    Instant getCreeLe() {
        return creeLe;
    }

    List<Long> getIndicesOptimauxIds() {
        return indicesOptimauxIds;
    }
}
