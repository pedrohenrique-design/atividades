package classe_objetos;

public class main {
    public static void main(String[] args) {
        ContaBancaria contaDaMaria = new ContaBancaria();
        contaDaMaria.cliente = new cliente();
        contaDaMaria.endereco = new endereco();
        contaDaMaria.agencia = "nubank";
        contaDaMaria.numeroDaConta = 1232.5;
        contaDaMaria.saldo = 0.0 ;
        contaDaMaria.cliente.nome ="maria";
        contaDaMaria.tipoDeConta = "virtual";
        contaDaMaria.cliente.email = "eusouprogamer@gmail.com";
        contaDaMaria.cliente.telefone = "(+55) 83 45322-1267";
        contaDaMaria.cliente.cpf = "344.332.444-31";
        contaDaMaria.endereco.bairro = "irack";
        contaDaMaria.endereco.cep = "00000-000";
        contaDaMaria.endereco.rua = "passa nada";
        contaDaMaria.endereco.numero = 67;
        System.out.print(" saldo inicial: "+ contaDaMaria.saldo);
        contaDaMaria.depositar(45.6);
        System.out.println(" saldo final: "+ contaDaMaria.saldo);
        System.out.println(contaDaMaria);
        // fz a msm coisa
    }
}
