package atividade03.questao01;
import  java.util.Scanner;;
public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite um numero: ");
        int n1 = sc.nextInt();
        System.out.println("digite outro numero: ");
        int n2 = sc.nextInt();

        try {
            int divi = n1 / n2;
            System.out.println("resultado" + divi);
        }catch(ArithmeticException erro){
            System.out.println("o segundo numero nao pode ser zero");

        }
        
        
    }

    
}
