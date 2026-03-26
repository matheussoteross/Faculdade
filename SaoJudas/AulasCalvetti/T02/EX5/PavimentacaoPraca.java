import java.util.Scanner;

public class PavimentacaoPraca {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double raio;
        double valorMetroQuadrado;
        double area;
        double custoTotal;

        raio = leitor.nextDouble();
        valorMetroQuadrado = leitor.nextDouble();

        area = Math.PI * Math.pow(raio, 2);
        custoTotal = area * valorMetroQuadrado;

        System.out.println(area);
        System.out.println(custoTotal);

        leitor.close();
    }
}