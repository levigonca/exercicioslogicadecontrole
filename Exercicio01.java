import java.util.*;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 5; i++) {
            System.out.println("Grupo " + i + ":");
            int[] valores = new int[4];
            for (int j = 0; j < 4; j++) {
                System.out.print("Digite o valor " + (j + 1) + ": ");
                valores[j] = sc.nextInt();
            }

            System.out.println("Ordem lida: " + Arrays.toString(valores));
            Arrays.sort(valores);
            System.out.println("Ordem crescente: " + Arrays.toString(valores));

            int[] decrescente = valores.clone();
            for (int j = 0; j < decrescente.length / 2; j++) {
                int temp = decrescente[j];
                decrescente[j] = decrescente[decrescente.length - 1 - j];
                decrescente[decrescente.length - 1 - j] = temp;
            }
            System.out.println("Ordem decrescente: " + Arrays.toString(decrescente));
            System.out.println();
        }
        sc.close();
    }
}
