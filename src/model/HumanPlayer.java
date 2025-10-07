package model;

import view.ConsoleView;

public class HumanPlayer extends Player {

    private final ConsoleView view;

    public HumanPlayer(String nome, Symbol s, ConsoleView view) {
        super(nome,s);
        this.view = view;

    }

    @Override
    public Move escolherJogada(Board board) {
        while (true){
            try {
                int l = view.lerInteiro(getNome() + "["+getSymbol()+"] ,digite a LINHA (0 - 2):");
                int c = view.lerInteiro(getNome() + "["+getSymbol()+"] ,digite a COLUNA (0 - 2):");
                return new Move(l,c);
            } catch (NumberFormatException e){
                view.exibirMensagem("Entrada invalida. Tente novamente \n");
            }
        }

    }
}