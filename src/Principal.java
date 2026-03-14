public class Principal {
    public static void main(String[] args) {
        Filmes meuFilme = new Filmes();
        meuFilme.nome = "O Poderoso Chefão";
        meuFilme.anoDeLancamento = 1989;
        meuFilme.duracaoEmMinutos = 180;

        meuFilme.exibirFichaTecnica();
        meuFilme.avalia(8.0);
        meuFilme.avalia(7.5);
        meuFilme.avalia(9.5);

        System.out.println(meuFilme.totalDeAvaliacao);
        System.out.println(meuFilme.somaDasAvaliacoes);

    }
}
