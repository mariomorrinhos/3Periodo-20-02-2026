public class Labirinto {

    // Representação do labirinto igual ao exercício
    // # = Parede
    // . = Caminho livre
    // E = Entrada
    // S = Saída
    static char[][] mapa = {
        {'#', '#', '#', '#', '#'},
        {'#', 'E', '.', '.', '#'},
        {'#', '#', '#', '.', '#'},
        {'#', '.', '.', 'S', '#'},
        {'#', '#', '#', '#', '#'}
    };

    public static void main(String[] args) {
        System.out.println("--- Labirinto Original ---");
        imprimirMapa();

        // Procura onde está a letra 'E' para começar
        boolean achou = false;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (mapa[i][j] == 'E') {
                    // Começa a recursividade aqui
                    achou = buscarSaida(i, j);
                    break;
                }
            }
        }

        if (achou) {
            System.out.println("\n--- Caminho Encontrado! ---");
            imprimirMapa();
        } else {
            System.out.println("\nLabirinto sem saída.");
        }
    }

    // Essa é a função RECURSIVA (o coração do programa)
    public static boolean buscarSaida(int linha, int coluna) {
        
        // 1. CASOS DE PARADA (Onde o "robô" desiste ou vence)
        
        // Se saiu dos limites da matriz
        if (linha < 0 || linha >= 5 || coluna < 0 || coluna >= 5) {
            return false;
        }

        // Se encontrou a SAÍDA ('S'), venceu!
        if (mapa[linha][coluna] == 'S') {
            return true;
        }

        // Se bateu na parede ('#') ou já passou por aqui ('*'), volta
        if (mapa[linha][coluna] == '#' || mapa[linha][coluna] == '*') {
            return false;
        }

        // 2. AÇÃO (Marcar o caminho)
        
        // Se não for o início 'E', marcamos com '*' para dizer "passei por aqui"
        if (mapa[linha][coluna] != 'E') {
            mapa[linha][coluna] = '*';
        }

        // 3. CHAMADA RECURSIVA (Tentar andar para os 4 lados)
        
        // Tenta ir para baixo, cima, direita ou esquerda
        if (buscarSaida(linha + 1, coluna) || // Baixo
            buscarSaida(linha - 1, coluna) || // Cima
            buscarSaida(linha, coluna + 1) || // Direita
            buscarSaida(linha, coluna - 1))   // Esquerda
        {
            return true; // Se algum desses achou a saída, retorna verdadeiro
        }

        // 4. BACKTRACKING (Desfazer o caminho se deu errado)
        
        // Se chegou aqui, é porque nenhum lado funcionou.
        // Desmarcamos o '*' (voltamos a ser '.') e retornamos falso.
        if (mapa[linha][coluna] != 'E') {
            mapa[linha][coluna] = '.'; 
        }
        
        return false;
    }

    // Função auxiliar só para mostrar o desenho na tela
    public static void imprimirMapa() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(mapa[i][j] + " ");
            }
            System.out.println();
        }
    }
}