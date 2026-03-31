import java.util.Scanner;

public class ConversorReaisDolares {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double reais;
        double dolares;
        double cotacaoFixa = 5.00;

        reais = leitor.nextDouble();

        dolares = reais / cotacaoFixa;

        System.out.println(dolares);

        leitor.close();
    }
}