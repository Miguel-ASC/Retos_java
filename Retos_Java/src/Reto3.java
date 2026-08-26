
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Reto3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = ThreadLocalRandom.current().nextInt(1, 10);
        int numero;

        do {
            System.out.println("adivina el numero");
            numero = sc.nextInt();
            if (numero < n){
                System.out.println("es mayor");
            }else if(numero > n){
                System.out.println("es menor");
            }
        }while (numero != n);
        System.out.println("correcto el numero era " + n);
    }
}
