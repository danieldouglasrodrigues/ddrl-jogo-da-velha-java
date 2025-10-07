package controller;

import model.*;
import view.ConsoleView;

public class MatchController {
    private final ConsoleView view = new ConsoleView();

    private int vitoriasX = 0;
    private int vitoriasO = 0;
    private int empates = 0;

    public void iniciar() {
        view.exibirMensagem("=== Jogo da Velha no Javão ===");

        while (true) {

            int opcao = menuPrincipal();
            if (opcao == 0) {
                view.exibirMensagem("Finalizando o programa...");
                break;
            }
            Player p1;
            Player p2;
            Board board = new Board();
            //Gerencia opcoes de escolha do menu
            switch (opcao) {
                case 1 -> {
                    String nomeP1 = lerNomeNaoVazio("Nome do jogador X:");
                    String nomeP2 = lerNomeNaoVazio("Nome do jogador O:");
                    p1 = new HumanPlayer(nomeP1, Symbol.X, view);
                    p2 = new HumanPlayer(nomeP2, Symbol.O, view);
                }
                case 2 -> {
                    //Human vs Mach
                    view.exibirMensagem("Modo 2 ainda não implementado");
                    p1 = null;
                    p2 = null;
                }
                case 3 -> {
                    //Human vs Mach
                    view.exibirMensagem("Modo 3 ainda não implementado");
                    p1 = null;
                    p2 = null;
                }
                default -> {
                    view.exibirMensagem("Opção invalida!\n");
                    continue;
                }
            }
            Game game = new Game(board, p1, p2, view);
            boolean repetir;
            do {
                GameResult result = game.jogarPartida();
                atualizarPlacar(result);
                exibirResultado(result);
                exibirPlacar();
                repetir = desejaRepetir();
            } while (repetir);;

        }

    }

    private int menuPrincipal() {
        view.exibirMensagem(
                "#  TIC TAC TOE  # \n" +
                        "1- Player vs Player \n" +
                        "2- Player vs Machine \n" +
                        "3- Machine vs Machine \n" +
                        "0- Leave game (sair)"
        );
        try {
            return view.lerInteiro("Escolha uma opção acima:");
        } catch (NumberFormatException ex){
            return -1;
        }

    }

    private String lerNomeNaoVazio(String value) {
        while (true) {
            String nome = view.lerLinha(value);
            if (nome != null && !nome.isBlank()) return nome.trim();
            view.exibirMensagem("Entrada invalida! Tente novamnete. \n");
        }
    }

    private boolean desejaRepetir() {
        String resp = view.lerLinha("Jogar Novamente? (S/N)");
        return resp != null && resp.trim().equalsIgnoreCase("S");

    }

    private void atualizarPlacar(GameResult r) {
         switch (r){
             case X_VENCEU -> vitoriasX++;
             case O_VENCEU -> vitoriasO++;
             case EMPATE -> empates++;
             default -> {}
         };
    }

    private void exibirResultado(GameResult r) {
        String msg = switch (r){
            case X_VENCEU -> "Vitoria do X!\n";
            case O_VENCEU -> "Vitoria do O!\n";
            case EMPATE -> "O jogo empatou!\n";
            default -> "";
        };
        view.exibirMensagem(msg);
    }

    private void exibirPlacar() {
        view.exibirMensagem(String.format("Placar da sessão -> X: %d | O: %d | Empates: %d\n", vitoriasX, vitoriasO, empates));
    }
}