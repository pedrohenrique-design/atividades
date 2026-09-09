package atividade03.questao01.questao4;
import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite um numero: ");
        String n1 = sc.nextLine();
        System.out.println("digite outro numero: ");
        String n2 = sc.nextLine();

        int num = Integer.parseInt(n1);
        int num2 = Integer.parseInt(n2);

        try{
            System.out.println(n1);
        }catch(NumberFormatException e){
            System.out.println("digite apenas numeros ");
        }

        
        try {
            int divi = num/ num2;
            System.out.println("resultado" + divi);
        }catch(ArithmeticException erro){
            System.out.println("o segundo numero nao pode ser zero");
    }
}
