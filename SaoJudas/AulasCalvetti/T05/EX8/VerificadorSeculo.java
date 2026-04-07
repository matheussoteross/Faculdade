import java.util.Scanner;

public class VerificadorSeculo {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int ano;

        ano = leitor.nextInt();

        if (ano >= 1901 && ano <= 2000) {
            System.out.println("Século XX");
        } else if (ano >= 2001 && ano <= 2100) {
            System.out.println("Século XXI");
        } else {
            System.out.println("Outro século");
        }

        leitor.close();
    }
}