import java.util.Scanner;

public class ClassificaNadador {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int idade;

        idade = leitor.nextInt();

        if (idade >= 5 && idade <= 10) {
            System.out.println("Infantil");
        } else if (idade >= 11 && idade <= 17) {
            System.out.println("Juvenil");
        } else if (idade >= 18) {
            System.out.println("Sênior");
        } else {
            System.out.println("Idade fora das categorias");
        }

        leitor.close();
    }
}