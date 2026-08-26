import java.util.Scanner;

public class Reto2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa un texto: ");
        String texto = sc.nextLine();
        boolean esPalindromo = true;
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) != texto.charAt(texto.length() - 1 - i)) {
                esPalindromo = false;
            }
        }
            if (esPalindromo){
                System.out.println("es palindromo");
            }else {
                System.out.println("no es palindromo");
            }
        }
    }