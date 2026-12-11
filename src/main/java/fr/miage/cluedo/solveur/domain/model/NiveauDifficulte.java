
package fr.miage.cluedo.solveur.domain.model;

public enum NiveauDifficulte {
    FACILE, MOYENNE, DIFFICILE;

    /**
     * Seuils provisoires (voir la fiche) : 0 à 2 = FACILE, 3 à 4 = MOYENNE, 5 et plus = DIFFICILE.
     */
    public static NiveauDifficulte depuisProfondeur(int profondeur) {
        if (profondeur < 0) {
            throw new IllegalArgumentException(
                "La profondeur ne peut pas être négative"
            );
        }

        if (profondeur <= 2) {
            return FACILE;
        }

        if (profondeur <= 4) {
            return MOYENNE;
        }

        return DIFFICILE;
    }
}
