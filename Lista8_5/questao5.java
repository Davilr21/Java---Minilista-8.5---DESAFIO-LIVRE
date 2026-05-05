package Lista8_5;

import java.util.Scanner;

public class questao5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double popA = 50000;
        double popB = 150000;
        double taxaA;
        int anos = 0;

        System.out.print("Digite a taxa de crescimento da cidade A (%): ");
        taxaA = sc.nextDouble();

        while (popA < popB) {
            anos++;

            popA = popA * (1 + taxaA / 100);
            popB = popB * (1 + 1.5 / 100);

            double diferenca = popB - popA;

            if (diferenca < 10000 || anos % 5 == 0) {
                System.out.println("Atenção: Cidades se aproximando em tamanho!");
            }

            System.out.println("Ano: " + anos);
            System.out.println("População A: " + (int) popA);
            System.out.println("População B: " + (int) popB);
        }

        System.out.println("A cidade A alcançou ou ultrapassou a cidade B em " + anos + " anos.");

        sc.close();
    }
}
