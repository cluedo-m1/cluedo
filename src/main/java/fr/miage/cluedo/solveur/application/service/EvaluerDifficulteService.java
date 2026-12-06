
package fr.miage.cluedo.solveur.application.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import fr.miage.cluedo.solveur.application.port.in.EvaluerDifficulteUseCase;
import fr.miage.cluedo.solveur.domain.algo.EvaluateurProfondeur;
import fr.miage.cluedo.solveur.domain.exception.EnqueteInvalideException;
import fr.miage.cluedo.solveur.domain.model.Contrainte;
import fr.miage.cluedo.solveur.domain.model.EvaluationDifficulte;
import fr.miage.cluedo.solveur.domain.model.Exclusion;
import fr.miage.cluedo.solveur.domain.model.Implication;
import fr.miage.cluedo.solveur.domain.model.Indice;
import fr.miage.cluedo.solveur.domain.model.Variable;

public class EvaluerDifficulteService implements EvaluerDifficulteUseCase {

    @Override
    public EvaluationDifficulte evaluer(
            Map<String, Set<String>> domaines,
            List<Indice> indices) {

        Map<String, Variable> variablesMap = new LinkedHashMap<>();

        // 1. Construire les variables avec leurs domaines complets
        for (Map.Entry<String, Set<String>> entree : domaines.entrySet()) {
            variablesMap.put(
                    entree.getKey(),
                    new Variable(entree.getKey(), entree.getValue())
            );
        }

        List<Exclusion> exclusions = new ArrayList<>();
        List<Contrainte> contraintes = new ArrayList<>();

        // 2. Convertir les indices
        for (Indice indice : indices) {

            if (indice instanceof Exclusion e) {
                // Vérifier que la variable existe, sans modifier son domaine
                variable(variablesMap, e.variable());
                exclusions.add(e);

            } else if (indice instanceof Implication i) {
                contraintes.add(new Contrainte(
                        variable(variablesMap, i.variableX()),
                        variable(variablesMap, i.variableY()),
                        (x, y) -> !x.equals(i.valeurX())
                                || i.valeursAutoriseesY().contains(y),
                        i.variableX() + " = " + i.valeurX()
                                + " impose " + i.variableY()
                                + " dans " + i.valeursAutoriseesY()
                ));
            }
        }

        // 3. Appeler l'évaluateur avec une liste de variables
        return EvaluateurProfondeur.evaluer(
                new ArrayList<>(variablesMap.values()),
                exclusions,
                contraintes
        );
    }

    private Variable variable(Map<String, Variable> variables, String nom) {
        Variable v = variables.get(nom);

        if (v == null) {
            throw new EnqueteInvalideException("Variable inconnue : " + nom);
        }

        return v;
    }
}
