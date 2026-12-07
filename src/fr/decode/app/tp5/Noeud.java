package fr.decode.app.tp5;

public class Noeud<T> {
    T valeur;
    Noeud<T> suivant;

    Noeud(T valeur) {
        this.valeur = valeur;
        this.suivant = null;
    }

    public void hello(){
        System.out.println("Hello");
    }
}

