package encapsulamento;

public class pessoa {
   private String nome;
   private String cpf;
   private String telefone;

   public pessoa (String nome,String cpf, String telefone){
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone; 

   }
   public String getNome() {
    if (nome == null) {
        return "o nome e invalido. ";
        
    }
    return nome;
   }
   public void setNome(String nome) {
    if (nome.length() < 2) {
        System.out.println("o nome esta invalido. ");
        return;
        
    }
    this.nome = nome;
   }
   public String getCpf() {
    if (cpf == null) {
        return " cpf invalido";
        
    }
    return cpf;
   }
   public void setCpf(String cpf) {
    if (cpf.length() < 11 || cpf.length() > 11) {
        System.out.println("cpf invalido");
        return;
        
    }
    this.cpf = cpf;
   }
   public String getTelefone() {
    return telefone;
   }
   public void setTelefone(String telefone) {
    this.telefone = telefone;
   }


   @Override
   public String toString() {
    return "nome: " + nome + "\n cpf: " + cpf + "\n telefone: " + telefone + "\n";
   }    
}


