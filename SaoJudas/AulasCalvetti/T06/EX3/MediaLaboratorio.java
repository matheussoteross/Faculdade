import java.util.Scanner;

public class MediaLaboratorio {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double temperatura = 0;
        double soma = 0;
        int contador = 0;

        System.out.println("Digite as temperaturas (ou 999 para encerrar):");

        // Primeira leitura (leitura antecipada)
        temperatura = leitor.nextDouble();

        while (temperatura != 999) {
            soma += temperatura; // Acumula o valor
            contador++;          // Incrementa a quantidade de lidos
            
            // Lê a próxima temperatura dentro do laço
            temperatura = leitor.nextDouble();
        }

        // Verifica se ao menos uma temperatura válida foi digitada para evitar divisão por zero
        if (contador > 0) {
            double media = soma / contador;
            System.out.printf("Média das %d temperaturas lidas: %.2f°C%n", contador, media);
        } else {
            System.out.println("Nenhuma temperatura válida foi inserida.");
        }

        leitor.close();
    }
}