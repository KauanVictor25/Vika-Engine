package src.rules;
import src.core.Jogada;
import src.core.Jogador;
import src.core.Tabuleiro;
import src.exceptions.InvalidMoveException;

public class GravityColumnRule implements PlacementRule {
   // Aplica a regra de gravidade: o jogador escolhe apenas a coluna,
    // e a peça "cai" até a linha mais baixa que ainda esteja vazia.
    @Override
    public Jogada aplicarJogada(Tabuleiro tabuleiro, Jogada jogada) throws InvalidMoveException {
        int coluna = jogada.getColuna();
        // 1. Valida se a coluna digitada existe no tabuleiro
        if (coluna < 0 || coluna >= tabuleiro.getColunas()) {
            throw new InvalidMoveException("Coluna fora dos limites do tabuleiro.");
        }

        // 2. Percorre a coluna de baixo para cima (da última linha até a linha 0)
        for (int linha = tabuleiro.getLinhas() - 1; linha >= 0; linha--) {
            // Encontra a primeira casa vazia de baixo para cima e posiciona a peça
            if (tabuleiro.posicaoValida(linha, coluna)) {
                Jogador jogador = jogada.getJogador();
                tabuleiro.posicionarPeca(linha, coluna, jogador.getSimbolo());
                
                // Retorna uma nova Jogada com a linha real onde a peça parou,
                // para que a WinCondition verifique a vitória a partir da posição exata.
                return new Jogada(linha, coluna, jogador);
            }
        }

       // 3. Se o laço terminar sem achar casa vazia, toda a coluna está ocupada
        throw new InvalidMoveException("A coluna " + (coluna + 1) + " já está cheia!");
    }
}
