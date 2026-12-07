package src.rules;
//Regras de posicionamento relacionado ao jogo da velha

import src.core.Jogada;
import src.core.Tabuleiro;
import src.exceptions.InvalidMoveException;
// Implementação concreta da interface PlacementRule.
// Define a regra clássica de posicionamento livre (usada no Jogo da Velha),
// onde o jogador pode marcar qualquer casa válida que ainda esteja vazia.
public class EmptyPositionRule  implements PlacementRule{
   
    @Override 
    public Jogada aplicarJogada(Tabuleiro tabuleiro, Jogada jogada) throws InvalidMoveException {
        int linha = jogada.getLinha();
        int coluna = jogada.getColuna();
        // 1. Verifica se as coordenadas estão dentro dos limites da matriz do tabuleiro
        if(!tabuleiro.posicaoNosLimites(linha, coluna)){
            throw new InvalidMoveException("Posição fora dos limites do tabuleiro.");
        }
        // 2. Verifica se a casa escolhida já não está ocupada por outra peça
        if(!tabuleiro.posicaoValida(linha, coluna)){
            throw new InvalidMoveException("Essa casa ja esta ocupada!");
        }
        // 3. Posiciona o símbolo do jogador na grade e retorna a jogada confirmada
        char simbolo = jogada.getJogador().getSimbolo();
        tabuleiro.posicionarPeca(linha, coluna, simbolo);

        return jogada;
    }
}
