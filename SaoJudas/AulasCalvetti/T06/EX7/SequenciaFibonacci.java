import java.util.Scanner;

public class SequenciaFibonacci {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite a quantidade de termos (n): ");
        int n = leitor.nextInt();

        int termoAnterior = 0;
        int termoAtual = 1;
        int contador = 1;

        System.out.println("Os primeiros " + n + " termos da sequência:");

        while (contador <= n) {
            // Imprime o termo atual da sequência
            // Na primeira volta, imprimimos o 0
            if (contador == 1) {
                System.out.print(termoAnterior + " ");
            } else if (contador == 2) {
                System.out.print(termoAtual + " ");
            } else {
                // Cálculo do próximo termo: soma dos dois anteriores
                int proximo = termoAnterior + termoAtual;
                System.out.print(proximo + " ");
                
                // Atualiza as variáveis para a próxima iteração
                termoAnterior = termoAtual;
                termoAtual = proximo;
            }
            
            contador++;
        }

        System.out.println(); // Quebra de linha final
        leitor.close();
    }
}