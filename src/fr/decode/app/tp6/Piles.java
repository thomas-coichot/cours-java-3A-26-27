package fr.decode.app.tp6;

import java.util.ArrayDeque;
import java.util.Deque;

public class Piles {
    public static int evalNPI(String expr) {
        Deque<Integer> p = new ArrayDeque<>();
        System.out.println("Expression : " + expr);
        System.out.println("Pile au départ : " + afficherPile(p));
        System.out.println("--------------------------------------------");

        for (String tok : expr.split(" ")) {
            System.out.println("Jeton lu : '" + tok + "'");
            switch (tok) {
                case "+", "-", "*", "/" -> {
                    int b = p.pop();
                    System.out.println("  pop  -> " + b + "   | pile : " + afficherPile(p));
                    int a = p.pop();
                    System.out.println("  pop  -> " + a + "   | pile : " + afficherPile(p));
                    int r = switch (tok) {
                        case "+" -> a + b;
                        case "-" -> a - b;
                        case "*" -> a * b;
                        default -> a / b;
                    };
                    System.out.println("  calcul : " + a + " " + tok + " " + b + " = " + r);
                    p.push(r);
                    System.out.println("  push -> " + r + "   | pile : " + afficherPile(p));
                }
                default -> {
                    int v = Integer.parseInt(tok);
                    p.push(v);
                    System.out.println("  push -> " + v + "   | pile : " + afficherPile(p));
                }
            }
            System.out.println("--------------------------------------------");
        }

        int resultat = p.pop();
        System.out.println("Résultat final (pop) : " + resultat + " | pile : " + afficherPile(p));
        return resultat;
    }

    private static String afficherPile(Deque<Integer> p) {
        StringBuilder sb = new StringBuilder("[");
        var it = p.descendingIterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) sb.append(", ");
        }
        return sb.append("]  <- sommet").toString();
    }
}
