import java.util.Scanner;

public class CategoriaNadador {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int idade;

        idade = leitor.nextInt();

        if (idade >= 18) {
            System.out.println("Categoria Adulta");
        }

        leitor.close();
    }
}