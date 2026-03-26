import java.util.Scanner;

public class VolumeSilo {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double raio;
        double altura;
        double volume;

        raio = leitor.nextDouble();
        altura = leitor.nextDouble();

        volume = Math.PI * Math.pow(raio, 2) * altura;

        System.out.println(volume);

        leitor.close();
    }
}