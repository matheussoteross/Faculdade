import java.util.Scanner;

public class VerificadorNumerico {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double numero;

        numero = leitor.nextDouble();

        if (numero > 0) {
            System.out.println("Positivo");
        } else if (numero < 0) {
            System.out.println("Negativo");
        } else {
            System.out.println("Zero");
        }

        leitor.close();
    }
}