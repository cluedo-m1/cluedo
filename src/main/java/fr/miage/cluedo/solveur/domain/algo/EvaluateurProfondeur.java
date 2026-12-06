
package fr.miage.cluedo.solveur.domain.algo;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import fr.miage.cluedo.solveur.domain.exception.EnqueteIncoherenteException;
import fr.miage.cluedo.solveur.domain.model.Contrainte;
import fr.miage.cluedo.solveur.domain.model.EtapePreuve;
import fr.miage.cluedo.solveur.domain.model.EvaluationDifficulte;
import fr.miage.cluedo.solveur.domain.model.Exclusion;
import fr.miage.cluedo.solveur.domain.model.NiveauDifficulte;
import fr.miage.cluedo.solveur.domain.model.Variable;

public final class EvaluateurProfondeur {

    private EvaluateurProfondeur() { }

    private record Retrait(
            String variable,
            String valeur,
            String cause,
            List<EtapePreuve> dependances) { }

    public static EvaluationDifficulte evaluer(
            List<Variable> variables,
            List<Exclusion> exclusions,
            List<Contrainte> contraintes) {

        // A : copie des domaines complets
        Map<String, Set<String>> courants = new LinkedHashMap<>();

        for (Variable variable : variables) {
            courants.put(
                    variable.getNom(),
                    new LinkedHashSet<>(variable.getDomaine())
            );
        }

        Map<String, EtapePreuve> etapeDe = new LinkedHashMap<>();
        List<EtapePreuve> etapes = new ArrayList<>();

        // B : création des arcs dans les deux sens
        List<Contrainte> arcs = new ArrayList<>();

        for (Contrainte contrainte : contraintes) {
            arcs.add(contrainte);
            arcs.add(contrainte.inverse());
        }

        int ronde = 0;
        boolean encore = true;

        while (encore) {
            ronde++;
            List<Retrait> aRetirer = new ArrayList<>();

            // C : exclusions appliquées à la première ronde
            if (ronde == 1) {
                for (Exclusion exclusion : exclusions) {
                    Set<String> domaine = courants.get(exclusion.variable());

                    if (domaine != null && domaine.contains(exclusion.valeur())) {
                        aRetirer.add(new Retrait(
                                exclusion.variable(),
                                exclusion.valeur(),
                                exclusion.toString(),
                                List.of()
                        ));
                    }
                }
            }

            // D : recherche des valeurs sans support
            for (Contrainte arc : arcs) {
                String nomX = arc.getX().getNom();
                String nomY = arc.getY().getNom();

                Set<String> domaineX = courants.get(nomX);
                Set<String> domaineY = courants.get(nomY);

                if (domaineX == null || domaineY == null) {
                    continue;
                }

                for (String vx : domaineX) {
                    boolean support = false;

                    for (String vy : domaineY) {
                        if (arc.autorise(vx, vy)) {
                            support = true;
                            break;
                        }
                    }

                    if (!support) {
                        List<EtapePreuve> dependances = new ArrayList<>();

                        for (EtapePreuve etape : etapes) {
                            if (etape.variable().equals(nomY)
                                    && arc.autorise(vx, etape.valeur())) {
                                dependances.add(etape);
                            }
                        }

                        boolean dejaPresent = aRetirer.stream().anyMatch(retrait ->
                                retrait.variable().equals(nomX)
                                        && retrait.valeur().equals(vx));

                        if (!dejaPresent) {
                            aRetirer.add(new Retrait(
                                    nomX,
                                    vx,
                                    arc.toString(),
                                    dependances
                            ));
                        }
                    }
                }
            }

            // E : arrêt si aucune valeur ne doit être retirée
            if (aRetirer.isEmpty()) {
                encore = false;
                continue;
            }

            // F : application simultanée des retraits
            for (Retrait retrait : aRetirer) {
                Set<String> domaine = courants.get(retrait.variable());

                if (domaine != null && domaine.remove(retrait.valeur())) {
                    EtapePreuve etape = new EtapePreuve(
                            retrait.variable(),
                            retrait.valeur(),
                            ronde,
                            retrait.cause(),
                            retrait.dependances()
                    );

                    etapes.add(etape);
                    etapeDe.put(
                            retrait.variable() + "=" + retrait.valeur(),
                            etape
                    );
                }
            }
        }

        int profondeur = ronde - 1;

        // G : vérifier qu'aucun domaine n'est vide
        for (Map.Entry<String, Set<String>> entree : courants.entrySet()) {
            if (entree.getValue().isEmpty()) {
                throw new EnqueteIncoherenteException(
                        "Le domaine de " + entree.getKey() + " est vide."
                );
            }
        }

        // H : propagation suffisante si tous les domaines sont réduits à une valeur
        boolean resolue = courants.values().stream()
                .allMatch(domaine -> domaine.size() == 1);

        if (resolue) {
            return new EvaluationDifficulte(
                    profondeur,
                    NiveauDifficulte.depuisProfondeur(profondeur),
                    false,
                    etapes
            );
        }

        // I : propagation insuffisante, on restaure les domaines réduits
        for (Variable variable : variables) {
            variable.restaurer(courants.get(variable.getNom()));
        }

        int nombreSolutions = RetourArriere.compterSolutions(
                variables,
                contraintes
        );

        if (nombreSolutions == 1) {
            return new EvaluationDifficulte(
                    profondeur,
                    NiveauDifficulte.DIFFICILE,
                    true,
                    etapes
            );
        }

        throw new EnqueteIncoherenteException(
                nombreSolutions == 0
                        ? "Les indices sont contradictoires : aucune solution possible."
                        : "L'enquête possède plusieurs solutions."
        );
    }
}
