import java.util.Scanner;

public class PostoCombustivel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o tipo de combustível (A - Álcool, G - Gasolina): ");
        String tipo = sc.next().toUpperCase();

        System.out.print("Digite a quantidade de litros: ");
        double litros = sc.nextDouble();

        double precoLitro = 0;
        double desconto = 0;

        if (tipo.equals("A")) {
            precoLitro = 1.90;
            if (litros <= 25) {
                desconto = 0.035;
            } else {
                desconto = 0.053;
            }
        } else if (tipo.equals("G")) {
            precoLitro = 2.50;
            if (litros <= 35) {
                desconto = 0.04;
            } else {
                desconto = 0.06;
            }
        } else {
            System.out.println("combustível não presta KKKKK.");
            sc.close();
            return;
        }

        double totalSemDesconto = precoLitro * litros;
        double valorDesconto = totalSemDesconto * desconto;
        double totalComDesconto = totalSemDesconto - valorDesconto;

        System.out.println("Tipo de combustível: " + (tipo.equals("A") ? "Álcool" : "Gasolina"));
        System.out.println("Litros: " + litros);
        System.out.println("Preço por litro: R$ " + precoLitro);
        System.out.println("Desconto aplicado: " + (desconto * 100) + "%");
        System.out.println("Valor a pagar: R$ " + totalComDesconto);

        sc.close();
    }
}
