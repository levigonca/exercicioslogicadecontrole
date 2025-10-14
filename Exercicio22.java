import java.util.*;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double somaAlturas = 0;
        int cont = 0;

        while (true) {
            System.out.print("Idade (<=0 para encerrar): ");
            int idade = sc.nextInt();
            if (idade <= 0) break;
            System.out.print("Altura (m): ");
            double altura = sc.nextDouble();

            if (idade > 50) {
                somaAlturas += altura;
                cont++;
            }
        }

        if (cont > 0) System.out.printf("Média das alturas (idade > 50): %.2f m%n", somaAlturas/cont);
        else System.out.println("Nenhuma pessoa com mais de 50 anos foi informada.");
        sc.close();
    }
}
