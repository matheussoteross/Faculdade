import java.util.Scanner;

public class ContagemRegressiva {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite um número inteiro positivo para iniciar a contagem: ");
        int inicio = leitor.nextInt();

        // O laço começa no valor digitado e continua enquanto i for maior ou igual a zero
        for (int i = inicio; i >= 0; i--) {
            System.out.println("Sistema operando. T-menos " + i + " segundos;");
        }

        System.out.println("Lançamento!");

        leitor.close();
    }
}