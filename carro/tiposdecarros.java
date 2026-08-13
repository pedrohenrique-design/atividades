public class tiposdecarros {
    public static void main(String[] args) {
        carro van = new carro();
        van.marca = "fiat";
        van.modelo = "van";
        van.exibirautonomia();
        String marcamodelo = van.exibirautonomia();
        System.out.println(marcamodelo);
        System.out.println(van.exibirautonomia());
    }
}
