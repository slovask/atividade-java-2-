import java.util.Scanner;

public class FolhaPagamento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe o valor da sua hora: ");
        double valorHora = sc.nextDouble();

        System.out.print("Informe a quantidade de horas trabalhadas no mês: ");
        double horas = sc.nextDouble();

        double salarioBruto = valorHora * horas;
        double inss = salarioBruto * 0.10;
        double fgts = salarioBruto * 0.11;

        double ir = 0;

        if (salarioBruto <= 1518) {
            ir = 0;
        } else if (salarioBruto <= 2700) {
            ir = salarioBruto * 0.05;
        } else if (salarioBruto <= 3400) {
            ir = salarioBruto * 0.10;
        } else {
            ir = salarioBruto * 0.20;
        }

        double totalDescontos = ir + inss;
        double salarioLiquido = salarioBruto - totalDescontos;

        System.out.println("Salário Bruto: R$ " + salarioBruto);
        System.out.println("(-) IR: R$ " + ir);
        System.out.println("(-) INSS: R$ " + inss);
        System.out.println("FGTS (empresa): R$ " + fgts);
        System.out.println("Total de descontos: R$ " + totalDescontos);
        System.out.println("Salário Líquido: R$ " + salarioLiquido);

        sc.close();
    }
}
