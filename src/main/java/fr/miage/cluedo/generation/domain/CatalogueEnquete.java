
package fr.miage.cluedo.generation.domain;

import java.util.List;
import java.util.Set;

public final class CatalogueEnquete {

    private CatalogueEnquete() {
    }

    public static List<Suspect> suspects() {
        return List.of(
                new Suspect("Alice",
                        Set.of(MoyenAcces.CLE),
                        Set.of(Horaire.NEUF_HEURES,
                               Horaire.DIX_HEURES)),

                new Suspect("Thomas",
                        Set.of(MoyenAcces.BADGE),
                        Set.of(Horaire.DIX_HEURES,
                               Horaire.ONZE_HEURES)),

                new Suspect("Emma",
                        Set.of(MoyenAcces.CLE,
                               MoyenAcces.BADGE),
                        Set.of(Horaire.values())),

                new Suspect("Lucas",
                        Set.of(),
                        Set.of(Horaire.NEUF_HEURES,
                               Horaire.ONZE_HEURES))
        );
    }

    public static List<Lieu> lieux() {
        return List.of(
                new Lieu("Bibliothèque",
                        MoyenAcces.ACCES_LIBRE),

                new Lieu("Secrétariat",
                        MoyenAcces.CLE),

                new Lieu("Salle informatique",
                        MoyenAcces.BADGE)
        );
    }

    public static List<Horaire> horaires() {
        return List.of(Horaire.values());
    }

    public static List<MoyenAcces> moyensAcces() {
        return List.of(MoyenAcces.values());
    }
}
