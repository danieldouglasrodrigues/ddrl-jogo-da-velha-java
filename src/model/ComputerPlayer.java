package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ComputerPlayer extends Player {
    private final Random rng = new Random();

    public ComputerPlayer(String nome, Symbol s){
        super(nome,s);

    }

    public Move escolherJogada(Board board) {
                return null;
    }
}