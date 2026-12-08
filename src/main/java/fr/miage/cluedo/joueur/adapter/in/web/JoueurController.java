package fr.miage.cluedo.joueur.adapter.in.web;

import fr.miage.cluedo.joueur.application.port.in.ConsulterEnqueteUseCase;
import fr.miage.cluedo.joueur.application.port.in.ConsulterScoresUseCase;
import fr.miage.cluedo.joueur.application.port.in.EvaluerScoreEnqueteUseCase;
import fr.miage.cluedo.joueur.application.port.in.FiltrerHypothesesUseCase;
import fr.miage.cluedo.joueur.domain.ScorePartie;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** API du module « joueur » : consulter une enquête, filtrer les scénarios et noter l'accusation finale. */
@RestController
@RequestMapping(JoueurController.CHEMIN)
public class JoueurController {

    static final String CHEMIN = "/api/v1/joueur/enquetes";
    private static final int TAILLE_PAGE_MAX = 100;

    private final ConsulterEnqueteUseCase consulterEnquete;
    private final FiltrerHypothesesUseCase filtrerHypotheses;
    private final EvaluerScoreEnqueteUseCase evaluerScore;
    private final ConsulterScoresUseCase consulterScores;

    public JoueurController(
            ConsulterEnqueteUseCase consulterEnquete,
            FiltrerHypothesesUseCase filtrerHypotheses,
            EvaluerScoreEnqueteUseCase evaluerScore,
            ConsulterScoresUseCase consulterScores) {
        this.consulterEnquete = consulterEnquete;
        this.filtrerHypotheses = filtrerHypotheses;
        this.evaluerScore = evaluerScore;
        this.consulterScores = consulterScores;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une enquête : variables, domaines de valeurs et indices disponibles")
    public EnqueteDto consulter(@PathVariable long id) {
        return EnqueteDto.depuis(consulterEnquete.consulter(id));
    }

    /**
     * Pas de persistance : le calcul est refait à chaque appel, donc 200 (et non 201). L'URL désigne la
     * ressource « filtrages » de l'enquête.
     */
    @PostMapping("/{id}/filtrages")
    @Operation(summary = "Dénombrer les scénarios compatibles avec les indices actifs et l'hypothèse du joueur")
    public FiltrageReponse filtrer(@PathVariable long id, @Valid @RequestBody FiltrageRequete requete) {
        return FiltrageReponse.depuis(
                filtrerHypotheses.filtrer(id, requete.indicesActifsIds(), requete.versHypothese()));
    }

    @PostMapping("/{id}/scores")
    @Operation(summary = "Soumettre l'accusation finale et la comparer au meilleur score possible")
    @ApiResponse(responseCode = "201", description = "Partie notée et enregistrée")
    @ApiResponse(responseCode = "400", description = "Accusation incomplète, indice inconnu ou enquête non notable")
    @ApiResponse(responseCode = "404", description = "Enquête inconnue")
    public ResponseEntity<ScoreReponse> noter(@PathVariable long id, @Valid @RequestBody ScoreRequete requete) {
        ScorePartie score = evaluerScore.evaluerEtEnregistrer(
                id, requete.pseudoJoueur().strip(), requete.indicesUtilisesIds(), requete.versHypothese());
        URI emplacement = URI.create(CHEMIN + "/" + id + "/scores/" + score.id());
        return ResponseEntity.created(emplacement).body(ScoreReponse.depuis(score));
    }

    @GetMapping("/{id}/scores")
    @Operation(summary = "Historique des parties notées sur l'enquête, de la plus récente à la plus ancienne")
    public List<ScoreReponse> listerScores(
            @PathVariable long id,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(TAILLE_PAGE_MAX) int taille) {
        return consulterScores.lister(id, page, taille).stream().map(ScoreReponse::depuis).toList();
    }

    @GetMapping("/{id}/scores/{scoreId}")
    @Operation(summary = "Consulter une partie notée")
    public ScoreReponse consulterScore(@PathVariable long id, @PathVariable long scoreId) {
        return ScoreReponse.depuis(consulterScores.consulter(id, scoreId));
    }
}
