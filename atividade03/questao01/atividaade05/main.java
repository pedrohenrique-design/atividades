package atividade03.questao01.atividaade05;
import  java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite um numero: ");
        String n1 = sc.nextLine();
        int num = Integer.parseInt(n1);

        try{
            System.out.println(n1);
        }catch(NumberFormatException e){
            System.out.println("digite apenas numeros ");
        }
    }
}
