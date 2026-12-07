# Corrections des TP

Les corrections Java déjà présentes sont regroupées dans `src/fr/decode/app` :

| TP du support | Package | Classes et méthodes |
| --- | --- | --- |
| 1 — Premiers programmes et programmation objet | `tp1` | `Utils`, `Etudiant`, `Produit`, `Employe`, `Cdi`, `Freelance`, `TP1` |
| 3 — Récursivité | `tp3` | `Recursivite` : `sommeChiffres`, `puissance`, `estPalindrome` ; exemples `factorielle`, `fib`, `fibMemo` |
| 4 — Tableaux | `tp4` | `Tableaux.inverser` |
| 5 — Listes chaînées | `tp5` | `ListeChainee` et `Noeud` |
| 6 — Piles et files | `tp6` | `Piles.evalNPI` |

Les autres exercices du support ne sont pas encore implémentés dans ce dépôt.
Les exemples généraux du cours restent dans les autres packages.

Pour compiler avec un JDK 17 ou supérieur depuis la racine :

```sh
javac -d out $(find src -name '*.java')
```
