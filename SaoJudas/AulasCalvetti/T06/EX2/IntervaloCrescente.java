import java.util.Scanner;

public class IntervaloCrescente {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int a, b, inicio, fim;

        System.out.print("Digite o primeiro número (a): ");
        a = leitor.nextInt();
        System.out.print("Digite o segundo número (b): ");
        b = leitor.nextInt();

        // Identifica qual é o menor para começar a contagem
        if (a < b) {
            inicio = a;
            fim = b;
        } else {
            inicio = b;
            fim = a;
        }

        // O enunciado pede os números "entre" eles. 
        // Se quiser incluir os limites, use (inicio <= fim)
        // Se quiser apenas os que estão no meio, comece com inicio + 1
        
        System.out.println("Números no intervalo:");
        
        int atual = inicio;
        while (atual <= fim) {
            System.out.print(atual + " ");
            atual++; // Incremento obrigatório para não gerar loop infinito
        }

        leitor.close();
    }
}