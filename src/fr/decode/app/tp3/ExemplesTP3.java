package fr.decode.app.tp3;

public class ExemplesTP3 {
    public static void main(String[] args) {
        System.out.println("\n=== TP3 : récursivité ===");
        System.out.println("Factorielle de 5 : " + Recursivite.factorielle(5, 0));
        System.out.println("Fibonacci de 5 : " + Recursivite.fib(5));
        System.out.println("Fibonacci mémorisé de 5 : " + Recursivite.fibMemo(5, new long[6]));
        System.out.println("Somme des chiffres de 123 : " + Recursivite.sommeChiffres(123));
        System.out.println("2 puissance 5 : " + Recursivite.puissance(2, 5));
        System.out.println("ressasser est un palindrome : " + Recursivite.estPalindrome("ressasser"));
    }
}
