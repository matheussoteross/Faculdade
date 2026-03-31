import java.util.Scanner;

public class MediaNotas {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double nota1;
        double nota2;
        double nota3;
        double media;

        nota1 = leitor.nextDouble();
        nota2 = leitor.nextDouble();
        nota3 = leitor.nextDouble();

        media = (nota1 + nota2 + nota3) / 3;

        System.out.printf("%.2f", media);

        leitor.close();
    }
}