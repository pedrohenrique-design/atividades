package questao1;

public class contaPoupanca extends contaBancaria{
        double rendimento;
        void render (){
            setSaldo(getSaldo() * rendimento);
        }

}


