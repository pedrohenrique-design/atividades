import java.util.Scanner;

public class teste {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        calculadora tabuada1 = new calculadora();
        System.out.println("escolha um numero: ");
        long numero = entrada.nextInt();
        tabuada1.mostratabuada(numero);
        entrada.close();

    }
}
