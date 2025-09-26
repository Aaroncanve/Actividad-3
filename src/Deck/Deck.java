package Deck;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {
    private final List<Carta> cartas;
    private final List<Carta> descarte;
    private final Random random = new Random();

    public Deck() {
        this.cartas = new ArrayList<>();
        this.descarte = new ArrayList<>();
        inicializar();
    }

    private void inicializar() {
        cartas.clear();
        descarte.clear();

        String[] palos = {"tréboles", "corazones", "picas", "diamantes"};
        String[] valores = {"2","3","4","5","6","7","8","9","10","A","J","Q","K"};

        for (String palo : palos) {
            String color = (palo.equals("corazones") || palo.equals("diamantes")) ? "rojo" : "negro";
            for (String valor : valores) {
                cartas.add(new Carta(palo, color, valor));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cartas);
        System.out.println("Se mezcló el Deck.");
    }

    public Carta head() {
        if (cartas.isEmpty()) {
            System.out.println("El deck está vacío.");
            return null;
        }
        Carta c = cartas.remove(0);
        descarte.add(c);
        System.out.println(c);
        System.out.println("Quedan " + cartas.size() + " cartas en deck");
        return c;
    }

    public Carta pick() {
        if (cartas.isEmpty()) {
            System.out.println("El deck está vacío.");
            return null;
        }
        int idx = random.nextInt(cartas.size());
        Carta c = cartas.remove(idx);
        descarte.add(c);
        System.out.println(c);
        System.out.println("Quedan " + cartas.size() + " cartas en deck");
        return c;
    }

    public Carta[] hand() {
        if (cartas.size() < 5) {
            System.out.println("No hay suficientes cartas para una mano (se requieren 5).");
            return new Carta[0];
        }
        Carta[] mano = new Carta[5];
        for (int i = 0; i < 5; i++) {
            mano[i] = cartas.remove(0);
            descarte.add(mano[i]);
            System.out.println(mano[i]);
        }
        System.out.println("Quedan " + cartas.size() + " cartas en deck");
        return mano;
    }

    public int size() { return cartas.size(); }
    public void reset() { inicializar(); }
}
