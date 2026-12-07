package src;
import java.util.Scanner;

import src.core.GameEngine;
import src.core.Jogador;
import src.exceptions.InvalidConfigurationException;
import src.loader.GameLoader;
// Ponto de entrada da Vika Engine.
// Responsável apenas pela interface de menu no terminal, por delegar a leitura
// e validação do arquivo JSON ao GameLoader e por tratar InvalidConfigurationException
// de forma amigável (sem exibir stack trace ao usuário).
public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static String lerString() {
        return scanner.nextLine().trim();
    }

    public static int lerInteiro() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void main(String[] args) {
        GameLoader gameLoader = new GameLoader();
        boolean programaAtivo = true;

        while (programaAtivo) {
            System.out.println("====== VIKA ENGINE ======");
            System.out.println("1. Jogo da Velha");
            System.out.println("2. Connect Four");
            System.out.println("3. Carregar jogo via arquivo JSON (Teste Surpresa)");
            System.out.println("0. Fechar programa");
            System.out.print("Selecione uma opção: ");

            int acao = lerInteiro();
            String caminhoJson = null;

            switch (acao) {
                case 1:
                    caminhoJson = "games/jogo_da_velha.json";
                    break;
                case 2:
                    caminhoJson = "games/connect_four.json";
                    break;
                case 3:
                    System.out.print("Digite o caminho do arquivo JSON (ex: games/novo_jogo.json): ");
                    caminhoJson = lerString();
                    break;
                case 0:
                    System.out.println("Fechando o programa...");
                    programaAtivo = false;
                    continue;
                default:
                    System.out.println("Opção inválida! Digite o número de uma das ações.\n");
                    continue;
            }

            try {
                // Carrega o arquivo JSON, valida regras e monta a GameEngine polimórfica
                GameEngine gameEngine = gameLoader.carregarJogo(caminhoJson);

                // Personaliza o nome dos jogadores definidos no JSON
                for (Jogador jogador : gameEngine.getJogadores()) {
                    System.out.println("--- Jogador '" + jogador.getSimbolo() + "' ---");
                    System.out.print("Nome: ");
                    String nome = lerString();
                    if (!nome.isEmpty()) {
                        jogador.setNome(nome);
                    }
                }
                System.out.println("--- Jogadores definidos! ---\n");

                // Inicia o loop principal da Engine
                gameEngine.iniciarPartida();

            } catch (InvalidConfigurationException e) {
                // Tratamento limpo sem stack trace, conforme exigido na especificação
                System.out.println("\nErro ao carregar o jogo:");
                System.out.println(e.getMessage() + "\n");
            }
        }
    }
}