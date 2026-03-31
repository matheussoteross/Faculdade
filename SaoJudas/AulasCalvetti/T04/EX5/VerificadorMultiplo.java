import java.util.Scanner;

public class VerificadorMultiplo {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int numero;

        numero = leitor.nextInt();

        if (numero % 5 == 0 && numero % 3 == 0) {
            System.out.println("É múltiplo de 5 e 3 ao mesmo tempo");
        }

        leitor.close();
    }
}