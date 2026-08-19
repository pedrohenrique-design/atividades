package atividade;
import java.util.Scanner;
public class questao10 {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        
        boolean senhavalida = false;
        while (!senhavalida) {
            System.out.println("digite uma senha forte : ");
            String senha = entrada.nextLine();
            boolean temnumero = false;
            boolean temmaiscula = false;
            boolean tamanhovalido = senha.length() >=8;
            for(int i=0;i < senha.length();i++){
                char c = senha.charAt(i);
                if (Character.isDigit(c)) {
                    temnumero = true;
                }
                if (Character.isUpperCase(c)) {
                    temmaiscula = true;
                }
            }

            if (tamanhovalido && temnumero && temmaiscula) {
                System.out.println("senha e cadastro com sucesso!");
                break;
            }else{
                if (!tamanhovalido) {
                    System.out.println("senha deve ter no minimo 8 caracteres");
                }
                if (!temmaiscula) {
                    System.out.println("senha tem que ter ao menos uma letra maiuscula");
                }
                if (!temnumero) {
                    System.out.println("e necessario um numero");
                }
                System.out.println();
            }
        }
    }   
}
