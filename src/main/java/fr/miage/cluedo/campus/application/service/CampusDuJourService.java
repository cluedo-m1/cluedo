
package fr.miage.cluedo.campus.application.service;

import fr.miage.cluedo.campus.application.port.in.CampusDuJourUseCase;
import fr.miage.cluedo.campus.application.port.in.ResultatVerification;
import fr.miage.cluedo.campus.domain.algo.Dijkstra;
import fr.miage.cluedo.campus.domain.exception.BatimentInconnuException;
import fr.miage.cluedo.campus.domain.generation.CampusGenere;
import fr.miage.cluedo.campus.domain.generation.GenerateurCampus;
import fr.miage.cluedo.campus.domain.generation.NiveauCampus;
import fr.miage.cluedo.campus.domain.model.Batiment;
import fr.miage.cluedo.campus.domain.model.Graphe;

import java.time.LocalDate;
import java.util.OptionalInt;

public class CampusDuJourService implements CampusDuJourUseCase {

    @Override
    public CampusGenere campusDuJour(NiveauCampus niveau, LocalDate date) {
        return GenerateurCampus.generer(niveau, date);
    }

    @Override
    public ResultatVerification verifier(NiveauCampus niveau, LocalDate date,
                                         String codeDepart, String codeArrivee, int tempsEcoule) {

        if (tempsEcoule < 0) {
            throw new IllegalArgumentException("Le temps écoulé ne peut pas être négatif");
        }

        CampusGenere campus = campusDuJour(niveau, date);

        Batiment depart = campus.batiments().stream()
                .filter(b -> b.code().equals(codeDepart))
                .findFirst()
                .orElseThrow(() -> new BatimentInconnuException(codeDepart));

        Batiment arrivee = campus.batiments().stream()
                .filter(b -> b.code().equals(codeArrivee))
                .findFirst()
                .orElseThrow(() -> new BatimentInconnuException(codeArrivee));

        Graphe graphe = new Graphe(campus.connexions());

        OptionalInt dureeMinimale =
                Dijkstra.dureeMinimale(graphe, depart, arrivee);

        boolean possible = dureeMinimale.isPresent()
                && dureeMinimale.getAsInt() <= tempsEcoule;

        return new ResultatVerification(possible, dureeMinimale);
    }
}
