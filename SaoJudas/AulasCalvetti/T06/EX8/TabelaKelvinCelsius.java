import java.util.Scanner;

public class TabelaKelvinCelsius {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double inicial, fim, passo;

        System.out.print("Informe o valor inicial (K): ");
        inicial = leitor.nextDouble();
        System.out.print("Informe o valor final (K): ");
        fim = leitor.nextDouble();
        System.out.print("Informe o incremento (passo): ");
        passo = leitor.nextDouble();

        System.out.println("\n---------------------------");
        System.out.printf("%-12s | %-12s%n", "Kelvin (K)", "Celsius (°C)");
        System.out.println("---------------------------");

        double atual = inicial;

        // O laço executa enquanto o valor atual não ultrapassa o limite final
        while (atual <= fim) {
            double celsius = atual - 273.15;
            
            // Exibe os valores formatados com 2 casas decimais
            System.out.printf("%-12.2f | %-12.2f%n", atual, celsius);
            
            // Incrementa o valor atual conforme o passo informado
            atual += passo;
        }

        System.out.println("---------------------------");

        leitor.close();
    }
}