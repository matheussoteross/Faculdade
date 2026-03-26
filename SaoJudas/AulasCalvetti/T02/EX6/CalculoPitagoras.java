import java.util.Scanner;

public class CalculoPitagoras {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double cateto1;
        double cateto2;
        double hipotenusa;

        cateto1 = leitor.nextDouble();
        cateto2 = leitor.nextDouble();

        hipotenusa = Math.sqrt(Math.pow(cateto1, 2) + Math.pow(cateto2, 2));

        System.out.println(hipotenusa);

        leitor.close();
    }
}