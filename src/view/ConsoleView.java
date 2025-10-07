package view;

import model.Board;
import model.Symbol;

import java.util.Scanner;

public class ConsoleView {

    private Scanner scanner;

    public ConsoleView(){
        this.scanner = new Scanner(System.in);

    }

    public void exibirTabuleiro(Board board){
        System.out.println("\n" + "    0   1   2");
        for (int l = 0; l < board.TAM; l++) {
            System.out.println(" " + l + " ");
            for (int c = 0; c < board.TAM; c++) {
                Symbol s = board.getAt(l,c);
                char ch = s.toChar();
                System.out.println(" " + ch + " ");
                if (c < board.TAM -1) System.out.println("|");
            }
                System.out.println();
                if (l < board.TAM -1) System.out.println("---+---+---");

        }
        System.out.println();

    }

    public void exibirMensagem(String message){
        System.out.println(message);

    }

    public String lerLinha(String mensagem){
        System.out.println(mensagem);
        return scanner.nextLine();

    }

    public int lerInteiro(String mensagem){
        System.out.println(mensagem);
        String s = scanner.nextLine();
        return Integer.parseInt(s.trim());

    }
}
