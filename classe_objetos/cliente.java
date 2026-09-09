package classe_objetos;

public class cliente {
    String nome;
    String email;
    String telefone;
    String cpf;
    endereco endereco;
    @Override
    public String toString() {
        return "\n nome: " + nome + "\n email: " + email + "\n telefone: " + telefone + "\n cpf: " + cpf + "\n";
    }
    
}
