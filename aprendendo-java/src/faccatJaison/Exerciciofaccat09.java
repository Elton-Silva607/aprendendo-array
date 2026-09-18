package faccatJaison;

import java.util.Scanner;
public class Exerciciofaccat09 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o salário mensal atual: ");
        double salario = sc.nextDouble();

        System.out.println("Digite o  percentual de reajuste: ");
        double percentual = sc.nextDouble();

        double novoSalario = salario + (salario*percentual/100);

        System.out.println("O novo salario é:" + novoSalario);

        sc.close();

    }
}
