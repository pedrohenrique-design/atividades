package atividade;
import java.util.Scanner;
public class questao02 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("digite um numero: ");
        int num = entrada.nextInt();
        if (num % 2 == 0) {
            System.out.println("seu numero e par");
        }else{
            System.out.println("seu numero e impar");
        }
       
    }
}
