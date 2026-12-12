package fr.miage.cluedo.campus.domain.generation;

/** Union-Find : sait dire si deux bâtiments (numérotés de 0 à n-1) sont déjà reliés. */
public class UnionFind {

    private final int[] parent;

    public UnionFind(int n) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    /** Le chef de l'équipe de x. */
    public int find(int x) {
        while (x != parent[x]) {
            parent[x] = parent[parent[x]];   // compression : on saute au grand-parent
            x = parent[x];
        }
        return x;
    }

    /** Relie a et b. Renvoie true s'ils étaient dans deux équipes différentes (le chemin est gardé), false sinon. */
    public boolean unir(int a, int b) {
        int chefA = find(a);
        int chefB = find(b);

        if (chefA == chefB) {
            return false;
        }

        parent[chefA] = chefB;
        return true;
    }
}