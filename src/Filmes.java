public class Filmes {
    String nome;
    int anoDeLancamento;
    boolean incluidoNoPlano;
    int somaDasAvaliacoes;
    int totalDeAvaliacao;
    int duracaoEmMinutos;

        void exibirFichaTecnica(){
            System.out.println("Nome do filme: "+ nome);
            System.out.println("Ano de lançamento: "+anoDeLancamento);
        }
        void avalia(double nota){
            somaDasAvaliacoes += nota;
            totalDeAvaliacao++;
        }
}
