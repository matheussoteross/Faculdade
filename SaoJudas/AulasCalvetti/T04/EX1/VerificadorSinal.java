import java.util.Scanner;

public class VerificadorSinal {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int numero;

        numero = leitor.nextInt();

        if (numero >= 0) {
            System.out.println("Positivo");
        } else {
            System.out.println("Negativo");
        }

        leitor.close();
    }
}