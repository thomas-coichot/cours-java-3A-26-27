package fr.decode.app.tp8;

public class ExemplesTP8 {
    public static void main(String[] args) {
        System.out.println("\n=== TP8 : arbres binaires ===");
        Noeud racine = null;
        for (int valeur : new int[]{5, 3, 7, 1, 4}) {
            racine = Noeud.inserer(racine, valeur);
        }
        System.out.println("L'arbre contient 4 : " + Noeud.contient(racine, 4));
        System.out.println("L'arbre contient 6 : " + Noeud.contient(racine, 6));
        System.out.print("Parcours infixe : ");
        Noeud.infixe(racine);
        System.out.println();
        System.out.print("Parcours en largeur : ");
        Noeud.largeur(racine);
        System.out.println();
    }
}
