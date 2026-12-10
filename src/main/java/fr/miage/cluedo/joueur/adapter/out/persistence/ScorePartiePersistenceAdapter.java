package fr.miage.cluedo.joueur.adapter.out.persistence;

import fr.miage.cluedo.joueur.application.port.out.ScorePartieRepositoryPort;
import fr.miage.cluedo.joueur.domain.ScorePartie;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/** Adaptateur de sortie : traduit les parties du domaine vers les tables joueur_score_*. */
@Component
class ScorePartiePersistenceAdapter implements ScorePartieRepositoryPort {

    private final ScorePartieJpaRepository scores;

    ScorePartiePersistenceAdapter(ScorePartieJpaRepository scores) {
        this.scores = scores;
    }

    @Override
    @Transactional
    public ScorePartie enregistrer(ScorePartie score) {
        ScorePartieJpa ligne = new ScorePartieJpa(
                score.enqueteId(), score.pseudoJoueur(), score.resolu(), score.coupDeChance(),
                score.nbIndicesUtilises(), score.meilleurScorePossible(), score.scorePoints(),
                score.etatsExploresBfs(), score.creeLe(), score.indicesOptimauxIds());
        return versDomaine(scores.save(ligne));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScorePartie> listerParEnquete(long enqueteId, int page, int taille) {
        return scores.findByEnqueteIdOrderByIdDesc(enqueteId, PageRequest.of(page, taille)).stream()
                .map(ScorePartiePersistenceAdapter::versDomaine)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ScorePartie> trouver(long enqueteId, long scoreId) {
        return scores.findByIdAndEnqueteId(scoreId, enqueteId).map(ScorePartiePersistenceAdapter::versDomaine);
    }

    private static ScorePartie versDomaine(ScorePartieJpa ligne) {
        return new ScorePartie(
                ligne.getId(), ligne.getEnqueteId(), ligne.getPseudoJoueur(), ligne.isResolu(),
                ligne.isCoupDeChance(), ligne.getNbIndicesUtilises(), ligne.getMeilleurScorePossible(),
                ligne.getScorePoints(), ligne.getIndicesOptimauxIds(), ligne.getEtatsExploresBfs(), ligne.getCreeLe());
    }
}
