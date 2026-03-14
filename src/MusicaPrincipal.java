public class MusicaPrincipal {
    public static void main(String[] args) {
        Musica minhaMusica = new Musica();

        minhaMusica.titulo = "titanic";
        minhaMusica.artista = "Britney Spears";
        minhaMusica.anoDeLancamento = 2001;

        minhaMusica.exibirFichaTecnica();

        minhaMusica.avalia(10);
        minhaMusica.avalia(9);
        minhaMusica.avalia(5);

        double mediaAvaliacoes = minhaMusica.pegaMedia();
        System.out.println("Média das avaliações: "+ mediaAvaliacoes);
    }
}
