import java.util.*;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int soma = 0, cont = 0;
        while (true) {
            System.out.print("Digite uma idade (0 para terminar): ");
            int idade = sc.nextInt();
            if (idade == 0) break;
            soma += idade;
            cont++;
        }

        if (cont > 0) System.out.printf("Média das idades: %.2f%n", (double)soma/cont);
        else System.out.println("Nenhuma idade informada.");
        sc.close();
    }
}
