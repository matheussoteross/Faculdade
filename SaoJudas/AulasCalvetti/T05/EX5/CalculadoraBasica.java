import java.util.Scanner;

public class CalculadoraBasica {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double n1;
        double n2;
        char operacao;
        double resultado;

        n1 = leitor.nextDouble();
        operacao = leitor.next().charAt(0);
        n2 = leitor.nextDouble();

        switch (operacao) {
            case '+':
                resultado = n1 + n2;
                System.out.println(resultado);
                break;
            case '-':
                resultado = n1 - n2;
                System.out.println(resultado);
                break;
            case '*':
                resultado = n1 * n2;
                System.out.println(resultado);
                break;
            case '/':
                if (n2 != 0) {
                    resultado = n1 / n2;
                    System.out.println(resultado);
                } else {
                    System.out.println("Erro: Divisão por zero");
                }
                break;
            default:
                System.out.println("Operação inválida");
                break;
        }

        leitor.close();
    }
}