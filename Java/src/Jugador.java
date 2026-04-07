import java.util.ArrayList;

public class Jugador {

    String nombre;
    ArrayList<Carta> manoCartas;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.manoCartas = new ArrayList<>();
    }

    public void pedirCarta (){
         Carta carta = new Carta();
         carta.asignarValor();

         this.manoCartas.add(carta);

         if (carta.valorLetra != null) {
             System.out.println("Has obtenido una " + carta.valorLetra);
         } else {
             System.out.println("Has obtenido un " + carta.valor);
         }
    }

    public int calcularTotal() {
        int total = 0;
        for (Carta carta : this.manoCartas) {
            total += carta.valor;
        }
        return total;
    }

    public void turnoIA(Jugador ia) {
        System.out.println("\nTurno de " + ia.nombre + ":");
        while (calcularTotal() < 17) {
            pedirCarta();
        }
        System.out.println( ia.nombre + " se planta con " + calcularTotal());
    }

    public int plantarse() {
        System.out.println("Sumando valor de las cartas");
        int valorTotal = 0;

        for (Carta carta : this.manoCartas) {
            System.out.println(carta.valor);
            valorTotal += carta.valor;
        }
        return valorTotal;
    }

    public String menu() {
        return "Elije la acción a realizar \n" +
                "1. Pedir Carta \n" +
                "2. Plantarse ";
    }
}
