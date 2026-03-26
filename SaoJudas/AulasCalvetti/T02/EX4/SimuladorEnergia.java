import java.util.Scanner;

public class SimuladorEnergia {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double potenciaWatts;
        double horasPorDia;
        double precoKwh;
        double consumoMensalKwh;
        double custoMensal;

        potenciaWatts = leitor.nextDouble();
        horasPorDia = leitor.nextDouble();
        precoKwh = leitor.nextDouble();

        consumoMensalKwh = (potenciaWatts * horasPorDia * 30) / 1000;
        custoMensal = consumoMensalKwh * precoKwh;

        System.out.printf("%.2f", custoMensal);

        leitor.close();
    }
}