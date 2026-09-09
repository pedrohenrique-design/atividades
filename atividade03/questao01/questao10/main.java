package atividade03.questao01.questao10;

class DivisaoPorZeroException extends Exception {

    public DivisaoPorZeroException(String mensagem) {
        super(mensagem);
    }
}

public class main {

    public static double dividir(double numero1, double numero2)
            throws DivisaoPorZeroException {

        if (numero2 == 0) {
            throw new DivisaoPorZeroException("Não é possível dividir por zero.");
        }

        return numero1 / numero2;
    }

    public static void main(String[] args) {

        try {
            double resultado = dividir(10, 0);
            System.out.println("Resultado: " + resultado);

        } catch (DivisaoPorZeroException e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("Operação finalizada.");
        }
    }
}
