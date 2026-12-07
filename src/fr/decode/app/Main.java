package fr.decode.app;

import fr.decode.app.interfaces.Notification;
import fr.decode.app.models.*;
import fr.decode.app.tp1.*;
import fr.decode.app.tp5.ListeChainee;

import java.util.*;

import static fr.decode.app.tp3.Recursivite.*;
import static fr.decode.app.tp4.Tableaux.*;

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

}

