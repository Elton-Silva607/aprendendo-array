package flamingo.aprendendo.introducao;

public class TiposPrimitivos {

    public static void main(String[] args) {
        // byte : -128 a 127
        // short : -32.768 a 32.767
        short idade = 130;
        int municipio = 114000000;
        long contaBancaria = 999999999999L;
        float salario = 15000.66f;
        double salarioExtra = 25000.50;
        char primeiraLetraDoNome = 'E';
        boolean vaiEstudarNasFerias = false;

        System.out.println("Minha idade é " + idade);
        System.out.println("São Paulo (SP): Mais de " + municipio + " milhões de moradores.");
        System.out.println("Minha conta bancaria daqui a 5 anos " + contaBancaria);
        System.out.println("Meu salario é " + salario);
        System.out.println("Primeira letra do nome é " + primeiraLetraDoNome);
        System.out.println("Voce vai estudar nas ferias " + vaiEstudarNasFerias);
    }
}
