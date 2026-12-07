package fr.decode.app.tris;

import java.util.Arrays;

public class Tris {
    public static void bulles(int[] tableau) {
        for (int fin = tableau.length - 1; fin > 0; fin--) {
            boolean echange = false;
            for (int i = 0; i < fin; i++) {
                if (tableau[i] > tableau[i + 1]) {
                    echanger(tableau, i, i + 1);
                    echange = true;
                }
            }
            if (!echange) return;
        }
    }

    public static void selection(int[] tableau) {
        for (int i = 0; i < tableau.length - 1; i++) {
            int minimum = i;
            for (int j = i + 1; j < tableau.length; j++) {
                if (tableau[j] < tableau[minimum]) minimum = j;
            }
            echanger(tableau, i, minimum);
        }
    }

    public static void insertion(int[] tableau) {
        for (int i = 1; i < tableau.length; i++) {
            int valeur = tableau[i];
            int j = i - 1;
            while (j >= 0 && tableau[j] > valeur) {
                tableau[j + 1] = tableau[j];
                j--;
            }
            tableau[j + 1] = valeur;
        }
    }

    public static void fusion(int[] tableau) {
        fusion(tableau, new int[tableau.length], 0, tableau.length);
    }

    private static void fusion(int[] tableau, int[] temporaire, int debut, int fin) {
        if (fin - debut < 2) return;
        int milieu = debut + (fin - debut) / 2;
        fusion(tableau, temporaire, debut, milieu);
        fusion(tableau, temporaire, milieu, fin);

        int gauche = debut;
        int droite = milieu;
        for (int i = debut; i < fin; i++) {
            if (droite == fin || (gauche < milieu && tableau[gauche] <= tableau[droite])) {
                temporaire[i] = tableau[gauche++];
            } else {
                temporaire[i] = tableau[droite++];
            }
        }
        System.arraycopy(temporaire, debut, tableau, debut, fin - debut);
    }

    public static void rapide(int[] tableau) {
        rapide(tableau, 0, tableau.length - 1);
    }

    private static void rapide(int[] tableau, int debut, int fin) {
        int gauche = debut;
        int droite = fin;
        if (debut >= fin) return;
        int pivot = tableau[debut + (fin - debut) / 2];
        while (gauche <= droite) {
            while (tableau[gauche] < pivot) gauche++;
            while (tableau[droite] > pivot) droite--;
            if (gauche <= droite) {
                echanger(tableau, gauche++, droite--);
            }
        }
        if (debut < droite) rapide(tableau, debut, droite);
        if (gauche < fin) rapide(tableau, gauche, fin);
    }

    public static void java(int[] tableau) {
        Arrays.sort(tableau);
    }

    private static void echanger(int[] tableau, int i, int j) {
        int temporaire = tableau[i];
        tableau[i] = tableau[j];
        tableau[j] = temporaire;
    }
}
