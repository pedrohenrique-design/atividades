package atividade03.questao01.questao07;
class idadeInvalidaException extends Exception{
   public idadeInvalidaException(String mensagem){
        super (mensagem);

   }

}

public class cadastrarIdade {
   public static void cadastrarIdade(int idade) throws idadeInvalidaException{
      if (idade < 0 || idade > 120) {
         
            throw new idadeInvalidaException("idade invalida");
      }
            
         
      System.out.println("idade cadastrada: "+ idade);

   }
   public static void main(String[] args) {
      try{
         cadastrarIdade(150);
      }catch(idadeInvalidaException e){
         System.out.println(e.getMessage());
      }
   }
}