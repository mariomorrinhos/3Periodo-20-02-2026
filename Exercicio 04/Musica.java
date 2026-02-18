public class Musica {
    public String titulo;
    public String artista;
    public Musica proxima; // O "ponteiro" para a próxima música

    public Musica(String titulo, String artista) {
        this.titulo = titulo;
        this.artista = artista;
        this.proxima = null; // Quando nasce, não aponta para ninguém
    }
}