import java.util.*;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double somaSalarios = 0;
        int cont = 0;
        int maiorIdade = Integer.MIN_VALUE;
        int menorIdade = Integer.MAX_VALUE;
        int mulheresSalarioAte200 = 0;

        double menorSalario = Double.MAX_VALUE;
        int idadeMenorSalario = 0;
        char sexoMenorSalario = ' ';
        double salarioPessoa = 0;

        while (true) {
            System.out.print("Idade (negativa para terminar): ");
            int idade = sc.nextInt();
            if (idade < 0) break;
            System.out.print("Sexo (M/F): ");
            char sexo = sc.next().toUpperCase().charAt(0);
            System.out.print("Salário: ");
            double salario = sc.nextDouble();

            somaSalarios += salario;
            cont++;

            if (idade > maiorIdade) maiorIdade = idade;
            if (idade < menorIdade) menorIdade = idade;

            if (sexo == 'F' && salario <= 200.0) mulheresSalarioAte200++;

            if (salario < menorSalario) {
                menorSalario = salario;
                idadeMenorSalario = idade;
                sexoMenorSalario = sexo;
                salarioPessoa = salario;
            }
        }

        if (cont > 0) {
            System.out.printf("Média dos salários: R$ %.2f%n", somaSalarios/cont);
            System.out.println("Maior idade: " + maiorIdade);
            System.out.println("Menor idade: " + menorIdade);
            System.out.println("Mulheres com salário até R$200: " + mulheresSalarioAte200);
            System.out.println("Dados da pessoa com menor salário: Idade=" + idadeMenorSalario +
                    ", Sexo=" + sexoMenorSalario + ", Salário=R$ " + String.format("%.2f", salarioPessoa));
        } else {
            System.out.println("Nenhum dado informado.");
        }
        sc.close();
    }
}
