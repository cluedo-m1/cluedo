
package fr.miage.cluedo.generation.domain;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Objects;
import java.time.LocalDate;

public final class GraineQuotidienne {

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

        try {

            Mac mac = Mac.getInstance("HmacSHA256");

            mac.init(new SecretKeySpec(
                    secret, "HmacSHA256"));

            byte[] resultat = mac.doFinal(
                    ("PROCTOR:" + date)
                            .getBytes(StandardCharsets.UTF_8));

            return ByteBuffer.wrap(resultat).getLong();

        } catch (GeneralSecurityException e) {

            throw new IllegalStateException(
                    "Impossible de calculer la graine quotidienne",
                    e);
        }
    }
}
