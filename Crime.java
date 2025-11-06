import java.util.Scanner;

public class Crime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] perguntas = {
            "Telefonou para a vítima?",
            "Esteve no local do crime?",
            "Mora perto da vítima?",
            "Devia para a vítima?",
            "Já trabalhou com a vítima?",
            "Foi vista nas proximidades no dia do crime?",
            "Possui algum objeto da vítima?",
            "Tentou fugir após o crime?"
        };

        int respostasPositivas = 0;

        for (int i = 0; i < perguntas.length; i++) {
            System.out.print(perguntas[i] + " (s/n): ");
            String resposta = sc.next().toLowerCase();
            if (resposta.equals("s")) {
                respostasPositivas++;
            }
        }

        System.out.println("Classificação: ");
        if (respostasPositivas == 2) {
            System.out.println("Suspeita");
        } else if (respostasPositivas >= 3 && respostasPositivas <= 4) {
            System.out.println("Cúmplice");
        } else if (respostasPositivas >= 5) {
            System.out.println("Assassino");
        } else {
            System.out.println("Inocente");
        }

        sc.close();
    }
}
