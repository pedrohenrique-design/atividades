package programar.aula_1;

public class metodos {
    public static void main(String[] args) {
        // int resultado = somar(56, 5);
        // System.out.println("a soma de a e b e de: "+ resultado);
        validarnumber(10);
    }
    public static int somar (int a , int b){
        return a + b;
    }

    public static void validarnumber(int number){
       int contador = 0;
        if(number > 5){
            System.out.println(number);
            
            while (contador > 10) {
                System.out.println("oii");
                contador +=1;
            }
            return;
        }
        System.out.println("sem o return essa linha nao serar empressa");
    }
}

