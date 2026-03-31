import java.util.Scanner;

public class ResultadoEscolarSemElse {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double nota1;
        double nota2;
        double media;

        nota1 = leitor.nextDouble();
        nota2 = leitor.nextDouble();

        media = (nota1 + nota2) / 2;

        if (media >= 6.0) {
            System.out.println("Aprovado");
        }

        if (media < 6.0) {
            System.out.println("Exame");
        }

        leitor.close();
    }
}