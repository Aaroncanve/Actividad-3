package Deck;

public class Carta {
    private final String palo;   // tréboles, corazones, picas, diamantes
    private final String color;  // rojo, negro
    private final String valor;  // 2-10, A, J, Q, K

    public Carta(String palo, String color, String valor) {
        this.palo = palo;
        this.color = color;
        this.valor = valor;
    }

    public String getPalo()  { return palo; }
    public String getColor() { return color; }
    public String getValor() { return valor; }

    @Override
    public String toString() {
        return "{" + palo + "},{" + color + "},{" + valor + "}";
    }
}
