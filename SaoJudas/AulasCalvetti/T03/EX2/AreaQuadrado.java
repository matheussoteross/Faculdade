import java.util.Scanner;

public class AreaQuadrado {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double lado;
        double area;

        lado = leitor.nextDouble();

        area = Math.pow(lado, 2);

        System.out.println(area);

        leitor.close();
    }
}