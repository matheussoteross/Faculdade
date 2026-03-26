import java.util.Scanner;

public class MonitoramentoVelocidade {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double distancia;
        double tempo;
        double velocidadeMedia;

        System.out.print("Digite a distância percorrida (km): ");
        distancia = leitor.nextDouble();

        System.out.print("Digite o tempo gasto (horas): ");
        tempo = leitor.nextDouble();

        velocidadeMedia = distancia / tempo;

        System.out.println("A velocidade média é: " + velocidadeMedia + " km/h");

        leitor.close();
    }
}