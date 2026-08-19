package atividade;
import java.util.Scanner;
public class questao03 {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        System.out.println("digite um numero: ");
        int mum1 = entrada.nextInt();
        System.out.println("digite outro numero: ");
        int mum2 = entrada.nextInt();
        System.out.println("digite mais um numero: ");
        int mum3 = entrada.nextInt();

        
        if (mum1 > mum2 && mum1 > mum3) {
            System.out.println("o maior e "+ mum1);
            
        }else if (mum2 > mum1 && mum2 > mum3){
            System.out.println("o maior e "+ mum2);
        }else{
            System.out.println("o maior e "+ mum3);
        }
    }
    
}
