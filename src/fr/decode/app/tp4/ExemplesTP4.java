package fr.decode.app.tp4;

import java.util.Arrays;

public class ExemplesTP4 {
    public static void main(String[] args) {
        System.out.println("\n=== TP4 : tableaux ===");
        int[] nombres = {1, 2, 3, 4};
        System.out.println("Avant inversion : " + Arrays.toString(nombres));
        System.out.println("Après inversion : " + Arrays.toString(Tableaux.inverser(nombres)));
    }
}
