import java.util.Scanner;

public class TabuadaSeletiva {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = leitor.nextInt();

        System.out.println("Tabuada de " + numero + " (apenas resultados múltiplos de 3):");

        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;

            // Verifica se o resultado é múltiplo de 3
            if (resultado % 3 == 0) {
                System.out.println(numero + " x " + i + " = " + resultado);
            }
        }

        leitor.close();
    }
}