import java.util.Scanner;

public class SimuladorLogaritmo {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double n;
        double b;
        int contador = 0;

        System.out.print("Digite o número (n): ");
        n = leitor.nextDouble();
        System.out.print("Digite a base (b): ");
        b = leitor.nextDouble();

        // Validação básica para evitar loops infinitos ou erros matemáticos
        if (b <= 1 || n <= 0) {
            System.out.println("A base deve ser maior que 1 e o número maior que 0.");
        } else {
            double valorTemporario = n;

            // Laço que divide n pela base sucessivamente
            while (valorTemporario > 1) {
                valorTemporario = valorTemporario / b;
                contador++;
            }

            System.out.println("O logaritmo aproximado (piso) de " + n + " na base " + b + " é: " + contador);
            System.out.println("Isso significa que " + b + " elevado a " + contador + " é o maior valor <= " + n);
        }

        leitor.close();
    }
}