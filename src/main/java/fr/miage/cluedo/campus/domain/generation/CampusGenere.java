package fr.miage.cluedo.campus.domain.generation;

import fr.miage.cluedo.campus.domain.model.Batiment;
import fr.miage.cluedo.campus.domain.model.Connexion;

import java.time.LocalDate;
import java.util.List;

public record CampusGenere(NiveauCampus niveau, LocalDate date,
                           List<Batiment> batiments, List<Connexion> connexions) {

    public CampusGenere {
        batiments = List.copyOf(batiments);
        connexions = List.copyOf(connexions);
    }
}