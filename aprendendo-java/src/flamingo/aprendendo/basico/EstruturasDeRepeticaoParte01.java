package flamingo.aprendendo.basico;

import java.util.Scanner;

public class EstruturasDeRepeticaoParte01 {
    public static void main(String[] args) {
        //for
        //while
        //do while

        // contador = contador + 1
        // contador += 1;
        // contador++
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero para descobrir a tabuada: ");
        int numero = 10;
        for(int  i = 1; i <= 10; i++) {
            System.out.println(numero + "X" + i + " = " + (numero * i));
        }

    }
}
