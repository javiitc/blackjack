import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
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
            jugador.pedirCarta(true);
            ia.pedirCarta(false);

            if (jugador.manoCartas.size() == 2) {
                System.out.println("El valor actual de tus cartas es de " + jugador.calcularTotal());
                asignarPrimerasCartas = false;
            }
        }

        while (juego) {
            System.out.println(jugador.menu());
            int seleccion = sc.nextInt();
            switch (seleccion) {
                case 1:
                    jugador.pedirCarta(true);
                    break;
                case 2:
                    jugador.plantarse();
                    ia.turnoIA(ia);
                    jugador.comprobarGanador(ia);
                    juego = false;
                    break;
            }
        }
    }
}
