import java.util.Scanner;

public class ConversorTempo {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int totalSegundos;
        int horas;
        int minutos;
        int segundosRestantes;

        totalSegundos = leitor.nextInt();

        horas = totalSegundos / 3600;
        minutos = (totalSegundos % 3600) / 60;
        segundosRestantes = totalSegundos % 60;

        System.out.println(horas + "h " + minutos + "m " + segundosRestantes + "s");

        leitor.close();
    }
}