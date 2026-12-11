package fr.miage.cluedo.campus.application.port.in;

import fr.miage.cluedo.campus.domain.generation.CampusGenere;
import fr.miage.cluedo.campus.domain.generation.NiveauCampus;

import java.time.LocalDate;

/** Port d'entrée : le campus du jour, et la vérification d'un trajet sur ce campus. */
public interface CampusDuJourUseCase {

    CampusGenere campusDuJour(NiveauCampus niveau, LocalDate date);

    ResultatVerification verifier(NiveauCampus niveau, LocalDate date,
                                  String codeDepart, String codeArrivee, int tempsEcoule);
}