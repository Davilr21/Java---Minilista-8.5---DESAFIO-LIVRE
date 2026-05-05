package Lista8_5;

import java.util.Scanner;

public class questao3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double not1, not2, not3, maior, menor, meio, soma, media;


        System.out.println("Digite 1° nota: ");
        not1 = sc.nextDouble();

        while (not1 >= 0) {
            System.out.println("Digite 2° nota: ");
            not2 = sc.nextDouble();
            System.out.println("Digite 3° nota: ");
            not3 = sc.nextDouble();


            if (not1 > not2 && not1 > not3) {
                maior = not1;
            } else {
                if (not2 > not1 && not2 > not3) {
                    maior = not2;
                } else {
                    maior = not3;
                }
            }

            if (not1 < not2 && not1 < not3) {
                menor = not1;
            } else {
                if (not2 < not1 && not2 < not3) {
                    menor = not2;
                } else {
                    menor = not3;
                }
            }

            if (maior == not1 && menor == not2) {
                meio = not3;
            } else {
                if (maior == not2 && menor == not3) {
                    meio = not1;
                } else {
                    meio = not2;
                }
            }

            maior *= 5;
            menor *= 2;
            meio *= 3;
            soma = maior + menor + meio;
            media = soma / 3;


            if (media >= 7 && maior > 4 && menor > 4 && meio > 4) {
                System.out.println("Aprovado Especial");
            } else {
                System.out.println("Não se qualificou");
            }

            System.out.println("Digite 1° nota: ");

            not1 = sc.nextDouble();

        }
        sc.close();
    }
}
