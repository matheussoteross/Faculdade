import java.util.Scanner;

public class VerificadorPermissoes {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int anoNascimento;
        int anoAtual;
        int idade;

        anoNascimento = leitor.nextInt();
        anoAtual = leitor.nextInt();

        idade = anoAtual - anoNascimento;

        if (idade >= 16) {
            System.out.println("Pode votar");
        }

        if (idade >= 18) {
            System.out.println("Pode dirigir");
        }

        leitor.close();
    }
}