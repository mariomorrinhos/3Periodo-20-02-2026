// Principal.java
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        FilaImpressao fila = new FilaImpressao();
        Scanner leitor = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\nSISTEMA DE IMPRESSÃO");
            System.out.println("1 - Adicionar trabalho");
            System.out.println("2 - Imprimir próximo trabalho");
            System.out.println("3 - Exibir fila");
            System.out.println("4 - Sair");
            System.out.print("Digite a opção: ");
            
            opcao = leitor.nextInt();

            if (opcao == 1) {
                System.out.print("ID do Aluno: ");
                int id = leitor.nextInt();
                
                System.out.print("Nome do Arquivo (sem espaços): ");
                String nome = leitor.next();
                
                System.out.print("Número de Páginas: ");
                int paginas = leitor.nextInt();

                Trabalho novoTrabalho = new Trabalho(id, nome, paginas);
                fila.adicionarTrabalho(novoTrabalho);
                System.out.println("Trabalho adicionado com sucesso!");
            } 
            else if (opcao == 2) {
                Trabalho t = fila.imprimirProximoTrabalho();
                if (t != null) {
                    System.out.println("Imprimindo agora: " + t.nomeArquivo);
                } else {
                    System.out.println("Não há trabalhos para imprimir.");
                }
            } 
            else if (opcao == 3) {
                fila.exibirFila();
            }
        }
        leitor.close();
    }
}