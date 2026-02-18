// FilaImpressao.java
import java.util.LinkedList;

public class FilaImpressao {
    private LinkedList<Trabalho> fila;

    public FilaImpressao() {
        this.fila = new LinkedList<>();
    }

    public void adicionarTrabalho(Trabalho trabalho) {
        fila.addLast(trabalho);
    }

    public Trabalho imprimirProximoTrabalho() {
        if (verificarFilaVazia()) {
            return null;
        }
        return fila.removeFirst();
    }

    public boolean verificarFilaVazia() {
        return fila.isEmpty();
    }

    public void exibirFila() {
        if (verificarFilaVazia()) {
            System.out.println("A fila de impressão está vazia.");
        } else {
            System.out.println("--- Fila de Impressão ---");
            for (Trabalho t : fila) {
                System.out.println(t);
            }
        }
    }
}