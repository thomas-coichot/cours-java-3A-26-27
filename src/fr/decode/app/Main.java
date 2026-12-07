package fr.decode.app;

import fr.decode.app.tp1.ExemplesTP1;
import fr.decode.app.tp3.ExemplesTP3;
import fr.decode.app.tp4.ExemplesTP4;
import fr.decode.app.tp5.ExemplesTP5;
import fr.decode.app.tp6.ExemplesTP6;
import fr.decode.app.tp8.ExemplesTP8;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            ExemplesTP1.main(args);
            ExemplesTP3.main(args);
            ExemplesTP4.main(args);
            ExemplesTP5.main(args);
            ExemplesTP6.main(args);
            ExemplesTP8.main(args);
            return;
        }

        if (args.length != 1) {
            throw new IllegalArgumentException("Indiquez un seul TP : tp1, tp3, tp4, tp5, tp6 ou tp8.");
        }
        switch (args[0].toLowerCase()) {
            case "tp1" -> ExemplesTP1.main(args);
            case "tp3" -> ExemplesTP3.main(args);
            case "tp4" -> ExemplesTP4.main(args);
            case "tp5" -> ExemplesTP5.main(args);
            case "tp6" -> ExemplesTP6.main(args);
            case "tp8" -> ExemplesTP8.main(args);
            default -> throw new IllegalArgumentException("TP inconnu : " + args[0]
                    + ". Choisissez tp1, tp3, tp4, tp5, tp6 ou tp8.");
        }
    }
}
