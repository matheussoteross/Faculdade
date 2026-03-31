import java.util.Scanner;

public class CalculoIMC {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double peso;
        double altura;
        double imc;

        peso = leitor.nextDouble();
        altura = leitor.nextDouble();

        imc = peso / Math.pow(altura, 2);

        System.out.println(imc);

        leitor.close();
    }
}