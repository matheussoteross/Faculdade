import java.util.Scanner;

public class DecomposicaoCedulas {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int valor;
        int resto;
        
        int notas100, notas50, notas20, notas10, notas5, notas2, moedas1;

        System.out.print("Digite o valor: ");
        valor = leitor.nextInt();

        // Cálculo de cada nota usando divisão e resto
        notas100 = valor / 100;
        resto = valor % 100;

        notas50 = resto / 50;
        resto = resto % 50;

        notas20 = resto / 20;
        resto = resto % 20;

        notas10 = resto / 10;
        resto = resto % 10;

        notas5 = resto / 5;
        resto = resto % 5;

        notas2 = resto / 2;
        moedas1 = resto % 2;

        // Exibição dos resultados
        System.out.println("Notas de 100: " + notas100);
        System.out.println("Notas de 50: " + notas50);
        System.out.println("Notas de 20: " + notas20);
        System.out.println("Notas de 10: " + notas10);
        System.out.println("Notas de 5: " + notas5);
        System.out.println("Notas de 2: " + notas2);
        System.out.println("Moedas de 1: " + moedas1);

        leitor.close();
    }
}