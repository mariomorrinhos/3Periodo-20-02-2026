// Trabalho.java
public class Trabalho {
    public int idAluno;
    public String nomeArquivo;
    public int numeroPaginas;

    public Trabalho(int idAluno, String nomeArquivo, int numeroPaginas) {
        this.idAluno = idAluno;
        this.nomeArquivo = nomeArquivo;
        this.numeroPaginas = numeroPaginas;
    }

    public String toString() {
        return "ID: " + idAluno + " - Arquivo: " + nomeArquivo + " - Páginas: " + numeroPaginas;
    }
}