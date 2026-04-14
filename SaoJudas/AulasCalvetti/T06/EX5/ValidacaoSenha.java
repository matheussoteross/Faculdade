import java.util.Scanner;

public class ValidacaoSenha {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int senhaCorreta = 2026;
        int tentativa;
        boolean acertou = false;

        // Laço que permite até 3 repetições
        for (int i = 1; i <= 3; i++) {
            System.out.print("Digite a senha (tentativa " + i + " de 3): ");
            tentativa = leitor.nextInt();

            if (tentativa == senhaCorreta) {
                acertou = true;
                break; // Sai do laço imediatamente se acertar
            } else {
                if (i < 3) {
                    System.out.println("Senha incorreta!");
                }
            }
        }

        // Verificação final fora do laço
        if (acertou) {
            System.out.println("Acesso Permitido!");
        } else {
            System.out.println("Terminal Bloqueado!");
        }

        leitor.close();
    }
}