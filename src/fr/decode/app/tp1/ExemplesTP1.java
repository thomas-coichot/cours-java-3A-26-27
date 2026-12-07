package fr.decode.app.tp1;

import java.util.List;

public class ExemplesTP1 {
    public static void main(String[] args) {
        System.out.println("\n=== TP1 : premiers programmes et objets ===");
        int[] notes = {12, 8, 14, 10};
        System.out.println("Moyenne : " + Utils.moyenne(notes));
        System.out.println("Notes supérieures ou égales à 10 : " + Utils.compterAuDessus(notes, 10));

        Etudiant alice = new Etudiant("Alice", notes);
        Etudiant autreAlice = new Etudiant("Alice", new int[]{12, 8, 14, 10});
        System.out.println(alice);
        System.out.println("Moyenne d'Alice : " + alice.getAverage());
        System.out.println("Alice est admise : " + alice.estAdmis());
        System.out.println("Message : " + alice.getMessage());
        System.out.println("Étudiants égaux : " + alice.equals(autreAlice));
        System.out.println("Codes de hachage égaux : " + (alice.hashCode() == autreAlice.hashCode()));
        alice.setNotes(new int[]{15, 16});
        System.out.println("Moyenne après modification des notes : " + alice.getAverage());

        Produit produit = new Produit("Cahier", 3.5);
        System.out.println("Produit : " + produit.nom() + ", prix : " + produit.prix());

        Cdi cdi = new Cdi("Jean", 2000);
        Freelance freelance = new Freelance("Jeanne", 50, 20);
        System.out.println("Salaire CDI : " + cdi.salaire());
        System.out.println("Salaire freelance : " + freelance.salaire());
        System.out.println("Masse salariale : " + Employe.masseSalariale(List.of(cdi, freelance)));
    }
}
