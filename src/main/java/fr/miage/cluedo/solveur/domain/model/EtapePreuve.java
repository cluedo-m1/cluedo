
package fr.miage.cluedo.solveur.domain.model;

import java.util.List;
import java.util.Objects;

/**
 * Une étape de la preuve : le retrait d'une valeur du domaine d'une variable.
 *
 * @param variable    nom de la variable (ex. "Coupable")
 * @param valeur      valeur retirée (ex. "Alice")
 * @param niveau      numéro de la ronde où le retrait a lieu (>= 1)
 * @param cause       texte de l'indice ou de la contrainte qui justifie le retrait
 * @param dependances les étapes dont celle-ci découle (vide au niveau 1)
 */
public record EtapePreuve(String variable, String valeur, int niveau,
                          String cause, List<EtapePreuve> dependances) {

    public EtapePreuve {
        Objects.requireNonNull(variable, "La variable ne peut pas être null");
        Objects.requireNonNull(valeur, "La valeur ne peut pas être null");
        Objects.requireNonNull(cause, "La cause ne peut pas être null");
        Objects.requireNonNull(dependances, "Les dépendances ne peuvent pas être null");

        if (niveau < 1) {
            throw new IllegalArgumentException(
                "Le niveau doit être supérieur ou égal à 1"
            );
        }

        dependances = List.copyOf(dependances);

        for (EtapePreuve dependance : dependances) {
            if (dependance.niveau() >= niveau) {
                throw new IllegalArgumentException(
                    "Une dépendance doit avoir un niveau strictement inférieur"
                );
            }
        }
    }
}
