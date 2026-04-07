import java.util.Random;
import java.util.Scanner;

public class Carta {

    int valor;
    String valorLetra;

    public void asignarValor() {
        Random random = new Random();

        int numeroAzar = random.nextInt(13);
        if (numeroAzar <= 10) {
            this.valor = random.nextInt(2, 12);
            this.valorLetra = null;
        } else {
            int letraAzar = random.nextInt(4);
            switch (letraAzar) {
                case 0:
                    this.valorLetra = "J";
                    this.valor = 10;
                    break;
                case 1:
                    this.valorLetra = "K";
                    this.valor = 10;
                    break;
                case 2:
                    this.valorLetra = "Q";
                    this.valor = 10;
                    break;
                case 3:
                    this.valorLetra = "As";
                    seleccionarValor(this);
                    break;
            }
        }
    }

    public void seleccionarValor(Carta carta) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Elige el valor que quieres que tome el As:");
        System.out.println("(El valor tiene que ser entre 1 y 11)");

        carta.valor = sc.nextInt();

        if (carta.valor < 1 || carta.valor > 11) {
            boolean comprobacion = true;
            while (comprobacion) {
                System.out.println("Inserte un valor válido");
                carta.valor = sc.nextInt();
                if (carta.valor >= 1 && carta.valor <= 11) {
                    comprobacion = false;
                }
            }
        }

    }
}
