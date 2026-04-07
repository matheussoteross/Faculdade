import java.util.Scanner;

public class ClassificacaoIMC {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double peso;
        double altura;
        double imc;

        peso = leitor.nextDouble();
        altura = leitor.nextDouble();

        imc = peso / Math.pow(altura, 2);

        if (imc < 18.5) {
            System.out.println("Abaixo do peso");
        } else if (imc <= 24.9) {
            System.out.println("Peso normal");
        } else if (imc <= 29.9) {
            System.out.println("Sobrepeso");
        } else if (imc <= 34.9) {
            System.out.println("Obesidade Grau I");
        } else if (imc <= 39.9) {
            System.out.println("Obesidade Grau II");
        } else {
            System.out.println("Obesidade Grau III");
        }

        leitor.close();
    }
}