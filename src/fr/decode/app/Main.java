package fr.decode.app;

import fr.decode.app.interfaces.Notification;
import fr.decode.app.models.*;
import fr.decode.app.tp5.ListeChainee;
import fr.decode.app.tp5.Noeud;

import java.util.*;

public class Main {
    static void main(String[] args) {
        // DEMO

        /*Configuration config = Configuration.getInstance();


        Etudiant etudiant = new Etudiant("Alice", new int[]{12, 8, 14, 10});
        Etudiant etudiant2 = new Etudiant("Alice", new int[]{12, 8, 14, 10});

        PremiereAnnee premiereAnnee = new PremiereAnnee("Première Année", new int[]{12, 8, 14, 10});

        Boite<Carre> boiteCarre = new Boite<Carre>();
        Carre carre = null;

        try {
          carre = new Carre(0);

       } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        if(carre != null){
            System.out.println("Carré mis dans la boîte : " + boiteCarre.prendre());
        }


        boiteCarre.mettre(carre);


        Boite<Etudiant> boite = new Boite<Etudiant>();

        boite.mettre(etudiant);

        System.out.println(premiereAnnee.getMessage());

        Configuration config2 = Configuration.getInstance();
        Configuration config3 = Configuration.getInstance();

        System.out.println(config == config2);
        System.out.println(config == config3);


        System.out.println(etudiant.equals(etudiant2));

        Notification notification = NotificationFactory.creer("sms","Bonjour, ceci est un test de notification.");

        System.out.println(notification);

        Pizza pizza = new Pizza.Builder("Margherita")
                .fromage()
                .jambon().olives().build();


        System.out.println(pizza);


        Cdi cdi = new Cdi("John", 1000);
        Freelance freelance = new Freelance("Jane", 50, 160);
        Freelance freelance1 = new Freelance("Jane", 50, 160);
        Freelance freelance2 = new Freelance("Jane", 50, 160);
        Freelance freelance3 = new Freelance("Jane", 50, 160);

        List<Employe> employes = new ArrayList<>(List.of(cdi, freelance, freelance1, freelance2, freelance3));


        System.out.println(Employe.masseSalariale(employes));*/

        int n = 100000000;
        int s = 0;
        /*for (int i = 0; i < n; i++) { // n
            System.out.println(i);
            s++;
        };
        for (int j = 0; j < n; j++){ // n
            System.out.println(j);
            s++;
        };*/

        // O(n)

        //factorielle(10, 0);

        //fib(100);

        //fibMemo(100, new long[101]);

        // System.out.println(sommeChiffres(123345668));

        //System.out.println(puissance(10, 3));

        // estPalindrome("ressasser");


        //int[] inverse = inverser(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});

        /*for(int i : inverse){
            System.out.println(i);
        }*/


        ListeChainee<Integer> liste = new ListeChainee<>();
        liste.ajouterEnFin(1);
        liste.ajouterEnFin(2);
        liste.ajouterEnFin(3);
        liste.ajouterEnFin(4);
        liste.ajouterEnFin(5);
        liste.ajouterEnFin(6);
        liste.ajouterEnFin(7);
        liste.ajouterEnFin(8);
        liste.ajouterEnFin(9);

        liste.inverser();

        for(int i = 0; i < liste.getTaille(); i++){
            //System.out.println(liste.get(i));
        }


        PriorityQueue<Integer> pq = new PriorityQueue<>();

        //System.out.println(liste.milieu());




    }

    static long factorielle(int n, int depth) {
        if (n <= 1) {              // cas de base : on s'arrête
            return 1;
        }
        System.out.println("Calcul de factorielle(" + n + "), profondeur : " + depth);
        return n * factorielle(n - 1, depth + 1); // cas récursif
    }

    static long fib(int n) {
        if (n < 2) return n;
        System.out.println("Calcul de fib(" + n + ")");
        return fib(n - 1) + fib(n - 2);
    }

    static long fibMemo(int n, long[] memo) {
        if (n < 2) return n;
        if (memo[n] != 0) return memo[n];
        System.out.println("Calcul de fib(" + n + ")");
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    static int sommeChiffres(int n) {
        if (n < 10) return n;

        System.out.println("Calcul de sommeChiffres(" + n + ")");

        return n % 10 + sommeChiffres(n / 10);
    }

    static long puissance(long x, int n) {
        if (n == 0) {
            return 1;
        }

        long moitie = puissance(x, n / 2);

        if (n % 2 == 0) {
            return moitie * moitie;
        }

        return x * moitie * moitie;

    }

    static boolean estPalindrome(String s) {

        System.out.println("Vérification de estPalindrome(" + s + ")");

        if (s.length() <= 1) {
            return true;
        }

        if (s.charAt(0) != s.charAt(s.length() - 1)) {
            return false;
        }

        return estPalindrome(s.substring(1, s.length() - 1));
    }

    static int[] inverser(int[] t){
        int g = 0;
        int d = t.length -1;
        while (g < d){
            System.out.println("Inversion des éléments " + g + " et " + d);
            int tmp = t[g];
            t[g] = t[d];
            t[d] = tmp;
            g++;
            d--;
        }

        return t;

    }

    static int evalNPI(String expr) {
        Deque<Integer> p = new ArrayDeque<>();
        System.out.println("Expression : " + expr);
        System.out.println("Pile au départ : " + afficherPile(p));
        System.out.println("--------------------------------------------");

        for (String tok : expr.split(" ")) {
            System.out.println("Jeton lu : '" + tok + "'");
            switch (tok) {
                case "+", "-", "*", "/" -> {
                    int b = p.pop(); // sommet de la pile = opérande de droite
                    System.out.println("  pop  -> " + b + "   | pile : " + afficherPile(p));
                    int a = p.pop(); // élément suivant = opérande de gauche
                    System.out.println("  pop  -> " + a + "   | pile : " + afficherPile(p));
                    int r = switch (tok) {
                        case "+" -> a + b;
                        case "-" -> a - b;
                        case "*" -> a * b;
                        default  -> a / b;
                    };
                    System.out.println("  calcul : " + a + " " + tok + " " + b + " = " + r);
                    p.push(r);
                    System.out.println("  push -> " + r + "   | pile : " + afficherPile(p));
                }
                default -> {
                    int v = Integer.parseInt(tok);
                    p.push(v);
                    System.out.println("  push -> " + v + "   | pile : " + afficherPile(p));
                }
            }
            System.out.println("--------------------------------------------");
        }

        int resultat = p.pop();
        System.out.println("Résultat final (pop) : " + resultat + " | pile : " + afficherPile(p));
        return resultat;
    }

    // Affiche la pile de la base (gauche) vers le sommet (droite)
    static String afficherPile(Deque<Integer> p) {
        StringBuilder sb = new StringBuilder("[");
        var it = p.descendingIterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) sb.append(", ");
        }
        return sb.append("]  <- sommet").toString();
    }



}

