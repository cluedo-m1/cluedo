package fr.miage.cluedo.generation.domain;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Base64;
import java.security.SecureRandom;

public final class GenerateurEnqueteDuJour {

    public static final double SEUIL_PAR_DEFAUT = 0.4;
    public static final int MAX_TENTATIVES_PAR_DEFAUT = 100;

    private static final SecureRandom SECURE_RANDOM =
            new SecureRandom();

    private final double seuil;
    private final int maxTentatives;
    private final GraineQuotidienne graine;

    private final GenerateurAffaire generateur =
            new GenerateurAffaire();

    public GenerateurEnqueteDuJour() {
        this(SEUIL_PAR_DEFAUT, MAX_TENTATIVES_PAR_DEFAUT);
    }

    public GenerateurEnqueteDuJour(
            double seuil,
            int maxTentatives) {

        this(seuil, maxTentatives, creerSecretAleatoire());
    }

    public GenerateurEnqueteDuJour(
            double seuil,
            int maxTentatives,
            String secret) {

        if (!Double.isFinite(seuil)
                || seuil < 0 || seuil > 1) {

            throw new IllegalArgumentException(
                    "Le seuil doit être compris entre 0 et 1");
        }

        if (maxTentatives <= 0) {

            throw new IllegalArgumentException(
                    "Le nombre de tentatives doit être positif");
        }

        this.seuil = seuil;
        this.maxTentatives = maxTentatives;
        this.graine = new GraineQuotidienne(secret);
    }

    private static String creerSecretAleatoire() {

        byte[] secret = new byte[32];

        SECURE_RANDOM.nextBytes(secret);

        return Base64.getEncoder().encodeToString(secret);
    }

    public Optional<Enquete> generer(
            LocalDate date,
            List<Suspect> suspects,
            List<Lieu> lieux,
            List<Horaire> horaires,
            List<MoyenAcces> moyensAcces,
            List<Enquete> historique) {

        Objects.requireNonNull(date);
        Objects.requireNonNull(historique);

        for (int tentative = 0;
             tentative < maxTentatives;
             tentative++) {

            long seed = graine.calculer(date, tentative);

            Optional<Enquete> resultat =
                    generateur.generer(
                            suspects,
                            lieux,
                            horaires,
                            moyensAcces,
                            seed);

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
            List<Enquete> historique) {

        Objects.requireNonNull(candidat);
        Objects.requireNonNull(historique);

        return historique.stream()
                .allMatch(enquete ->
                        SignatureEnquete.distance(
                                candidat, enquete
                        ) >= seuil);
    }
}