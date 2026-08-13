package programar.aula_2;
import java.util.Scanner;
public class atividade {
    public static void main(String[] args) {

     Scanner entrada = new Scanner(System.in);

     System.out.print("digite um numero: ");
     int num1= entrada.nextInt();

     System.out.print("digite outro numero: ");
     int num2= entrada.nextInt();

     

     String metodo = """
             metodos de calcular:
             1- +
             2- -
             3- x
             4- /
             """;
     System.out.println(metodo);
     System.out.print("escolha uma das opções acima: ");
     int calcular = entrada.nextInt();
     switch (calcular) {
        case 1:
            int mais = num1 + num2;
            System.out.println("o valor e de " + mais);
            break;
        case 2:
            int menos = num1 - num2;
            System.out.println("o valor e de " + menos);
            break;
        case 3:
            int vezes = num1 * num2;
            System.out.println("o valor e de " + vezes);
            break;
        case 4:
            int dividir = num1 / num2;
            System.out.println("o valor e de " + dividir);
            break;
        default:
            System.out.println("opção invalida");
            break;
     }
    }
}   
