package faccatJaison;

import java.util.Scanner;

public class Exerciciofaccat05 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Programa antecessor:");
        System.out.println("Digite um valor para saber o seu antecessor");

        int numero = teclado.nextInt();
        int antecessor = numero -1;

        System.out.println("O antecessor é:" + antecessor);
        teclado.close();

    }
}
