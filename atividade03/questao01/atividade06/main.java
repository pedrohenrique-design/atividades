package atividade03.questao01.atividade06;

public class main {
    public static void main(String[] args) {
        try{
            String tx = null;
            System.out.println(tx.length());
        }catch(NullPointerException e){
            System.out.println("o valor nao foi definido. ");

        } 
    }
}
