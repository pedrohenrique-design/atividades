package programar;

import java.util.Scanner;

public class aula01 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        System.out.println("hello word!!!!");

        System.out.println("digite um numero: ");
        var numero = entrada.nextInt();

        entrada.nextLine();

        System.out.println("digite a primeira letra do seu nome: ");
        String minhaLetra= entrada.nextLine();

        System.out.println("seu numero favorito e: " + numero );
        System.out.println("a primeira letra do seu nome e: " + minhaLetra);
    }
}