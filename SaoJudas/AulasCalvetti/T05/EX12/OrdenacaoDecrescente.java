import java.util.Scanner;

public class OrdenacaoDecrescente {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int a, b, c, aux;

        System.out.println("Digite três números inteiros:");
        a = leitor.nextInt();
        b = leitor.nextInt();
        c = leitor.nextInt();

        // Compara A com B: se A for menor, eles trocam de lugar
        if (a < b) {
            aux = a;
            a = b;
            b = aux;
        }

        // Compara A com C: se A for menor, eles trocam de lugar
        if (a < c) {
            aux = a;
            a = c;
            c = aux;
        }

        // Compara B com C: se B for menor, eles trocam de lugar
        if (b < c) {
            aux = b;
            b = c;
            c = aux;
        }

        System.out.println("Ordem decrescente: " + a + ", " + b + ", " + c);

        leitor.close();
    }
}