public class Musica {
    String titulo;
    String artista;
    int anoDeLancamento;
    double somaDasAvaliacoes;
    int numAvaliacoes;

    void exibirFichaTecnica() {
        System.out.println("Nome do artista: " + artista);
        System.out.println("Ano de lançamento: " + anoDeLancamento);
        System.out.println("Título do CD " + titulo);
    }
    void avalia(double nota){
        somaDasAvaliacoes += nota;
        numAvaliacoes++;
    }
    double pegaMedia(){
        return somaDasAvaliacoes / numAvaliacoes;
    }
}

