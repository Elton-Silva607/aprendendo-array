package flamingo.aprendendo.basico.exercicioarray;

import javax.swing.*;

public class Ex002 {
    static void main(String[] args) {

        int[] idades = new int[6];

        for(int i = 0; i < idades.length; i++) {
            String entrada = JOptionPane.showInputDialog("Digite a", + (i + 1) + "° idade:");
            idades[i] = Integer.parseInt(entrada);
        }

        int soma = 0;
        StringBuilder resultado = new StringBuilder();

        for(int idade : idades) {
           resultado.append(idade).append("anos\n");
            soma += idade;
        }
        resultado.append("\nSoma total das idades: ").append(soma);
        resultado.append("\nMédia das idades: ").append(soma / (double) idades.length);

        JOptionPane.showMessageDialog(null,resultado.toString());
    }
}
