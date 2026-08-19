package atividade;

import java.util.Scanner;

public class questao01 {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        System.out.println("digite seu nome: ");
        String nome = entrada.nextLine();
        System.out.println("bem vindo " + nome);
        entrada.nextLine();
    }
    
}
