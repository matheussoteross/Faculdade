import java.util.Scanner;

public class AproximacaoPi {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o número de termos de precisão: ");
        int termos = leitor.nextInt();

        double soma = 0.0;
        double denominador = 1.0;
        int i = 0;

        while (i < termos) {
            // Se o índice for par, soma. Se for ímpar, subtrai.
            if (i % 2 == 0) {
                soma += 1.0 / denominador;
            } else {
                soma -= 1.0 / denominador;
            }

            denominador += 2.0;
            i++;
        }

        double piAproximado = 4.0 * soma;

        System.out.println("\n--- Comparação de Resultados ---");
        System.out.printf("Pi Calculado (%d termos): %.15f%n", termos, piAproximado);
        System.out.printf("Pi do Java (Math.PI):       %.15f%n", Math.PI);
        
        double diferenca = Math.abs(Math.PI - piAproximado);
        System.out.printf("Diferença (Erro):            %.15f%n", diferenca);

        leitor.close();
    }
}