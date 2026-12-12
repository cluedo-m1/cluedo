
package fr.miage.cluedo.generation.domain;

import java.util.Objects;
import java.util.Set;

public final class SignatureEnquete {

    private SignatureEnquete() {
    }

    public static Set<String> extraire(Enquete enquete) {
        Objects.requireNonNull(enquete);

        return extraire(enquete.solution());
    }

    public static Set<String> extraire(Solution solution) {
        Objects.requireNonNull(solution);

        return Set.of(
                "COUPABLE:" + solution.coupable().nom(),
                "LIEU:" + solution.lieu().nom(),
                "HORAIRE:" + solution.horaire().name(),
                "ACCES:" + solution.moyenAcces().name()
        );
    }

    public static double distance(Enquete a, Enquete b) {
        return DistanceJaccard.calculer(
                extraire(a),
                extraire(b)
        );
    }
}
