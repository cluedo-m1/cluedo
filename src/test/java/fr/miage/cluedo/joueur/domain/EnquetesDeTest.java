package fr.miage.cluedo.joueur.domain;

import java.util.ArrayList;
import java.util.List;

/** Jeu de données commun aux tests du score : l'exemple 2 x 2 déroulé à la main dans la fiche. */
public final class EnquetesDeTest {

    public static final VariableId SUSPECT = new VariableId("SUSPECT");
    public static final VariableId LIEU = new VariableId("LIEU");
    public static final ValeurId A = new ValeurId("A");
    public static final ValeurId B = new ValeurId("B");
    public static final ValeurId X = new ValeurId("X");
    public static final ValeurId Y = new ValeurId("Y");

    private static final List<VariableEnquete> VARIABLES = List.of(
            new VariableEnquete(SUSPECT, List.of(A, B)), new VariableEnquete(LIEU, List.of(X, Y)));

    private EnquetesDeTest() {
    }

    public static IndiceEnquete indice(long id, Litteral... litteraux) {
        return new IndiceEnquete(id, "Indice " + id, new ContrainteLogique(List.of(litteraux)));
    }

    public static Litteral est(VariableId variable, ValeurId valeur) {
        return new Litteral(variable, valeur, true);
    }

    public static Litteral nEstPas(VariableId variable, ValeurId valeur) {
        return new Litteral(variable, valeur, false);
    }

    public static EnqueteFiltrage enquete(IndiceEnquete... indices) {
        return new EnqueteFiltrage(1L, "Exemple de la fiche", VARIABLES, List.of(indices));
    }

    /** Fiche 2.4 : solution (B, Y), meilleur score 2 avec les indices 1 et 2. */
    public static EnqueteFiltrage exempleDeLaFiche() {
        return enquete(
                indice(1, nEstPas(SUSPECT, A)),
                indice(2, nEstPas(LIEU, X)),
                indice(3, nEstPas(SUSPECT, A), nEstPas(LIEU, X)));
    }

    /** L'exemple de la fiche, suivi de copies redondantes du premier indice jusqu'à {@code total} indices. */
    public static EnqueteFiltrage avecIndices(int total) {
        List<IndiceEnquete> indices = new ArrayList<>(exempleDeLaFiche().indices());
        for (long id = indices.size() + 1; id <= total; id++) {
            indices.add(indice(id, nEstPas(SUSPECT, A)));
        }
        return new EnqueteFiltrage(1L, "Enquête chargée", VARIABLES, indices);
    }
}
