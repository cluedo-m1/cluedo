
package fr.miage.cluedo.generation.domain;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;

public final class GenerateurEnqueteDuJour {

    public static final double SEUIL_PAR_DEFAUT = 0.4;
    public static final int MAX_TENTATIVES_PAR_DEFAUT = 100;

    private final double seuil;
    private final int maxTentatives;

    private final GenerateurAffaire generateur =
            new GenerateurAffaire();

    public GenerateurEnqueteDuJour() {
        this(SEUIL_PAR_DEFAUT, MAX_TENTATIVES_PAR_DEFAUT);
    }

    public GenerateurEnqueteDuJour(
            double seuil,
            int maxTentatives
    ) {
        if (!Double.isFinite(seuil)
                || seuil < 0 || seuil > 1) {
            throw new IllegalArgumentException(
                    "Le seuil doit être compris entre 0 et 1"
            );
        }

        if (maxTentatives <= 0) {
            throw new IllegalArgumentException(
                    "Le nombre de tentatives doit être positif"
            );
        }

        this.seuil = seuil;
        this.maxTentatives = maxTentatives;
    }

    public Optional<Enquete> generer(
            LocalDate date,
            List<Suspect> suspects,
            List<Lieu> lieux,
            List<Horaire> horaires,
            List<MoyenAcces> moyensAcces,
            List<Enquete> historique
    ) {
        Objects.requireNonNull(date);
        Objects.requireNonNull(historique);

        Random alea = new Random(date.toEpochDay());

        for (int tentative = 0;
             tentative < maxTentatives;
             tentative++) {

            long seed = alea.nextLong();

            Optional<Enquete> resultat =
                    generateur.generer(
                            suspects,
                            lieux,
                            horaires,
                            moyensAcces,
                            seed
                    );

            if (resultat.isEmpty()) {
                continue;
            }

            Enquete candidat = resultat.get();

            if (estSuffisammentDifferent(
                    candidat, historique)) {

                return Optional.of(candidat);
            }
        }

        return Optional.empty();
    }

    public boolean estSuffisammentDifferent(
            Enquete candidat,
            List<Enquete> historique
    ) {
        Objects.requireNonNull(candidat);
        Objects.requireNonNull(historique);

        return historique.stream()
                .allMatch(enquete ->
                        SignatureEnquete.distance(
                                candidat, enquete
                        ) >= seuil
                );
    }
}
