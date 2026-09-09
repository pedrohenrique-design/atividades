import java.util.Scanner;

public class teste {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        tabuada tabuada1 = new tabuada();
        System.out.println("escolha um numero: ");
        long numero = entrada.nextInt();
        tabuada1.mostratabuada(numero);
        entrada.close();

    }
}
