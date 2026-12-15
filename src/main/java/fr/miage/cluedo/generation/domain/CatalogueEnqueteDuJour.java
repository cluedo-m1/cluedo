
package fr.miage.cluedo.generation.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

public final class CatalogueEnqueteDuJour {

    public static final int NOMBRE_SUSPECTS = 4;

    private CatalogueEnqueteDuJour() {
    }

    public static List<Suspect> catalogueGlobal() {

        List<Suspect> suspects =
                new ArrayList<>(CatalogueEnquete.suspects());

        suspects.addAll(List.of(

            new Suspect("Sarah",
                Set.of(MoyenAcces.CLE),
                Set.of(Horaire.values())),

            new Suspect("Hugo",
                Set.of(MoyenAcces.BADGE),
                Set.of(Horaire.values())),

            new Suspect("Chloé",
                Set.of(MoyenAcces.CLE, MoyenAcces.BADGE),
                Set.of(Horaire.values())),

            new Suspect("Nathan",
                Set.of(MoyenAcces.CLE),
                Set.of(Horaire.NEUF_HEURES,
                       Horaire.ONZE_HEURES)),

            new Suspect("Julie",
                Set.of(MoyenAcces.BADGE),
                Set.of(Horaire.NEUF_HEURES,
                       Horaire.DIX_HEURES)),

            new Suspect("Adam",
                Set.of(MoyenAcces.CLE, MoyenAcces.BADGE),
                Set.of(Horaire.values()))
        ));

        return List.copyOf(suspects);
    }

    public static List<Suspect> selectionnerSuspects(
            LocalDate date) {

        Objects.requireNonNull(date);

        List<Suspect> suspects =
                new ArrayList<>(catalogueGlobal());

        Collections.shuffle(
                suspects,
                new Random(date.toEpochDay()));

        return List.copyOf(
                suspects.subList(0, NOMBRE_SUSPECTS));
    }
}
