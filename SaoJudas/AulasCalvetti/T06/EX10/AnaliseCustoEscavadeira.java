
public class AnaliseCustoEscavadeira {
    public static void main(String[] args) {
        // Valores iniciais
        double valorMercado = 500000.00;
        double custoManutencaoAnoAtual = 150000.00; // Erro no enunciado original? 
        // Nota: O enunciado diz 15.000, mas para uma máquina de 500k, 
        // vamos seguir os 15.000,00 literais conforme solicitado.
        
        double manutencaoFixaInicial = 15000.00;
        double custoManutencaoAcumulado = 0;
        int anos = 0;

        System.out.println("--- Simulação de Depreciação vs. Manutenção ---");
        System.out.printf("%-5s | %-15s | %-15s%n", "Ano", "Valor Mercado", "Manut. Acumulada");
        System.out.println("------------------------------------------------");

        while (custoManutencaoAcumulado <= valorMercado) {
            anos++;

            // 1. Calcula manutenção do ano e acumula
            // No primeiro ano é 15k, nos seguintes aumenta 5k
            double manutencaoDesteAno = manutencaoFixaInicial + (anos - 1) * 5000.00;
            custoManutencaoAcumulado += manutencaoDesteAno;

            // 2. Calcula depreciação (Cai 12% = sobra 88% do valor anterior)
            valorMercado = valorMercado * 0.88;

            // Exibe o status de cada ano para acompanhamento
            System.out.printf("%-5d | R$ %-12.2f | R$ %-12.2f%n", anos, valorMercado, custoManutencaoAcumulado);
        }

        System.out.println("------------------------------------------------");
        System.out.println("Resultado: O custo acumulado de manutenção ultrapassará");
        System.out.println("o valor de mercado no ano: " + anos);
        
    }
}