package atividade03.questao01.questao03;
import  java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = {"pedro" , "jose" , "maria" , "marta" , "joao"};
        System.out.println("digite um indice: ");
        int n1 = sc.nextInt();
        try{
            System.out.println(nomes[n1]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("este indice nao esta dentro do arrays");
        }
    }
}
