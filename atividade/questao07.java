package atividade;
import java.util.Scanner;
public class questao07 {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        System.out.println("escolha um numero: ");
        int num = entrada.nextInt();
        for (int i = 0; i <11 ; i++ ){
            System.out.println(num + " x "+ i + " = " + (num * i));
        }
    }
}
