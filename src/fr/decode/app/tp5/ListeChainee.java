package fr.decode.app.tp5;

public class ListeChainee<T> {
    private Noeud<T> tete;
    private int taille;

    public void ajouterEnTete(T x) {        // O(1)
        Noeud<T> n = new Noeud<>(x);
        n.suivant = tete;
        tete = n;
        taille++;
    }

    public void ajouterEnFin(T x) {         // O(n)
        Noeud<T> n = new Noeud<>(x);
        if (tete == null) { tete = n; taille++; return; }
        Noeud<T> cur = tete;
        while (cur.suivant != null) cur = cur.suivant;
        cur.suivant = n;
        taille++;
    }

    public T get(int i) {                   // O(n)
        if (i < 0 || i >= taille) throw new IndexOutOfBoundsException();
        Noeud<T> cur = tete;
        for (int k = 0; k < i; k++) cur = cur.suivant;
        return cur.valeur;
    }

    public boolean supprimer(T x) {                 // O(n)
        if (tete == null) return false;
        if (tete.valeur.equals(x)) { tete = tete.suivant; taille--; return true; }
        Noeud<T> cur = tete;
        while (cur.suivant != null && !cur.suivant.valeur.equals(x))
            cur = cur.suivant;
        if (cur.suivant == null) return false;
        cur.suivant = cur.suivant.suivant;   // on « saute » le nœud
        taille--;
        return true;
    }

    public int compter(T x) {
        int count = 0;
        for(Noeud<T> cur = tete; cur != null; cur = cur.suivant){
            if(cur.valeur.equals(x)){
                count++;
            }
        }
        return count;
    }

    public void inverser(){
        Noeud<T> prec = null, cur = tete;

        while (cur != null){
            Noeud<T> suiv = cur.suivant;
            cur.suivant = prec;
            prec = cur;
            cur = suiv;
        }

        tete = prec;
    }


    public int getTaille(){
        return taille;
    }

    public T milieu(){
        if(tete == null) return null;

        Noeud<T> lent = tete, rapide = tete;

        while (rapide.suivant != null && rapide.suivant.suivant != null){
            System.out.println("lent: " + lent.valeur + ", rapide: " + rapide.valeur);
            lent = lent.suivant;
            rapide = rapide.suivant.suivant;
        }

        return lent.valeur;
    }

}
