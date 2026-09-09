package questao2;

public class temorstato {
    private double temperaturaDesejada;
    private double temperaturaAtual;
     private String modo;

    void definirTemperatura(double temp){
        if (temp >= 16 && temp<= 30) {
            setTemperaturaDesejada(temp);
        }else{
            System.out.println("temperatura indesejada!");
        }

    }

    void alterarModo(String modo){
         if (modo == "aquecer") {
            setModo(modo);
         }if (modo== "desligar") {
            setModo(modo);
         }if (modo == "esfriar") {
            setModo(modo);
         }else{
            System.out.println("metodo invalido");
         }
    
    }

    void executarCiclo(){
        if (temperaturaAtual< temperaturaDesejada) {
            setModo("aquecer");;
            temperaturaAtual ++;
        }if (temperaturaAtual > temperaturaDesejada){
            setModo("esfriar");
            temperaturaAtual --;

        }else{
            System.out.println("temperatura perfeita");
        }
    }





    public double getTemperaturaDesejada() {
        return temperaturaDesejada;
    }

    public void setTemperaturaDesejada(double temperaturaDesejada) {
        this.temperaturaDesejada = temperaturaDesejada;
    }

    public double getTemperaturaAtual() {
        return temperaturaAtual;
    }

    public void setTemperaturaAtual(double temperaturaAtual) {
        this.temperaturaAtual = temperaturaAtual;
    }

    public String getModo() {
        return modo;
    }

    public void setModo(String modo) {

        this.modo = modo;
    }
}
