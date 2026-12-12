package fr.miage.cluedo.solveur.adapter.in.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.miage.cluedo.solveur.application.port.in.EvaluerDifficulteUseCase;
import fr.miage.cluedo.solveur.domain.exception.EnqueteInvalideException;
import fr.miage.cluedo.solveur.domain.model.EtapePreuve;
import fr.miage.cluedo.solveur.domain.model.EvaluationDifficulte;
import fr.miage.cluedo.solveur.domain.model.Exclusion;
import fr.miage.cluedo.solveur.domain.model.Implication;
import fr.miage.cluedo.solveur.domain.model.Indice;

@RestController
@RequestMapping("/api/v1/deduction")
public class DifficulteController {

    private final EvaluerDifficulteUseCase useCase;

    public DifficulteController(EvaluerDifficulteUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/difficulte")
    public DifficulteResponse evaluer(@RequestBody EnqueteRequest requete) {

        // TODO 1 : convertir les DTO en objets du domaine
        List<Indice> indices = new ArrayList<>();

        for (IndiceDto dto : requete.indices()) {
            if ("EXCLUSION".equals(dto.type())) {
                indices.add(new Exclusion(dto.variable(), dto.valeur()));

            } else if ("IMPLICATION".equals(dto.type())) {
                indices.add(new Implication(
                        dto.variableX(),
                        dto.valeurX(),
                        dto.variableY(),
                        dto.valeursAutoriseesY()
                ));

            } else {
                throw new EnqueteInvalideException(
                        "Type d'indice inconnu : " + dto.type()
                );
            }
        }

        // TODO 2 : appeler le cas d'utilisation
        EvaluationDifficulte resultat = useCase.evaluer(
                requete.variables(),
                indices
        );

        // TODO 3 : convertir les étapes de preuve en DTO
        List<EtapeDto> etapes = resultat.etapes().stream()
                .map(this::convertirEtape)
                .toList();

        return new DifficulteResponse(
                resultat.profondeur(),
                resultat.niveau().name(),
                resultat.hypothesesNecessaires(),
                etapes
        );
    }

    private EtapeDto convertirEtape(EtapePreuve etape) {
        List<String> dependances = etape.dependances().stream()
                .map(dependance ->
                        dependance.variable() + "=" + dependance.valeur()
                )
                .toList();

        return new EtapeDto(
                etape.variable(),
                etape.valeur(),
                etape.niveau(),
                etape.cause(),
                dependances
        );
    }
}