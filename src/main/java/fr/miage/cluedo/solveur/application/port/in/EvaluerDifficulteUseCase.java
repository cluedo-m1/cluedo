package fr.miage.cluedo.solveur.application.port.in;

import java.util.List;
import java.util.Map;
import java.util.Set;

import fr.miage.cluedo.solveur.domain.model.EvaluationDifficulte;
import fr.miage.cluedo.solveur.domain.model.Indice;

public interface EvaluerDifficulteUseCase {
    EvaluationDifficulte evaluer(Map<String, Set<String>> variables, List<Indice> indices);
}