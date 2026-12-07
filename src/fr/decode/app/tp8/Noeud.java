package fr.decode.app.tp8;

import java.util.ArrayDeque;
import java.util.Queue;

public class Noeud {
    public int val;
    public Noeud gauche, droit;

    Noeud(int v) {
        val = v;
    }


    public static Noeud inserer(Noeud r, int x) {
        if (r == null) return new Noeud(x);
        if (x < r.val) r.gauche = inserer(r.gauche, x);
        else if (x > r.val) r.droit = inserer(r.droit, x);
        return r;
    }

    public static boolean contient(Noeud r, int x) {
        while (r != null) {
            if (x == r.val) return true;
            r = (x < r.val) ? r.gauche : r.droit;
        }
        return false;
    }

    public static void infixe(Noeud r) {
        if (r == null) return;
        infixe(r.gauche);
        System.out.print(r.val + " ");
        infixe(r.droit);
    }

    public static void largeur(Noeud racine) {
        Queue<Noeud> f = new ArrayDeque<>();
        if (racine != null) f.offer(racine);
        while (!f.isEmpty()) {
            Noeud n = f.poll();
            System.out.print(n.val + " ");
            if (n.gauche != null) f.offer(n.gauche);
            if (n.droit != null) f.offer(n.droit);
        }
    }
}