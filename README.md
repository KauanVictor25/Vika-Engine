# Vika Engine — Board Game Engine (Java)

Projeto desenvolvido para a disciplina de **Linguagem de Programação Orientada a Objetos (LPOO) — POLI/UPE (2026.2)**.

A **Vika Engine** é uma Engine genérica para jogos de tabuleiro executada 100% via terminal. Em vez de codificar regras fixas para um único jogo, a Engine interpreta arquivos externos de configuração (`.json`), valida os parâmetros e instancia dinamicamente o tabuleiro, os jogadores e as regras polimórficas da partida — permitindo adicionar novos jogos sem alterar ou recompilar o código-fonte da Engine.

---

## 🎮 Jogos Suportados (Configuração via JSON)

Os jogos ficam armazenados na pasta `games/` e podem ser carregados diretamente pelo menu ou via arquivo personalizado:

- **Jogo da Velha (`games/jogo_da_velha.json`)**: Tabuleiro `3x3`, posicionamento livre em casas vazias (`EMPTY_POSITION`) e vitória por alinhamento de 3 peças (`ALIGNMENT`).
- **Connect Four (`games/connect_four.json`)**: Tabuleiro `6x7`, posicionamento com gravidade na coluna (`GRAVITY_COLUMN`) e vitória por alinhamento de 4 peças (`ALIGNMENT`).
- **Jogos Personalizados (Teste Surpresa)**: Qualquer novo arquivo `.json` compatível com as regras suportadas pode ser carregado em tempo de execução sem recompilar o projeto.

---

## 🏗️ Arquitetura e Estrutura do Projeto

O código-fonte está organizado em pacotes (`src/`) com separação clara de responsabilidades:

```text
Vika-Engine/
├── games/
│   ├── jogo_da_velha.json
│   └── connect_four.json
├── src/
│   ├── Main.java                              # Ponto de entrada e menu interativo no terminal
│   ├── core/                                  # Núcleo genérico da Engine (independente de jogo)
│   │   ├── GameEngine.java                    # Controla o loop principal, turnos, vitória e empate
│   │   ├── Tabuleiro.java                     # Matriz dinâmica (linhas x colunas) e estado das casas
│   │   ├── Jogador.java                       # Encapsula nome e símbolo do jogador
│   │   └── Jogada.java                        # Representa uma jogada (linha, coluna, jogador)
│   ├── rules/                                 # Contratos e regras polimórficas
│   │   ├── PlacementRule.java                 # Interface para regras de posicionamento
│   │   ├── EmptyPositionRule.java             # Regra de casa vazia (Jogo da Velha)
│   │   ├── GravityColumnRule.java             # Regra de queda por gravidade (Connect Four)
│   │   ├── WinCondition.java                  # Interface para condições de vitória
│   │   └── AlignmentWinCondition.java         # Vitória por alinhamento genérico (N peças)
│   ├── loader/                                # Leitura e validação de configurações externas
│   │   └── GameLoader.java                    # Interpreta o JSON, valida regras e monta a Engine
│   └── exceptions/                            # Tratamento de exceções customizadas
│       ├── InvalidConfigurationException.java # Erros de estrutura ou regras inválidas no JSON
│       └── InvalidMoveException.java          # Jogadas fora dos limites, casa ocupada ou coluna cheia
└── README.md