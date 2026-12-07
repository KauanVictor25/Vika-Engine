package src.rules;
import src.core.Jogada;
import src.core.Tabuleiro;

public interface WinCondition {
    boolean verificarVitoria(Tabuleiro tabuleiro, Jogada ultimaJogada);
}