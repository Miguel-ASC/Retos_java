import java.util.Scanner;

public class Reto4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;

        do {

            System.out.println("cual es tu edad para calcular tu prima");
            int edad = sc.nextInt();

            System.out.println("cuales son tus ingresos mensuales para calcular tu prima");
            int ingresos = sc.nextInt();

            if (edad >= 70) {
                if (ingresos >= 300) {
                    double res = 500 * 1.1;
                    System.out.println("la prima mensual sera de " + res);
                } else {
                    double res = 500 * 1.05;
                    System.out.println("la prima mensual sera de " + res);
                }
            } else if (edad >= 50) {
                if (ingresos >= 300) {
                    double res = 400 * 1.1;
                    System.out.println("la prima mensual sera de " + res);
                } else {
                    double res = 400 * 1.05;
                    System.out.println("la prima mensual sera de " + res);
                }

            } else if (edad >= 30) {

                if (ingresos >= 300) {
                    double res = 250 * 1.1;
                    System.out.println("la prima mensual sera de " + res);
                } else {
                    double res = 250 * 1.05;
                    System.out.println("la prima mensual sera de " + res);
                }

            } else {
                if (ingresos >= 300) {
                    double res = 100 * 1.1;
                    System.out.println("la prima mensual sera de " + res);
                } else {
                    double res = 100 * 1.05;
                    System.out.println("la prima mensual sera de " + res);
                }
            }
            System.out.println("desea hacer el calculo de nuevo");
            System.out.println("si = 1");
            System.out.println("no = 0");
            num = sc.nextInt();
        }while (num != 0);
        System.out.println("adios popo");
    }
}