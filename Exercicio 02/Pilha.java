// Pilha.java
import java.util.ArrayList;

public class Pilha {
    private ArrayList<Operacao> itens;

    public Pilha() {
        this.itens = new ArrayList<>();
    }

    public void push(Operacao op) {
        itens.add(op);
    }

    public Operacao pop() {
        if (is_empty()) {
            return null;
        }
        return itens.remove(itens.size() - 1);
    }

    public Operacao peek() {
        if (is_empty()) {
            return null;
        }
        return itens.get(itens.size() - 1);
    }

    public boolean is_empty() {
        return itens.isEmpty();
    }
}