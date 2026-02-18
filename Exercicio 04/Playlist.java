public class Playlist {
    private Musica inicio; // A primeira música da playlist

    public Playlist() {
        this.inicio = null; // A lista começa vazia
    }

    // Adicionar no final da lista [cite: 89]
    public void adicionarMusica(String titulo, String artista) {
        Musica novaMusica = new Musica(titulo, artista);

        if (inicio == null) {
            // Se a lista está vazia, essa é a primeira música
            inicio = novaMusica;
        } else {
            // Se já tem música, vamos percorrer até achar a última
            Musica atual = inicio;
            while (atual.proxima != null) {
                atual = atual.proxima;
            }
            // Faz a última música apontar para a nova
            atual.proxima = novaMusica;
        }
        System.out.println("Música adicionada!");
    }

    // Listar todas [cite: 93, 94]
    public void listarMusicas() {
        if (inicio == null) {
            System.out.println("Playlist vazia.");
            return;
        }

        System.out.println("--- Playlist ---");
        Musica atual = inicio;
        while (atual != null) {
            System.out.println("Título: " + atual.titulo + " | Artista: " + atual.artista);
            atual = atual.proxima; // Pula para a próxima
        }
    }

    // Buscar música pelo título [cite: 92]
    public void buscarMusica(String tituloBusca) {
        Musica atual = inicio;
        
        while (atual != null) {
            // equalsIgnoreCase ignora maiúsculas/minúsculas
            if (atual.titulo.equalsIgnoreCase(tituloBusca)) {
                System.out.println("Encontrada: " + atual.titulo + " - " + atual.artista);
                return;
            }
            atual = atual.proxima;
        }
        System.out.println("Música não encontrada.");
    }

    // Remover música pelo título [cite: 91]
    public void removerMusica(String tituloRemover) {
        if (inicio == null) {
            System.out.println("Playlist vazia.");
            return;
        }

        // Caso especial: remover a primeira música
        if (inicio.titulo.equalsIgnoreCase(tituloRemover)) {
            inicio = inicio.proxima; // O início passa a ser a segunda
            System.out.println("Música removida!");
            return;
        }

        // Caso normal: procurar no meio ou fim
        Musica atual = inicio;
        Musica anterior = null;

        while (atual != null && !atual.titulo.equalsIgnoreCase(tituloRemover)) {
            anterior = atual;
            atual = atual.proxima;
        }

        if (atual != null) {
            // Pula a música atual (remove da corrente)
            anterior.proxima = atual.proxima;
            System.out.println("Música removida!");
        } else {
            System.out.println("Música não encontrada.");
        }
    }
}