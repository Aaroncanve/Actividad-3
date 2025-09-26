package Deck;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();
        Scanner sc = new Scanner(System.in);

        System.out.println("Deck de Póker – opciones: shuffle | head | pick | hand | reset | salir");

        while (true) {
            System.out.print("> ");
            String cmd = sc.nextLine().trim().toLowerCase();

            switch (cmd) {
                case "shuffle": deck.shuffle(); break;
                case "head":    deck.head();    break;
                case "pick":    deck.pick();    break;
                case "hand":    deck.hand();    break;
                case "reset":
                    deck.reset();
                    System.out.println("Se reinició el deck (52 cartas).");
                    break;
                case "salir":
                    System.out.println("Fin.");
                    return;
                default:
                    System.out.println("Comando no reconocido. Usa: shuffle | head | pick | hand | reset | salir");
            }
        }
    }
}
