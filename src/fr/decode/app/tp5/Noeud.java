package fr.decode.app.tp5;

import java.util.LinkedList;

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

