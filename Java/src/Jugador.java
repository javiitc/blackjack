import java.util.ArrayList;

public class Jugador {

    String nombre;
    ArrayList<Carta> manoCartas;

    public Jugador(String nombre, ArrayList<Carta> manoCartas) {
        this.nombre = nombre;
        this.manoCartas = manoCartas;
    }
}
