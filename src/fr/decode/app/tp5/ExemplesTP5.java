package fr.decode.app.tp5;

public class ExemplesTP5 {
    public static void main(String[] args) {
        System.out.println("\n=== TP5 : listes chaînées ===");
        ListeChainee<Integer> liste = new ListeChainee<>();
        liste.ajouterEnTete(2);
        liste.ajouterEnTete(1);
        liste.ajouterEnFin(2);
        liste.ajouterEnFin(3);
        System.out.println("Taille : " + liste.getTaille());
        System.out.println("Élément à l'indice 0 : " + liste.get(0));
        System.out.println("Nombre de 2 : " + liste.compter(2));
        System.out.println("Milieu : " + liste.milieu());
        System.out.println("Suppression de 2 : " + liste.supprimer(2));
        liste.inverser();
        System.out.print("Liste inversée : ");
        for (int i = 0; i < liste.getTaille(); i++) {
            System.out.print(liste.get(i) + " ");
        }
        System.out.println();

        Noeud<Integer> noeud = new Noeud<>(42);
        System.out.print("Méthode hello du nœud : ");
        noeud.hello();
    }
}
