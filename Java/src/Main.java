import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        Carta carta  = new Carta();

        System.out.println("Introduce tu nombre: ");
        String nombre = sc.nextLine();
        Jugador jugador = new Jugador(nombre);

        String[] nombresIA = {"Jarvis", "Friday", "Ultron"};
        String nombreIA = nombresIA[random.nextInt(nombresIA.length)];
        Jugador ia = new Jugador(nombreIA);

        System.out.println("=========================");
        System.out.println("        BLACKJACK");
        System.out.println("=========================\n");
        System.out.println("Las reglas son simples, tu objetivo será conseguir un total de 21, o quedarte cerca. Si sobrepasas 21, perderás la ronda (o la empatarás si tu rival también pierde)");

        boolean juego = true;
        boolean asignarPrimerasCartas = true;
        System.out.println(jugador.nombre + " VS " + ia.nombre);

        while (asignarPrimerasCartas) {

            carta.asignarValor();
            jugador.manoCartas.add(carta);
            System.out.println("Has obtenido la siguiente carta: " + carta.valor);

            carta.asignarValor();
            ia.manoCartas.add(carta);

            if (jugador.manoCartas.size() == 2) {
                System.out.println("Has obtenido dos cartas, el valor actual es de " + jugador.calcularTotal());
                asignarPrimerasCartas = false;
            }
        }

        while (juego) {
            System.out.println(jugador.menu());
            int seleccion = sc.nextInt();
            switch (seleccion) {
                case 1:
                    jugador.pedirCarta();
                    break;
                case 2:
                    jugador.plantarse();
                    ia.turnoIA(ia);
                    break;
            }


        }
    }
}
