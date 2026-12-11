
package fr.miage.cluedo.solveur.domain.algo;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

import fr.miage.cluedo.solveur.domain.exception.EnqueteIncoherenteException;
import fr.miage.cluedo.solveur.domain.model.Contrainte;
import fr.miage.cluedo.solveur.domain.model.EtapePreuve;
import fr.miage.cluedo.solveur.domain.model.EvaluationDifficulte;
import fr.miage.cluedo.solveur.domain.model.Exclusion;
import fr.miage.cluedo.solveur.domain.model.NiveauDifficulte;
import fr.miage.cluedo.solveur.domain.model.Variable;

class EvaluateurProfondeurTest {

        @Test
        void devraitCalculerUneProfondeurDeTroisPourLeCasDeReference() {
                Variable coupable = variable("Coupable", "Alice", "Bob", "Chloé");
                Variable lieu = variable("Lieu", "salle", "imprimante", "serveur");

                List<Variable> variables = List.of(coupable, lieu);

                List<Exclusion> exclusions = List.of(
                                new Exclusion("Lieu", "salle"));

                List<Contrainte> contraintes = List.of(
                                implication(coupable, lieu, "Alice", Set.of("salle"),
                                                "Alice impose salle"),
                                implication(coupable, lieu, "Chloé", Set.of("salle"),
                                                "Chloé impose salle"),
                                implication(coupable, lieu, "Bob", Set.of("imprimante"),
                                                "Bob impose imprimante"));

                EvaluationDifficulte resultat = EvaluateurProfondeur.evaluer(variables, exclusions, contraintes);

                assertThat(resultat.profondeur()).isEqualTo(3);
                assertThat(resultat.niveau()).isEqualTo(NiveauDifficulte.MOYENNE);
                assertThat(resultat.hypothesesNecessaires()).isFalse();
                assertThat(resultat.etapes()).hasSize(4);

                EtapePreuve etapeSalle = trouverEtape(resultat, "Lieu", "salle");
                EtapePreuve etapeServeur = trouverEtape(resultat, "Lieu", "serveur");
                EtapePreuve etapeAlice = trouverEtape(resultat, "Coupable", "Alice");
                EtapePreuve etapeChloe = trouverEtape(resultat, "Coupable", "Chloé");

                assertThat(etapeSalle.niveau()).isEqualTo(1);
                assertThat(etapeAlice.niveau()).isEqualTo(2);
                assertThat(etapeChloe.niveau()).isEqualTo(2);
                assertThat(etapeServeur.niveau()).isEqualTo(3);

                assertThat(etapeAlice.dependances()).containsExactly(etapeSalle);
                assertThat(etapeServeur.dependances())
                                .containsExactlyInAnyOrder(etapeAlice, etapeChloe);
        }

        @Test
        void devraitRefuserUneEnqueteAvecPlusieursSolutions() {
                Variable coupable = variable("Coupable", "Alice", "Bob", "Chloé");
                Variable lieu = variable("Lieu", "salle", "imprimante", "serveur");

                List<Variable> variables = List.of(coupable, lieu);

                List<Exclusion> exclusions = List.of(
                                new Exclusion("Lieu", "salle"));

                List<Contrainte> contraintes = List.of(
                                implication(coupable, lieu, "Alice", Set.of("salle"),
                                                "Alice impose salle"),
                                implication(coupable, lieu, "Chloé", Set.of("salle"),
                                                "Chloé impose salle"));

                assertThatThrownBy(() -> EvaluateurProfondeur.evaluer(variables, exclusions, contraintes))
                                .isInstanceOf(EnqueteIncoherenteException.class);
        }

        @Test
        void devraitCalculerUneProfondeurDeTroisPourUneChaineDeDeduction() {
                Variable coupable = variable("Coupable", "A", "B");
                Variable lieu = variable("Lieu", "1", "2");
                Variable arme = variable("Arme", "x", "y");

                List<Variable> variables = List.of(coupable, lieu, arme);

                List<Exclusion> exclusions = List.of(
                                new Exclusion("Lieu", "1"));

                List<Contrainte> contraintes = List.of(
                                implication(coupable, lieu, "A", Set.of("1"),
                                                "A impose Lieu=1"),
                                implication(arme, coupable, "x", Set.of("A"),
                                                "Arme=x impose Coupable=A"));

                EvaluationDifficulte resultat = EvaluateurProfondeur.evaluer(variables, exclusions, contraintes);

                assertThat(resultat.profondeur()).isEqualTo(3);
                assertThat(resultat.niveau()).isEqualTo(NiveauDifficulte.MOYENNE);
                assertThat(resultat.hypothesesNecessaires()).isFalse();

                EtapePreuve etapeLieu = trouverEtape(resultat, "Lieu", "1");
                EtapePreuve etapeCoupable = trouverEtape(resultat, "Coupable", "A");
                EtapePreuve etapeArme = trouverEtape(resultat, "Arme", "x");

                assertThat(etapeLieu.niveau()).isEqualTo(1);
                assertThat(etapeCoupable.niveau()).isEqualTo(2);
                assertThat(etapeArme.niveau()).isEqualTo(3);

                assertThat(etapeCoupable.dependances())
                                .contains(etapeLieu);

                assertThat(etapeArme.dependances())
                                .contains(etapeCoupable);
        }

        @Test
        void devraitDistinguerDeuxEnquetesAyantLeMemeNombreDIndices() {
                Variable coupable1 = variable("Coupable", "A", "B");
                Variable lieu1 = variable("Lieu", "1", "2");
                Variable arme1 = variable("Arme", "x", "y");

                List<Variable> variablesChaine = List.of(coupable1, lieu1, arme1);

                List<Exclusion> exclusionsChaine = List.of(
                                new Exclusion("Lieu", "1"));

                List<Contrainte> contraintesChaine = List.of(
                                implication(coupable1, lieu1, "A", Set.of("1"),
                                                "A impose Lieu=1"),
                                implication(arme1, coupable1, "x", Set.of("A"),
                                                "Arme=x impose Coupable=A"));

                Variable coupable2 = variable("Coupable", "A", "B");
                Variable lieu2 = variable("Lieu", "1", "2");
                Variable arme2 = variable("Arme", "x", "y");

                List<Variable> variablesIndependantes = List.of(coupable2, lieu2, arme2);

                List<Exclusion> exclusionsIndependantes = List.of(
                                new Exclusion("Coupable", "A"),
                                new Exclusion("Lieu", "1"),
                                new Exclusion("Arme", "x"));

                EvaluationDifficulte resultatChaine = EvaluateurProfondeur.evaluer(
                                variablesChaine,
                                exclusionsChaine,
                                contraintesChaine);

                EvaluationDifficulte resultatIndependant = EvaluateurProfondeur.evaluer(
                                variablesIndependantes,
                                exclusionsIndependantes,
                                List.of());

                assertThat(exclusionsChaine.size() + contraintesChaine.size())
                                .isEqualTo(exclusionsIndependantes.size());

                assertThat(resultatChaine.profondeur()).isEqualTo(3);
                assertThat(resultatIndependant.profondeur()).isEqualTo(1);

                assertThat(resultatChaine.profondeur())
                                .isNotEqualTo(resultatIndependant.profondeur());
        }

        @Test
        void devraitUtiliserLeRetourArriereSiLaPropagationEstInsuffisante() {
                // Préparer
                Variable x = variable("X", "0", "1");
                Variable y = variable("Y", "0", "1");
                Variable z = variable("Z", "0", "1");

                List<Variable> variables = List.of(x, y, z);

                List<Exclusion> exclusions = List.of();

                List<Contrainte> contraintes = List.of(
                                implication(x, y, "0", Set.of("1"),
                                                "X=0 impose Y=1"),
                                implication(x, y, "1", Set.of("0"),
                                                "X=1 impose Y=0"),
                                implication(y, z, "0", Set.of("1"),
                                                "Y=0 impose Z=1"),
                                implication(y, z, "1", Set.of("0"),
                                                "Y=1 impose Z=0"),
                                implication(z, x, "1", Set.of("0"),
                                                "Z=1 impose X=0"));

                EvaluationDifficulte resultat = EvaluateurProfondeur.evaluer(variables, exclusions, contraintes);

                assertThat(resultat.profondeur()).isZero();
                assertThat(resultat.niveau()).isEqualTo(NiveauDifficulte.DIFFICILE);
                assertThat(resultat.hypothesesNecessaires()).isTrue();
                assertThat(resultat.etapes()).isEmpty();
        }

        @Test
        void devraitRefuserUnDomaineVideApresUneExclusion() {
                Variable variable = variable("Coupable", "Alice");

                List<Variable> variables = List.of(variable);

                List<Exclusion> exclusions = List.of(
                                new Exclusion("Coupable", "Alice"));

                assertThatThrownBy(() -> EvaluateurProfondeur.evaluer(variables, exclusions, List.of()))
                                .isInstanceOf(EnqueteIncoherenteException.class);
        }

        @Test
        void neDevraitPasModifierLesDomainesDesVariablesRecues() {
                Variable coupable = variable("Coupable", "Alice", "Bob", "Chloé");
                Variable lieu = variable("Lieu", "salle", "imprimante", "serveur");

                Set<String> domaineCoupableInitial = coupable.sauvegarder();
                Set<String> domaineLieuInitial = lieu.sauvegarder();

                List<Variable> variables = List.of(coupable, lieu);

                List<Exclusion> exclusions = List.of(
                                new Exclusion("Lieu", "salle"));

                List<Contrainte> contraintes = List.of(
                                implication(coupable, lieu, "Alice", Set.of("salle"),
                                                "Alice impose salle"),
                                implication(coupable, lieu, "Chloé", Set.of("salle"),
                                                "Chloé impose salle"),
                                implication(coupable, lieu, "Bob", Set.of("imprimante"),
                                                "Bob impose imprimante"));

                EvaluateurProfondeur.evaluer(variables, exclusions, contraintes);

                assertThat(coupable.getDomaine()).containsExactlyInAnyOrderElementsOf(
                                domaineCoupableInitial);

                assertThat(lieu.getDomaine()).containsExactlyInAnyOrderElementsOf(
                                domaineLieuInitial);
        }

        @Test
        void toutesLesDependancesDoiventAvoirUnNiveauStrictementInferieur() {
                // Préparer
                Variable coupable = variable("Coupable", "A", "B");
                Variable lieu = variable("Lieu", "1", "2");
                Variable arme = variable("Arme", "x", "y");

                List<Variable> variables = List.of(coupable, lieu, arme);

                List<Exclusion> exclusions = List.of(
                                new Exclusion("Lieu", "1"));

                List<Contrainte> contraintes = List.of(
                                implication(coupable, lieu, "A", Set.of("1"),
                                                "A impose Lieu=1"),
                                implication(arme, coupable, "x", Set.of("A"),
                                                "Arme=x impose Coupable=A"));

                EvaluationDifficulte resultat = EvaluateurProfondeur.evaluer(variables, exclusions, contraintes);

                for (EtapePreuve etape : resultat.etapes()) {
                        assertThat(etape.dependances())
                                        .allSatisfy(dependance -> assertThat(dependance.niveau())
                                                        .isLessThan(etape.niveau()));
                }
        }

        @Test
        void devraitAccepterUneEnqueteDejaResolue() {
                Variable coupable = variable("Coupable", "Alice");
                Variable lieu = variable("Lieu", "Salle");
                Variable arme = variable("Arme", "Couteau");

                List<Variable> variables = List.of(coupable, lieu, arme);

                EvaluationDifficulte resultat = EvaluateurProfondeur.evaluer(
                                variables,
                                List.of(),
                                List.of());

                assertThat(resultat.profondeur()).isZero();
                assertThat(resultat.niveau()).isEqualTo(NiveauDifficulte.FACILE);
                assertThat(resultat.hypothesesNecessaires()).isFalse();
                assertThat(resultat.etapes()).isEmpty();

        }
        @Test 
        void devraitTraiterPlusieursExclusionsIndependantes() {
                Variable coupable = variable("Coupable", "Alice", "Bob");
                Variable lieu = variable("Lieu", "Salle", "Cuisine");
                Variable arme = variable("Arme", "Couteau", "Poison");

                List<Variable> variables = List.of(coupable, lieu, arme);

                List<Exclusion> exclusions = List.of(
                        new Exclusion("Coupable", "Bob"),
                        new Exclusion("Lieu", "Cuisine"),
                        new Exclusion("Arme", "Poison")
                );

                EvaluationDifficulte resultat =
                        EvaluateurProfondeur.evaluer(
                                variables,
                                exclusions,
                                List.of()
                        );

                assertThat(resultat.profondeur()).isEqualTo(1);
                assertThat(resultat.niveau()).isEqualTo(NiveauDifficulte.FACILE);
                assertThat(resultat.hypothesesNecessaires()).isFalse();
                assertThat(resultat.etapes()).hasSize(3);

                assertThat(resultat.etapes())
                        .allSatisfy(etape -> {
                                assertThat(etape.niveau()).isEqualTo(1);
                                assertThat(etape.dependances()).isEmpty();
                        });
        }
        @Test
        void neDevraitPasEnregistrerDeuxFoisLeMemeRetrait() {
                Variable coupable = variable("Coupable", "Alice", "Bob");
                Variable lieu = variable("Lieu", "Salle");

                List<Variable> variables = List.of(coupable, lieu);

                List<Contrainte> contraintes = List.of(
                        implication(
                                coupable, lieu,
                                "Alice", Set.of("Cuisine"),
                                "Alice impose Cuisine"
                        ),
                        implication(
                                coupable, lieu,
                                "Alice", Set.of("Cuisine"),
                                "Deuxième contrainte identique"
                        )
                );

                EvaluationDifficulte resultat =
                        EvaluateurProfondeur.evaluer(
                                variables,
                                List.of(),
                                contraintes
                        );

                assertThat(resultat.profondeur()).isEqualTo(1);
                assertThat(resultat.etapes()).hasSize(1);

                assertThat(resultat.etapes())
                        .extracting(EtapePreuve::variable)
                        .containsExactly("Coupable");

                assertThat(resultat.etapes())
                        .extracting(EtapePreuve::valeur)
                        .containsExactly("Alice");
        }

        private static Variable variable(String nom, String... valeurs) {
                return new Variable(nom, new LinkedHashSet<>(List.of(valeurs)));
        }

        private static Contrainte implication(
                        Variable x,
                        Variable y,
                        String valeurX,
                        Set<String> valeursAutoriseesY,
                        String description) {

                return new Contrainte(
                                x,
                                y,
                                (valeur, valeurY) -> !valeur.equals(valeurX)
                                                || valeursAutoriseesY.contains(valeurY),
                                description);
        }

        private static EtapePreuve trouverEtape(
                        EvaluationDifficulte resultat,
                        String variable,
                        String valeur) {

                return resultat.etapes().stream()
                                .filter(etape -> etape.variable().equals(variable)
                                                && etape.valeur().equals(valeur))
                                .findFirst()
                                .orElseThrow(() -> new AssertionError(
                                                "Étape introuvable : " + variable + "=" + valeur));
        }
}
