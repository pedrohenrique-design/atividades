package questao1;

public class contaBancaria {
    private String cliente;
    private String agencia;
    private String conta;
    private double saldo;

    void depositar(double valor){
        if (valor >0) {
            saldo += valor;
        }else{
            System.out.println("invalido");
        }
    }

    void sacar (double valor){
        if (valor <= saldo) {
            saldo-= valor;
        }
    }

    
    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getConta() {
        return conta;
    }

    public void setConta(String conta) {
        this.conta = conta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

}


