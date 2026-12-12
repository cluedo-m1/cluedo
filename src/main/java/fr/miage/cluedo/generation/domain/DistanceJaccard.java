
package fr.miage.cluedo.generation.domain;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public final class DistanceJaccard {

    private DistanceJaccard() {
    }

    public static double calculer(Set<?> a, Set<?> b) {

        Objects.requireNonNull(a);
        Objects.requireNonNull(b);

        Set<Object> intersection = new HashSet<>(a);
        intersection.retainAll(b);

        Set<Object> union = new HashSet<>(a);
        union.addAll(b);

        if (union.isEmpty()) {
            return 0.0;
        }

        return 1.0 -
                (double) intersection.size() / union.size();
    }
}
