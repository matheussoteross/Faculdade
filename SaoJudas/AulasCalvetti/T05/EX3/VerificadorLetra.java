import java.util.Scanner;

public class VerificadorLetra {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        char letra;

        letra = leitor.next().toLowerCase().charAt(0);

        switch (letra) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("Vogal");
                break;
            default:
                if (Character.isLetter(letra)) {
                    System.out.println("Consoante");
                } else {
                    System.out.println("Não é uma letra");
                }
                break;
        }

        leitor.close();
    }
}