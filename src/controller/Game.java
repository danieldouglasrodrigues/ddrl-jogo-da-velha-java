package controller;

import model.*;
import view.ConsoleView;

public class Game {
    private final Board board;
    private final Player p1; // X
    private final Player p2; // O
    private final ConsoleView view;

    public Game(Board board, Player p1, Player p2, ConsoleView view) {
        if (board == null || p1 == null || p2 == null || view == null) {
            throw new NullPointerException("Game não pode ter parâmetros núlos!");
        }
        if (p1.getSymbol() != Symbol.X) {
            throw new IllegalArgumentException("p1 deve ser X!");
        }
        if (p2.getSymbol() != Symbol.O) {
            throw new IllegalArgumentException("p2 deve ser O!");
        }
        this.board = board;
        this.p1 = p1;
        this.p2 = p2;
        this.view = view;

    }

    /** Executa a partida até vitória ou empate. */
    public GameResult jogarPartida() {
        board.limpar();
        Player atual = p1; // X sempre começa

        while (true){
            view.exibirTabuleiro(this.board);
            view.exibirMensagem("Vez de: " + atual.getNome() +"["+atual.getSymbol()+"] \n" );
            Move m = atual.escolherJogada(board);
            boolean ok = board.marcar(m, atual.getSymbol());
            if (!ok){
                view.exibirMensagem("Jogada invalida! Tente novamente. \n");
                continue;
            }
            GameResult r = board.verificarResultado();
            if (r != GameResult.EM_ANDAMENTO){
                view.exibirTabuleiro(board);
                return r;
            }
            atual = (atual == p1) ? p2 : p1;
        }

    }
}