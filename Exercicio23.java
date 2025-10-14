import java.util.*;

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opc;
        do {
            System.out.println("Menu:");
            System.out.println("1 - Novo salário (reajuste por faixa)");
            System.out.println("2 - Férias (salário + 1/3)");
            System.out.println("3 - Décimo terceiro (proporcional)");
            System.out.println("4 - Sair");
            System.out.print("Opção: ");
            opc = sc.nextInt();

            switch (opc) {
                case 1:
                    System.out.print("Salário atual: R$ ");
                    double sal = sc.nextDouble();
                    double novo;
                    if (sal <= 300) novo = sal * 1.5; // exemplo: 50%?
                    else if (sal <= 600) novo = sal * 1.3;
                    else if (sal <= 900) novo = sal * 1.2;
                    else novo = sal * 1.1;
                    // Obs: valores de percentuais podem ser ajustados conforme enunciado da sua lista.
                    System.out.printf("Novo salário: R$ %.2f%n", novo);
                    break;
                case 2:
                    System.out.print("Salário: R$ ");
                    double s = sc.nextDouble();
                    System.out.printf("Valor das férias: R$ %.2f%n", s + s/3.0);
                    break;
                case 3:
                    System.out.print("Salário: R$ ");
                    double sal13 = sc.nextDouble();
                    System.out.print("Meses trabalhados (1-12): ");
                    int meses = sc.nextInt();
                    if (meses < 0) meses = 0;
                    if (meses > 12) meses = 12;
                    System.out.printf("Décimo terceiro proporcional: R$ %.2f%n", sal13 * meses / 12.0);
                    break;
                case 4:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
            System.out.println();
        } while (opc != 4);
        sc.close();
    }
}
