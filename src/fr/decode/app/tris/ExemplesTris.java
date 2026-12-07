package fr.decode.app.tris;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

public class ExemplesTris {
    private static final int ECHAUFFEMENTS = 2;
    private static final int MESURES = 5;
    private static final int TAILLE = 2_000;

    private record Tri(String nom, Consumer<int[]> methode) {}

    public static void main(String[] args) {
        List<Tri> tris = List.of(
                new Tri("Bulles", Tris::bulles),
                new Tri("Sélection", Tris::selection),
                new Tri("Insertion", Tris::insertion),
                new Tri("Fusion", Tris::fusion),
                new Tri("Rapide", Tris::rapide),
                new Tri("Arrays.sort", Tris::java));

        System.out.println("\n=== Exemples de tris ===");
        int[] notes = {12, 8, 15, 8, 10};
        for (Tri tri : tris) {
            int[] copie = notes.clone();
            tri.methode().accept(copie);
            System.out.println(tri.nom() + " : " + Arrays.toString(copie));
        }

        int[] aleatoire = new Random(42).ints(TAILLE, 0, TAILLE).toArray();
        int[] trie = aleatoire.clone();
        Arrays.sort(trie);
        int[] inverse = trie.clone();
        for (int i = 0; i < inverse.length / 2; i++) {
            int valeur = inverse[i];
            inverse[i] = inverse[inverse.length - 1 - i];
            inverse[inverse.length - 1 - i] = valeur;
        }
        int[] presqueTrie = trie.clone();
        for (int i = 0; i < presqueTrie.length - 1; i += 100) {
            int valeur = presqueTrie[i];
            presqueTrie[i] = presqueTrie[i + 1];
            presqueTrie[i + 1] = valeur;
        }

        System.out.println("\n=== Mesures indicatives (médiane de " + MESURES
                + " exécutions, " + TAILLE + " entiers) ===");
        mesurer("Aléatoire", aleatoire, tris);
        mesurer("Déjà trié", trie, tris);
        mesurer("Presque trié", presqueTrie, tris);
        mesurer("Ordre inverse", inverse, tris);
        System.out.println("La copie et la vérification sont hors chronométrage ; "
                + "le tri fusion inclut son tableau temporaire.");
        System.out.println("Résultats indicatifs : JVM, machine et charge influencent les temps.");
    }

    private static void mesurer(String cas, int[] entree, List<Tri> tris) {
        int[] attendu = entree.clone();
        Arrays.sort(attendu);
        System.out.println("\n" + cas + " :");
        for (Tri tri : tris) {
            long[] durees = new long[MESURES];
            for (int essai = -ECHAUFFEMENTS; essai < MESURES; essai++) {
                int[] copie = entree.clone();
                long debut = System.nanoTime();
                tri.methode().accept(copie);
                long duree = System.nanoTime() - debut;
                if (!Arrays.equals(copie, attendu)) {
                    throw new IllegalStateException(tri.nom() + " a produit un résultat incorrect pour " + cas);
                }
                if (essai >= 0) durees[essai] = duree;
            }
            Arrays.sort(durees);
            System.out.printf("  %-12s %8.2f µs%n", tri.nom(), durees[MESURES / 2] / 1_000.0);
        }
    }
}
