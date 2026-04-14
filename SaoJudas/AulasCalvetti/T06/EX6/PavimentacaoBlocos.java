import java.util.Scanner;

public class PavimentacaoBlocos {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double soma = 0;
        double maior = 0;
        double menor = 0;
        double alturaAtual;

        System.out.println("Cálculo de Altura de Blocos de Concreto");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite a altura do bloco " + i + ": ");
            alturaAtual = leitor.nextDouble();

            // Acumula para a média
            soma += alturaAtual;

            // Na primeira repetição, a primeira altura é tanto a maior quanto a menor
            if (i == 1) {
                maior = alturaAtual;
                menor = alturaAtual;
            } else {
                // Comparações para atualizar maior e menor
                if (alturaAtual > maior) {
                    maior = alturaAtual;
                }
                if (alturaAtual < menor) {
                    menor = alturaAtual;
                }
            }
        }

        double media = soma / 10;

        System.out.println("--- Relatório Final ---");
        System.out.printf("Altura Média: %.2f%n", media);
        System.out.printf("Maior Altura: %.2f%n", maior);
        System.out.printf("Menor Altura: %.2f%n", menor);

        leitor.close();
    }
}