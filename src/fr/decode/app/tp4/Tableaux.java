package fr.decode.app.tp4;

public class Tableaux {
    public static int[] inverser(int[] t) {
        int g = 0;
        int d = t.length - 1;
        while (g < d) {
            System.out.println("Inversion des éléments " + g + " et " + d);
            int tmp = t[g];
            t[g] = t[d];
            t[d] = tmp;
            g++;
            d--;
        }
        return t;
    }
}
