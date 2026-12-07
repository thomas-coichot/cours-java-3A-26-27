# Corrections des TP

Les corrections Java déjà présentes sont regroupées dans `src/fr/decode/app` :

| TP du support | Package | Classes et méthodes |
| --- | --- | --- |
| 1 — Premiers programmes et programmation objet | `tp1` | `Utils`, `Etudiant`, `Produit`, `Employe`, `Cdi`, `Freelance`, `TP1` |
| 3 — Récursivité | `tp3` | `Recursivite` : `sommeChiffres`, `puissance`, `estPalindrome` ; exemples `factorielle`, `fib`, `fibMemo` |
| 4 — Tableaux | `tp4` | `Tableaux.inverser` |
| 5 — Listes chaînées | `tp5` | `ListeChainee` et `Noeud` |
| 6 — Piles et files | `tp6` | `Piles.evalNPI` |
| 8 — Arbres binaires | `tp8` | `Noeud` : insertion, recherche et parcours |


Pour compiler avec un JDK 17 ou supérieur depuis la racine :

```sh
javac -d out $(find src -name '*.java')
```

Pour exécuter tous les exemples, ou uniquement ceux d'un TP :

```sh
java -cp out fr.decode.app.Main
java -cp out fr.decode.app.Main tp8
```

Les choix sont `tp1`, `tp3`, `tp4`, `tp5`, `tp6` et `tp8`. Chaque classe
`ExemplesTP...` peut aussi être lancée directement depuis l'IDE ou avec Java,
par exemple `java -cp out fr.decode.app.tp5.ExemplesTP5`.
