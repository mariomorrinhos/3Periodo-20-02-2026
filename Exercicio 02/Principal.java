// Principal.java
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Editor editor = new Editor();
        Scanner leitor = new Scanner(System.in);
        String comando = "";

        System.out.println("Editor Iniciado. Comandos: INSERIR <texto>, REMOVER <n>, DESFAZER, REFAZER, IMPRIMIR, SAIR");

        while (!comando.equals("SAIR")) {
            System.out.print("Comando: ");
            String linha = leitor.nextLine();
            String[] partes = linha.split(" ", 2);
            comando = partes[0].toUpperCase();

            if (comando.equals("INSERIR")) {
                if (partes.length > 1) {
                    editor.inserir(partes[1]);
                }
            } else if (comando.equals("REMOVER")) {
                if (partes.length > 1) {
                    int n = Integer.parseInt(partes[1]);
                    editor.remover(n);
                }
            } else if (comando.equals("DESFAZER")) {
                editor.desfazer();
            } else if (comando.equals("REFAZER")) {
                editor.refazer();
            } else if (comando.equals("IMPRIMIR")) {
                editor.imprimir();
            }
        }
        leitor.close();
    }
}