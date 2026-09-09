package questao1;


public class contaCorrente extends contaBancaria{
        
        double chequeEspecial;
        void usarChequeEspecial(double valor){
            if (valor <= getSaldo() + chequeEspecial) {
                setSaldo(getSaldo() + valor);
            }else{
                System.out.println("invalido");
            }
        }
    }
