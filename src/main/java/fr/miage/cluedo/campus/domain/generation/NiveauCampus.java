package fr.miage.cluedo.campus.domain.generation;

/** Mêmes noms que NiveauDifficulte de la F2, pour pouvoir les brancher plus tard. */
public enum NiveauCampus {
    FACILE(6), MOYENNE(14), DIFFICILE(24);

    private final int nombreBatiments;

    NiveauCampus(int nombreBatiments) {
        this.nombreBatiments = nombreBatiments;
    }

    public int nombreBatiments() {
        return nombreBatiments;
    }

    /** Un chemin supplémentaire pour deux bâtiments, arrondi au supérieur. */
    public int nombreCheminsSupplementaires() {
        return (nombreBatiments + 1) / 2;
    }
}