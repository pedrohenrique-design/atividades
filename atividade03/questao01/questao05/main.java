package atividade03.questao01.questao05;
import  java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("abrindo arquivo...");
        try{
            System.out.println("digite um numero: ");
            String texto = sc.nextLine();
            int num = Integer.parseInt(texto);
        }catch(NumberFormatException e){
            System.out.println("digite apenas numeros!");
        } finally{
            System.out.println("arquivo fechando...");
        }
    }
}
