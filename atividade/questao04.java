package atividade;
import java.util.Scanner;
public class questao04 {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        System.out.println("digite seu peso: ");
        double peso = entrada.nextDouble();
        System.out.println("digite sua altura em metros: ");
        double altura = entrada.nextDouble();
        double imc = peso / (altura*altura);
        if (imc < 18.5) {
            System.out.println("esta abaixo do peso");
            
        }else if (18.5 <= imc && imc < 30) {
            System.out.println("seu peso ta normal");
            
        }else if (25<= imc && imc < 30) {
            System.out.println("esta sobrepeso");

        }else{
            System.out.println("esta obeso");
        }
    }
}
