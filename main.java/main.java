
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nomes [] = new String[3];
        double notas [] [] = new double [3][3];
        for (int i = 0 ;i<3;i++) {
            System.out.println("digite o nome do aluno: ");
            nomes[i] = entrada.nextLine();
            for (int v = 0; v < 3; v ++) {
                System.out.println("digite a " + (v+1) + " nota do aluno " + nomes[i]);
                notas[i][v] = entrada.nextDouble();
            }
            entrada.nextLine();
        }
            
        for (int j = 0; j < 3; j ++){
            System.out.println("aluno: " + nomes [j]);
            for (int s = 0; s <3;s++){
                System.out.println("nota "+ (s+1)  + ": " + notas [j][s]);
            }
            }
    }
        
 }
        
       