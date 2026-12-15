package fr.miage.cluedo.campus.adapter.in.web;

import fr.miage.cluedo.campus.application.port.in.CampusDuJourUseCase;
import fr.miage.cluedo.campus.application.port.in.ResultatVerification;
import fr.miage.cluedo.campus.domain.generation.NiveauCampus;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;

import java.time.LocalDate;
import java.time.ZoneId;

@RestController
@RequestMapping("/api/v1/campus/du-jour")
class CampusDuJourController {

    /** Le « jour » est celui de Paris, quel que soit le fuseau du serveur. */
    private static final ZoneId PARIS = ZoneId.of("Europe/Paris");

    private final CampusDuJourUseCase campusDuJour;

    CampusDuJourController(CampusDuJourUseCase campusDuJour) {
        this.campusDuJour = campusDuJour;
    }

    /** Exemple : GET /api/v1/campus/du-jour?niveau=FACILE (date facultative, aujourd'hui par défaut) */
    @Operation(summary = "Campus du jour du niveau demandé (même campus pour tous les joueurs à une date donnée)")
    @GetMapping
    CampusDuJourReponse campus(@RequestParam NiveauCampus niveau,
                               @RequestParam(required = false)
                               @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        LocalDate jour = (date != null) ? date : LocalDate.now(PARIS);
        return CampusDuJourReponse.depuis(campusDuJour.campusDuJour(niveau, jour));
    }

    /** Exemple : GET /api/v1/campus/du-jour/trajets/verification?niveau=FACILE&depart=B01&arrivee=B04&duree=10 */
    @Operation(summary = "Vérifier si un trajet est possible sur le campus du jour")
    @GetMapping("/trajets/verification")
    VerificationTrajetReponse verifier(@RequestParam NiveauCampus niveau,
                                       @RequestParam(required = false)
                                       @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                                       @RequestParam String depart,
                                       @RequestParam String arrivee,
                                       @RequestParam int duree) {
        LocalDate jour = (date != null) ? date : LocalDate.now(PARIS);
        ResultatVerification r = campusDuJour.verifier(niveau, jour, depart, arrivee, duree);
        return VerificationTrajetReponse.depuis(depart, arrivee, duree, r);
    }
}