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

Les choix sont `tp1`, `tp3`, `tp4`, `tp5`, `tp6`, `tp8` et `tris`. Chaque classe
`ExemplesTP...` peut aussi être lancée directement depuis l'IDE ou avec Java,
par exemple `java -cp out fr.decode.app.tp5.ExemplesTP5`.

### Choisir un tri

Le package indépendant `fr.decode.app.tris` contient `Tris` et `ExemplesTris`.
`java -cp out fr.decode.app.Main tris` ou
`java -cp out fr.decode.app.tris.ExemplesTris` compare les tris sur les mêmes
entiers : données aléatoires, déjà triées, presque triées et en ordre inverse.
Les méthodes de `Tris` modifient le tableau reçu.

| Tri | Complexité en temps | Cas d'utilisation |
| --- | --- | --- |
| Bulles optimisé | meilleur cas O(n), pire cas O(n²) | Comprendre les échanges ; peu adapté aux grands tableaux. |
| Sélection | O(n²) | Comprendre la recherche successive du minimum ; peu d'échanges. |
| Insertion | meilleur cas O(n), pire cas O(n²) | Petits tableaux ou données presque triées. |
| Fusion | O(n log n), mémoire supplémentaire O(n) | Temps prévisible sur de grands tableaux ; tri stable. |
| Rapide | moyen O(n log n), pire cas O(n²) | Tri général sur place ; les partitions peuvent être déséquilibrées et la récursion consomme de la mémoire. |
| `Arrays.sort` | Dépend du type et de la version de Java | Choix courant en pratique plutôt qu'une implémentation maison. |

Les temps affichés sont des médianes après échauffement : la copie des données
et la vérification sont exclues, mais l'allocation propre au tri fusion est
incluse. Ce sont des mesures pédagogiques, pas un benchmark rigoureux : la JVM,
la machine et la distribution des données influencent les résultats.
