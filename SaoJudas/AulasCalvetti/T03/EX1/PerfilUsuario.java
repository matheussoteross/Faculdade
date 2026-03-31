import java.util.Scanner;

public class PerfilUsuario {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        String nome;
        int idade;
        double altura;

        nome = leitor.nextLine();
        idade = leitor.nextInt();
        leitor.nextLine();
        altura = leitor.nextDouble();

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);

        leitor.close();
    }
}