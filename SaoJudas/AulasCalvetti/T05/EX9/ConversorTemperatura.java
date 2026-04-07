import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int opcao;
        double valorEntrada;
        double valorConvertido;

        System.out.println("Escolha uma opção:");
        System.out.println("1 - Celsius para Fahrenheit");
        System.out.println("2 - Fahrenheit para Celsius");
        opcao = leitor.nextInt();

        System.out.print("Digite o valor da temperatura: ");
        valorEntrada = leitor.nextDouble();

        if (opcao == 1) {
            // Fórmula: (C * 9/5) + 32
            valorConvertido = (valorEntrada * 9 / 5) + 32;
            System.out.printf("%.1f°C é igual a %.1f°F%n", valorEntrada, valorConvertido);
        } else if (opcao == 2) {
            // Fórmula: (F - 32) * 5/9
            valorConvertido = (valorEntrada - 32) * 5 / 9;
            System.out.printf("%.1f°F é igual a %.1f°C%n", valorEntrada, valorConvertido);
        } else {
            System.out.println("Opção inválida!");
        }

        leitor.close();
    }
}