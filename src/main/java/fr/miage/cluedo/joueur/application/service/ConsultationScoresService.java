package fr.miage.cluedo.joueur.application.service;

import fr.miage.cluedo.joueur.application.EnqueteIntrouvableException;
import fr.miage.cluedo.joueur.application.ScoreIntrouvableException;
import fr.miage.cluedo.joueur.application.port.in.ConsulterScoresUseCase;
import fr.miage.cluedo.joueur.application.port.out.EnqueteRepositoryPort;
import fr.miage.cluedo.joueur.application.port.out.ScorePartieRepositoryPort;
import fr.miage.cluedo.joueur.domain.ScorePartie;
import java.util.List;

public class ConsultationScoresService implements ConsulterScoresUseCase {

    private final EnqueteRepositoryPort enquetes;
    private final ScorePartieRepositoryPort scores;

    public ConsultationScoresService(EnqueteRepositoryPort enquetes, ScorePartieRepositoryPort scores) {
        this.enquetes = enquetes;
        this.scores = scores;
    }

    @Override
    public List<ScorePartie> lister(long enqueteId, int page, int taille) {
        // Sans ce contrôle, une enquête inconnue répondrait « 200, liste vide » au lieu de 404
        if (enquetes.trouverParId(enqueteId).isEmpty()) {
            throw new EnqueteIntrouvableException(enqueteId);
        }
        return scores.listerParEnquete(enqueteId, page, taille);
    }

    @Override
    public ScorePartie consulter(long enqueteId, long scoreId) {
        return scores.trouver(enqueteId, scoreId)
                .orElseThrow(() -> new ScoreIntrouvableException(enqueteId, scoreId));
    }
}
