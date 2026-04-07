import java.util.ArrayList;

public class Jugador {

    String nombre;
    ArrayList<Carta> manoCartas;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.manoCartas = new ArrayList<>();
    }

    public void pedirCarta(boolean mostrar){
         Carta carta = new Carta();
         carta.asignarValor();

         this.manoCartas.add(carta);

         if (mostrar) {
             if (carta.valorLetra != null) {
                 System.out.println("Has obtenido una " + carta.valorLetra);
             } else {
                 System.out.println("Has obtenido un " + carta.valor);
             }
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
            pedirCarta(false);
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

    public void comprobarGanador(Jugador ia) {
        int totalJugador = this.calcularTotal();
        int totalRival = ia.calcularTotal();

        if (totalJugador > 21 && totalRival > 21) {
            System.out.println("Ambos os habéis pasado de 21. ¡Empate!");
        } else if (totalJugador > 21) {
            System.out.println("Te has pasado de 21. Gana " + ia.nombre);
        } else if (totalRival > 21) {
            System.out.println(ia.nombre + " se ha pasado de 21. ¡Ganas tú!");
        } else if (totalJugador > totalRival) {
            System.out.println("¡Ganas tú con " + totalJugador + " frente a " + totalRival + "!");
        } else if (totalRival > totalJugador) {
            System.out.println("Gana " + ia.nombre + " con " + totalRival + " frente a " + totalJugador);
        } else {
            System.out.println("¡Empate! Ambos con " + totalJugador);
        }
    }

    public String menu() {
        return "Elije la acción a realizar \n" +
                "1. Pedir Carta \n" +
                "2. Plantarse ";
    }
}
