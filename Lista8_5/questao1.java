package Lista8_5;

import java.util.Scanner;

public class questao1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero, passos = 0, resultado;

        do {

            System.out.println("Digite um número inteiro: ");
            numero = sc.nextInt();

            if (numero % 2 == 0) {
                resultado = numero / 2;
                passos += 1;
                System.out.println(resultado);
            } else {
                resultado = numero * 3 + 1;
                passos += 2;
                System.out.println(resultado);
            }
        } while (numero != 1);

        System.out.println("Passoa matemáticos necessários: " + passos);
        sc.close();
    }
}
