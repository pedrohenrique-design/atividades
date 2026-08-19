package atividade;
import java.util.Scanner;
public class questao05 {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        String nome1="pedro";
        int senha1= 1234;
        System.out.println("digite o nome de ususario: ");
        String nome = entrada.nextLine();
        System.out.println("digite a senha: ");
        int senha = entrada.nextInt();

        if (nome != nome1 || senha != senha1) {
            System.out.println("login bem sucedido");
            
        }else{
            System.out.println("login incorreto");
        }
    }
}
