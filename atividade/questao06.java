package atividade;
import java.util.Scanner;
public class questao06 {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        System.out.print("escolha o tipo de combustivel G - gasolina  A - alcool: ");
        String combustivel = entrada.nextLine();
        System.out.println("quantos litros que por: ");
        double quantidade = entrada.nextDouble();
        
        switch (combustivel) {
            case "G":
              double valor =  quantidade * 5.50;
              System.out.println("valor a ser pago e" + valor);
                break;
            case "A":
                double valor2 =  quantidade * 4;
                System.out.println("valor a ser pago e" + valor2);
                break;
            default:
                break;
        }
    }
}
