import java.util.*;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Valor do carro: ");
        double valor = sc.nextDouble();

        double avista = valor * 0.8;
        System.out.printf("À vista (20%% desconto): R$ %.2f%n", avista);
        System.out.println("\nTabela de parcelamento:");
        int[] parcelas = {6,12,18,24,30,36,42,48,54,60};
        double[] acrescimos = {3,6,9,12,15,18,21,24,27,30};

        for (int i = 0; i < parcelas.length; i++) {
            double precoFinal = valor * (1 + acrescimos[i]/100);
            double valorParcela = precoFinal / parcelas[i];
            System.out.printf("%d parcelas - Acréscimo %.0f%% - Preço final: R$ %.2f - Parcela: R$ %.2f%n",
                    parcelas[i], acrescimos[i], precoFinal, valorParcela);
        }
        sc.close();
    }
}
