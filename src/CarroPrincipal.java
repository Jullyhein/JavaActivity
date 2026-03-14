public class CarroPrincipal {
    public static void main(String[] args) {
        Carro carrinho = new Carro();

        carrinho.modelo = "Fiat Uno";
        carrinho.ano = 1993;
        carrinho.cor = "Vermelho";

        carrinho.exibirFichaTecnica();


        int carroca = carrinho.calcularIdadeCarro();
        System.out.println(carroca + " anos");
    }
}
