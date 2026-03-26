import java.util.Scanner;

public class ConversorMoeda {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double reais;
        double cotacaoDolar;
        double dolares;

        reais = leitor.nextDouble();
        cotacaoDolar = leitor.nextDouble();

        dolares = reais / cotacaoDolar;

        System.out.println(dolares);

        leitor.close();
    }
}