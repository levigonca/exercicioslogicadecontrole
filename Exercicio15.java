import java.util.*;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 10;

        int contSim = 0, contNao = 0, mulheresSim = 0, homens = 0, homensNao = 0;

        for (int i = 1; i <= total; i++) {
            System.out.print("Pessoa " + i + " - Sexo (M/F): ");
            char sexo = sc.next().toUpperCase().charAt(0);
            System.out.print("Resposta (S/N): ");
            char resp = sc.next().toUpperCase().charAt(0);

            if (resp == 'S') contSim++;
            else if (resp == 'N') contNao++;

            if (sexo == 'F' && resp == 'S') mulheresSim++;
            if (sexo == 'M') {
                homens++;
                if (resp == 'N') homensNao++;
            }
        }

        double percHomensNao = (homens>0)? (homensNao * 100.0 / homens) : 0.0;

        System.out.println("Número de 'sim': " + contSim);
        System.out.println("Número de 'não': " + contNao);
        System.out.println("Número de mulheres que responderam 'sim': " + mulheresSim);
        System.out.printf("Percentual de homens que responderam 'não' entre os homens: %.2f%%%n", percHomensNao);
        sc.close();
    }
}
