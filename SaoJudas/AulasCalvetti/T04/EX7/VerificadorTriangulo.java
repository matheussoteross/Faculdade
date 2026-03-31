import java.util.Scanner;

public class VerificadorTriangulo {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double a;
        double b;
        double c;

        a = leitor.nextDouble();
        b = leitor.nextDouble();
        c = leitor.nextDouble();

        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Os valores podem formar um triângulo");
        } else {
            System.out.println("Os valores não podem formar um triângulo");
        }

        leitor.close();
    }
}