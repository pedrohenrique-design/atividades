package atividade;
import java.util.Scanner;
public class questao09 {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        System.out.println("escolha uma opcao: 1- registrar peso de animal  2- finalizar");
        int opc = entrada.nextInt();
        entrada.nextLine();
        int qntddeanimais = 0;
        String escolha = "";
        switch (opc) {
            case 1:
                do{
                    System.out.println("selecione o peso do animal:");
                    String peso = entrada.nextLine();
                    System.out.println("deseja por outro animal? ");
                    escolha = entrada.nextLine();
                    qntddeanimais ++;
                }while (escolha.equals("sim"));{
                }
                break;
            case 2:
                System.out.println("progama fechado");
                break;
        
            default:
                break;
          
                
        }
        System.out.println("quantidade de animais cadastrados: "+ qntddeanimais);

    }
}
