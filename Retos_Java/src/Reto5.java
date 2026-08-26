import java.util.Scanner;

public class Reto5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("cuantos numeros de la susecion deseas ");
        int num = sc.nextInt();

        int x = 0, y = 1;
        for (int i = 0; i < num; i++) {
            System.out.println(x + " ");
            int sum = x + y;
            x = y;
            y = sum;
        }
    }
}
