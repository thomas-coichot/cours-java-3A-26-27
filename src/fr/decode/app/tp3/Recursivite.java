package fr.decode.app.tp3;

public class Recursivite {
    public static long factorielle(int n, int depth) {
        if (n <= 1) {
            return 1;
        }
        System.out.println("Calcul de factorielle(" + n + "), profondeur : " + depth);
        return n * factorielle(n - 1, depth + 1);
    }

    public static long fib(int n) {
        if (n < 2) return n;
        System.out.println("Calcul de fib(" + n + ")");
        return fib(n - 1) + fib(n - 2);
    }

    public static long fibMemo(int n, long[] memo) {
        if (n < 2) return n;
        if (memo[n] != 0) return memo[n];
        System.out.println("Calcul de fib(" + n + ")");
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    public static int sommeChiffres(int n) {
        if (n < 10) return n;
        System.out.println("Calcul de sommeChiffres(" + n + ")");
        return n % 10 + sommeChiffres(n / 10);
    }

    public static long puissance(long x, int n) {
        if (n == 0) return 1;
        long moitie = puissance(x, n / 2);
        if (n % 2 == 0) return moitie * moitie;
        return x * moitie * moitie;
    }

    public static boolean estPalindrome(String s) {
        System.out.println("Vérification de estPalindrome(" + s + ")");
        if (s.length() <= 1) return true;
        if (s.charAt(0) != s.charAt(s.length() - 1)) return false;
        return estPalindrome(s.substring(1, s.length() - 1));
    }
}
