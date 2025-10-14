import java.util.*;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] candidatos = new int[5]; // idx 1..4 candidatos, idx 5 nulos, idx 6 brancos (usar mapeamento)
        int votos1=0,votos2=0,votos3=0,votos4=0,votosNulos=0,votosBrancos=0;
        int total = 0;

        while (true) {
            System.out.print("Digite voto (1-4 candidatos, 5 nulo, 6 branco, 0 terminar): ");
            int v = sc.nextInt();
            if (v == 0) break;
            switch (v) {
                case 1: votos1++; break;
                case 2: votos2++; break;
                case 3: votos3++; break;
                case 4: votos4++; break;
                case 5: votosNulos++; break;
                case 6: votosBrancos++; break;
                default: System.out.println("Código inválido, ignorado.");
            }
            total++;
        }

        System.out.println("Resultados:");
        System.out.println("Candidato 1: " + votos1);
        System.out.println("Candidato 2: " + votos2);
        System.out.println("Candidato 3: " + votos3);
        System.out.println("Candidato 4: " + votos4);
        System.out.println("Votos nulos: " + votosNulos);
        System.out.println("Votos brancos: " + votosBrancos);
        System.out.printf("Percentual nulos: %.2f%%%n", (total>0? votosNulos*100.0/total : 0.0));
        System.out.printf("Percentual brancos: %.2f%%%n", (total>0? votosBrancos*100.0/total : 0.0));
        sc.close();
    }
}
