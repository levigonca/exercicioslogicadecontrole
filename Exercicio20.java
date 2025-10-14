import java.util.*;

public class Exercicio20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opc;
        do {
            System.out.println("Menu:");
            System.out.println("1 - Média aritmética (2 notas)");
            System.out.println("2 - Média ponderada (3 notas e pesos)");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opc = sc.nextInt();

            switch (opc) {
                case 1:
                    System.out.print("Nota 1: ");
                    double n1 = sc.nextDouble();
                    System.out.print("Nota 2: ");
                    double n2 = sc.nextDouble();
                    System.out.println("Média: " + ((n1 + n2) / 2.0));
                    break;
                case 2:
                    System.out.print("Nota 1: "); double a = sc.nextDouble();
                    System.out.print("Peso 1: "); double pa = sc.nextDouble();
                    System.out.print("Nota 2: "); double b = sc.nextDouble();
                    System.out.print("Peso 2: "); double pb = sc.nextDouble();
                    System.out.print("Nota 3: "); double c = sc.nextDouble();
                    System.out.print("Peso 3: "); double pc = sc.nextDouble();
                    double somaPesos = pa + pb + pc;
                    double mediaPonder = (a*pa + b*pb + c*pc) / (somaPesos == 0 ? 1 : somaPesos);
                    System.out.println("Média ponderada: " + mediaPonder);
                    break;
                case 3:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
            System.out.println();
        } while (opc != 3);
        sc.close();
    }
}
