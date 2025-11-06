import java.util.Scanner;

public class ReajusteSalarial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o salário atual do colaborador: ");
        double salario = sc.nextDouble();
        double percentual = 0;

        if (salario <= 280.00) {
            percentual = 0.20;
        } else if (salario > 280.00 && salario <= 700.00) {
            percentual = 0.15;
        } else if (salario > 700.00 && salario <= 1500.00) {
            percentual = 0.10;
        } else {
            percentual = 0.05;
        }

        double aumento = salario * percentual;
        double novoSalario = salario + aumento;

        System.out.println("Salário antes do reajuste: R$ " + salario);
        System.out.println("Percentual de aumento aplicado: " + (percentual * 100) + "%");
        System.out.println("Valor do aumento: R$ " + aumento);
        System.out.println("Novo salário após o aumento: R$ " + novoSalario);

        sc.close();
    }
}
