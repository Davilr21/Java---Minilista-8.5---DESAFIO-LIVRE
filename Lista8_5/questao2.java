package Lista8_5;

import java.util.Scanner;

public class questao2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = 0, b = 1, prox, soma = 0;

        do {
            prox = a + b;

            if (prox % 2 != 0 && prox % 3 == 0) {
                soma += prox;
            }
            a = b;
            b = prox;
        } while (prox < 5000);

        System.out.println("Soma final: " + soma);
        sc.close();
    }
}
