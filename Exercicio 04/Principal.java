import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Playlist minhaPlaylist = new Playlist();
        Scanner leitor = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n--- GERENCIADOR DE PLAYLIST ---");
            System.out.println("1 - Adicionar Música");
            System.out.println("2 - Remover Música");
            System.out.println("3 - Buscar Música");
            System.out.println("4 - Listar Músicas");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");

            // Previne erro se digitar letras
            if (leitor.hasNextInt()) {
                opcao = leitor.nextInt();
                leitor.nextLine(); // Limpa o "Enter" do buffer
            } else {
                leitor.nextLine(); // Descarta entrada inválida
                System.out.println("Por favor, digite um número.");
                continue;
            }

            if (opcao == 1) {
                System.out.print("Título: ");
                String titulo = leitor.nextLine();
                System.out.print("Artista: ");
                String artista = leitor.nextLine();
                minhaPlaylist.adicionarMusica(titulo, artista);
            } 
            else if (opcao == 2) {
                System.out.print("Digite o título para remover: ");
                String titulo = leitor.nextLine();
                minhaPlaylist.removerMusica(titulo);
            } 
            else if (opcao == 3) {
                System.out.print("Digite o título para buscar: ");
                String titulo = leitor.nextLine();
                minhaPlaylist.buscarMusica(titulo);
            } 
            else if (opcao == 4) {
                minhaPlaylist.listarMusicas();
            } 
            else if (opcao == 5) {
                System.out.println("Saindo...");
            } 
            else {
                System.out.println("Opção inválida!");
            }
        }
        leitor.close();
    }
}