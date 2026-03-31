import java.util.Scanner;

public class OrdenacaoCrescente {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double a;
        double b;
        double c;
        double aux;

        a = leitor.nextDouble();
        b = leitor.nextDouble();
        c = leitor.nextDouble();

        if (a > b) {
            aux = a;
            a = b;
            b = aux;
        }

        if (a > c) {
            aux = a;
            a = c;
            c = aux;
        }

        if (b > c) {
            aux = b;
            b = c;
            c = aux;
        }

        System.out.println(a + ", " + b + ", " + c);

        leitor.close();
    }
}