package fr.miage.cluedo.generation.domain;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Objects;
import java.time.LocalDate;

public final class GraineQuotidienne {

    private static final String ALGORITHME = "HmacSHA256";

    private final byte[] secret;

    public GraineQuotidienne(String secret) {

        Objects.requireNonNull(secret);

        if (secret.length() < 32) {
            throw new IllegalArgumentException(
                    "Le secret doit contenir au moins 32 caracteres");
        }

        this.secret = secret.getBytes(StandardCharsets.UTF_8);
    }

    public long calculer(LocalDate date) {

        Objects.requireNonNull(date);

        return deriver("PROCTOR:" + date);
    }

    public long calculer(LocalDate date, int tentative) {

        Objects.requireNonNull(date);

        if (tentative < 0) {
            throw new IllegalArgumentException(
                    "Le numero de tentative doit etre positif ou nul");
        }

        return deriver("PROCTOR:" + date + ":" + tentative);
    }

    private long deriver(String message) {

        try {

            Mac mac = Mac.getInstance(ALGORITHME);

            mac.init(new SecretKeySpec(secret, ALGORITHME));

            byte[] resultat = mac.doFinal(
                    message.getBytes(StandardCharsets.UTF_8));

            return ByteBuffer.wrap(resultat).getLong();

        } catch (GeneralSecurityException e) {

            throw new IllegalStateException(
                    "Impossible de calculer la graine quotidienne",
                    e);
        }
    }
}