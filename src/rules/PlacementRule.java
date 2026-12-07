package src.rules;
import src.core.Jogada;
import src.core.Tabuleiro;
import src.exceptions.InvalidMoveException;

public interface PlacementRule {
    Jogada aplicarJogada(Tabuleiro tabuleiro, Jogada jogada) throws InvalidMoveException;
}