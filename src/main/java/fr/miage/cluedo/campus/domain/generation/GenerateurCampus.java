
package fr.miage.cluedo.campus.domain.generation;

import fr.miage.cluedo.campus.domain.model.Batiment;
import fr.miage.cluedo.campus.domain.model.Connexion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class GenerateurCampus {

    /** Au moins 24 noms, pour couvrir le niveau difficile. */
    static final List<String> NOMS = List.of(
            "Amphi A", "Amphi B", "Bibliothèque", "Labo info", "Cafétéria", "Salle serveur",
            "Reprographie", "Gymnase", "Secrétariat", "Maison de l'étudiant", "Labo de chimie",
            "Salle de TD 1", "Salle de TD 2", "Infirmerie", "Parking", "Hall d'accueil",
            "Restaurant universitaire", "Salle des profs", "Atelier", "Studio radio",
            "Local associatif", "Salle d'examen", "Bureau du doyen", "Résidence"
    );

    /** Même date et même niveau : toujours le même campus. */
    public static CampusGenere generer(NiveauCampus niveau, LocalDate date) {

        Random hasard = new Random((date + "-" + niveau).hashCode());
        int n = niveau.nombreBatiments();

        // Étape 1 : créer les bâtiments.
        List<String> noms = new ArrayList<>(NOMS);
        Collections.shuffle(noms, hasard);

        List<Batiment> batiments = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String code = String.format("B%02d", i + 1);
            batiments.add(new Batiment(code, noms.get(i)));
        }

        // Étape 2 : créer toutes les paires possibles.
        List<int[]> paires = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                paires.add(new int[]{i, j});
            }
        }

        Collections.shuffle(paires, hasard);

        // Étape 3 : construire l'arbre couvrant avec Kruskal.
        UnionFind uf = new UnionFind(n);

        List<int[]> gardees = new ArrayList<>();
        List<int[]> nonGardees = new ArrayList<>();

        for (int[] paire : paires) {
            if (uf.unir(paire[0], paire[1])) {
                gardees.add(paire);

                if (gardees.size() == n - 1) {
                    break;
                }
            } else {
                nonGardees.add(paire);
            }
        }

        // Ajouter les paires restantes qui n'ont pas encore été examinées.
        int prochainePaire = gardees.size() + nonGardees.size();

        for (int i = prochainePaire; i < paires.size(); i++) {
            nonGardees.add(paires.get(i));
        }

        // Étape 4 : ajouter les chemins supplémentaires.
        int nombreSupplementaire = niveau.nombreCheminsSupplementaires();

        for (int i = 0; i < nombreSupplementaire; i++) {
            gardees.add(nonGardees.get(i));
        }

        // Étape 5 : créer les connexions dans les deux sens.
        List<Connexion> connexions = new ArrayList<>();

        for (int[] paire : gardees) {
            Batiment a = batiments.get(paire[0]);
            Batiment b = batiments.get(paire[1]);

            int duree = hasard.nextInt(1, 16);

            connexions.add(new Connexion(a, b, duree));
            connexions.add(new Connexion(b, a, duree));
        }

        return new CampusGenere(niveau, date, batiments, connexions);
    }
}
