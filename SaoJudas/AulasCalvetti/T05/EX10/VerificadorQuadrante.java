import java.util.Scanner;

public class VerificadorQuadrante {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double x;
        double y;

        System.out.print("Digite a coordenada X: ");
        x = leitor.nextDouble();
        System.out.print("Digite a coordenada Y: ");
        y = leitor.nextDouble();

        if (x == 0 && y == 0) {
            System.out.println("Origem (0,0)");
        } else if (x == 0) {
            System.out.println("Sobre o eixo Y");
        } else if (y == 0) {
            System.out.println("Sobre o eixo X");
        } else if (x > 0 && y > 0) {
            System.out.println("Quadrante I");
        } else if (x < 0 && y > 0) {
            System.out.println("Quadrante II");
        } else if (x < 0 && y < 0) {
            System.out.println("Quadrante III");
        } else {
            System.out.println("Quadrante IV");
        }

        leitor.close();
    }
}