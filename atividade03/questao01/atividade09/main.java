package atividade03.questao01.atividade09;

import classe_objetos.endereco;

class quantidadeInvalidaExcption extends Exception{
    public quantidadeInvalidaExcption(String mensagem){
        super (mensagem);
    }
}

class precoInvalidoExcption extends  Exception{
    public precoInvalidoExcption (String mensagem){
        super(mensagem);
    }
}

public class main {

    public static void adicionarItem (String nome , int quantidadr , double preco)throws quantidadeInvalidaExcption, precoInvalidoExcption{
     throw new quantidadeInvalidaExcption("a quantidade e invalida deve ser maior que zero");

            if (quantidadr <= 0) {
                throw new quantidadeInvalidaExcption("a quantidade e invalida deve ser maior que zero");
            }
            

            if (preco <= 0) {
                throw new precoInvalidoExcption("prçp invalido");
            }

            System.out.println("item adicionado ao carrinho...");
            System.out.println("nome: " + nome);
            System.out.println("quantidade: " + quantidadr);
            System.out.println("preçp: "+ preco);
        }


             public static void main(String[] args) {
                try{
                    adicionarItem("mouse", 0, -43);
                }catch(quantidadeInvalidaExcption e ){
                    System.out.println(e.getMessage());

                }catch(precoInvalidoExcption e){
                    System.out.println(e.getMessage());
                }

            }  
        }
        


            
    


 



    

