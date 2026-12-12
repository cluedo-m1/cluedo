package fr.miage.cluedo.campus.adapter.in.web;

import fr.miage.cluedo.campus.domain.generation.CampusGenere;

import java.time.LocalDate;
import java.util.List;

/** Le campus du jour en JSON : la liste des bâtiments (pour l'écran) et les liaisons avec leur durée. */
public record CampusDuJourReponse(String niveau, LocalDate date,
                                  List<BatimentDto> batiments, List<ConnexionDto> connexions) {

    public record BatimentDto(String code, String nom) { }

    public record ConnexionDto(String depart, String arrivee, int duree) { }

    static CampusDuJourReponse depuis(CampusGenere c) {
        return new CampusDuJourReponse(
                c.niveau().name(),
                c.date(),
                c.batiments().stream().map(b -> new BatimentDto(b.code(), b.nom())).toList(),
                c.connexions().stream()
                        .map(x -> new ConnexionDto(x.depart().code(), x.arrivee().code(), x.duree()))
                        .toList());
    }
}