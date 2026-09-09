package classe_objetos;

public class ContaBancaria {
    String agencia;
    Double numeroDaConta;
    Double saldo;
    String tipoDeConta;
    cliente cliente;
    endereco endereco;

    public void depositar (double valorDeposito){
        saldo += valorDeposito;
    }
    @Override
    public String toString() {
        return " agencia: " + agencia  + "\n numero Da Conta: " + numeroDaConta + "\n saldo: " + saldo
                + "\n tipo De Conta: " + tipoDeConta + "\n" + cliente + "\n " + endereco + "\n";
    }

    // public void exibirDetalhes(){
    //     System.out.println("agencia: " + agencia);
    //     System.out.println("numero da conta: " + numeroDaConta);
    //     System.out.println("titular: " + cliente.nome);
    //     System.out.println("saldo: " + saldo);
    //     System.out.println("tipo de conta: " + tipoDeConta);
    //     System.out.println("CPF: "+ cliente.cpf);
    //     System.out.println("email: " + cliente.email);
    //     System.out.println("telefone: "+ cliente.telefone);
    //     System.out.println("cep: "+ endereco.cep);
    //     System.out.println("bairro: "+ endereco.bairro);
    //     System.out.println("rua: "+ endereco.rua);
    //     System.out.println("numero: "+ endereco.numero);
    // }

}