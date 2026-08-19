package atividade;
import java.util.Scanner;
public class questao08 {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        System.out.println("quanto voce ganha por hora: ");
        double ganhoPorHr = entrada.nextDouble();
        System.out.println("numeros de horas trbalhado por mes: ");
        double horasDeTrabalho = entrada.nextDouble();
        double calculo = ganhoPorHr*horasDeTrabalho;
        double menosdesconto = calculo * 0.11;
        double valorMenosdesconto = calculo - menosdesconto;
        double menosinss = valorMenosdesconto * 0.08;
        double valormenosinss = valorMenosdesconto - menosinss;
        double menossindicato = valormenosinss * 0.05;
        double valorfinal = valormenosinss - menossindicato;
        System.out.println("+ salario bruto: R$ = "  + calculo); 
        System.out.println("- ir (11%) : R$ = " + menosdesconto);
        System.out.println("- INSS (8%) : R$ = "+ menosinss);
        System.out.println("- sindicato (5%) : R$ = "+ menosdesconto);
        System.out.println("o valor liquido: " + valorfinal);
    }
}
