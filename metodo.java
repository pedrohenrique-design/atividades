public class metodo {
    public static void main(String[] args) {
        // int [] numeros = new int [5];
        // for (int i = 0;i < numeros.length; i ++){
        //     System.out.println("indice: " + i + "- valor: " + numeros[i]);
        // }



        // int [] numeros2 = new int []{2,3,4,5,6,7};
        // for(int i = 0;i < numeros2.length; i++){
        //     System.out.println("indice: " + i + "- valor: " + numeros2[i]);            
        // }
        // for(int num : numeros){
        //     System.out.println("indice = " +num);
        // }


        int comeca = 1;
        int termina = 10;
        while (comeca != termina) {
            System.out.println("ta executando");
            comeca++;
            
        }


        do{
            System.out.println("ta executando");
            comeca++;
        }while (comeca != termina);
            
    }

    
}