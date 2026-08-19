package programar.aula_03;
import java.util.Scanner;
public class atividade_2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        // System.out.println("digite seu nome: ");
        // String nome = entrada.nextLine();
        // System.out.println("bem vindo" + nome);
        // entrada.nextLine();




        // System.out.println("digite um numero: ");
        // int num = entrada.nextInt();
        // if (num % 2 == 0) {
        //     System.out.println("seu numero e par");
        // }else{
        //     System.out.println("seu numero e impar");
        // }
        // // entrada.nextLine();





        System.out.println("digite um numero: ");
        int mum1 = entrada.nextInt();
        System.out.println("digite outro numero: ");
        int mum2 = entrada.nextInt();
        System.out.println("digite mais um numero: ");
        int mum3 = entrada.nextInt();

        
        if (mum1 > mum2 && mum1 > mum3) {
            System.out.println("o maior e "+ mum1);
            
        }else if (mum2 > mum1 && mum2 > mum3){
            System.out.println("o maior e "+ mum2);
        }else{
            System.out.println("o maior e "+ mum3);
        }
       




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




        System.out.print("escolha o tipo de combustivel G - gasolina  A - alcool: ");
        String combustivel = entrada.nextLine();
        System.out.println("quantos litros que por: ");
        double quantidade = entrada.nextDouble();
        
        switch (combustivel) {
            case "G":
              double valor =  quantidade * 5.50;
              System.out.println("valor a ser pago e" + valor);
                break;
            case "A":
                double valor2 =  quantidade * 4;
                System.out.println("valor a ser pago e" + valor2);
                break;
            default:
                break;
        }




        System.out.println("escolha um numero: ");
        int num = entrada.nextInt();
        for (int i = 0; i <11 ; i++ ){
            System.out.println(num + " x "+ i + " = " + (num * i));
        }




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
