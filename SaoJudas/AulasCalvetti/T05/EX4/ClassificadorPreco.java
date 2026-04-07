import java.util.Scanner;

public class ClassificadorPreco {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double preco;

        preco = leitor.nextDouble();

        if (preco <= 50) {
            System.out.println("Barato");
        } else if (preco <= 100) {
            System.out.println("Médio");
        } else {
            System.out.println("Caro");
        }

        leitor.close();
    }
}