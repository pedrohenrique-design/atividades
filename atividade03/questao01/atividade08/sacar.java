package atividade03.questao01.atividade08;

class saldoInsuficienteException extends Exception {
    public saldoInsuficienteException(Double valor){
        super("saldo insuficiente para saque") ;
    }
}

public class sacar {
    public static void sacar(double saldo , double valo) throws saldoInsuficienteException {
        if (valo > saldo ) {
            throw new saldoInsuficienteException(valo);
        }
        saldo = saldo - valo;
        System.out.println("saque realizado");
        System.out.println("novo saldo: " + saldo);

    }

    public static void main(String[] args) {
        double saldo = 100;
        try{
            sacar(saldo, 150);
        }catch(saldoInsuficienteException e){
            System.out.println(e.getMessage());
        }
    }
}