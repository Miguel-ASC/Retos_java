import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Reto1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ingresa el numero de participantes");
        int participantes = sc.nextInt();

            for (int i = 0; i < 5; i++) {
                int n = ThreadLocalRandom.current().nextInt(1, participantes);
                System.out.println("Sorteo " + (i + 1) + ": " + n);
            }
        }
    }
