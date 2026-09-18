package faccatJaison;

import java.util.Scanner;

public class Exerciciofaccat06 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Programa sucessor:");
        System.out.println("Digite um valor para saber o seu sucessor");

        int numero = teclado.nextInt();
        int antecessor = numero +1;

        System.out.println("O sucessor é:" + antecessor);
        teclado.close();
    }
}
