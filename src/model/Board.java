package model;

import java.util.Arrays;

public class Board {
    private final Symbol[][] grid;
    public static final int TAM = 3;

    public Board() {
        this.grid = new Symbol[TAM][TAM];
        limpar();
    }


    public void limpar() {
        for (int i = 0; i < TAM; i++) {
            Arrays.fill(grid[i], Symbol.VAZIO);
        }
    }


    public boolean marcar(Move m, Symbol s) {
        if(!coordValida(m.getLinha(),m.getColuna()) || s == null || s == Symbol.VAZIO) return false;
        if (grid[m.getLinha()][m.getColuna()] != Symbol.VAZIO) return false;
        grid[m.getLinha()][m.getColuna()] = s;
        return true;
    }

    public boolean estaVazio(Move m) {
        return coordValida(m.getLinha(), m.getColuna()) && grid[m.getLinha()][m.getColuna()] == Symbol.VAZIO;
    }

    public boolean estaCheio() {
        for (int i =0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (grid[i][j] == Symbol.VAZIO) return false;
            }
        }
        return true;
    }

    public GameResult verificarResultado() {
        // Linhas
        for (int i = 0; i < TAM; i++) {
            if (grid[i][0] != Symbol.VAZIO && grid[i][0] == grid[i][1] && grid[i][1] == grid[i][2])
                return grid[i][0] == Symbol.X ? GameResult.X_VENCEU : GameResult.O_VENCEU;
        }

        // Colunas
        for (int c = 0; c < TAM; c++) {
            if (grid[0][c] != Symbol.VAZIO && grid[0][c] == grid[1][c] && grid[1][c] == grid[2][c])
                return grid[0][c] == Symbol.X ? GameResult.X_VENCEU : GameResult.O_VENCEU;
        }

        // Diagonais
        if (grid[1][1] != Symbol.VAZIO) {
            if (grid[0][0] == grid[1][1] && grid[1][1] == grid[2][2])
                return grid[1][1] == Symbol.X ? GameResult.X_VENCEU : GameResult.O_VENCEU;
            if (grid[0][2] == grid[1][1] && grid[1][1] == grid[2][0])
                return grid[1][1] == Symbol.X ? GameResult.X_VENCEU : GameResult.O_VENCEU;
        }

        // Empate ou em andamento
        return estaCheio() ? GameResult.EMPATE : GameResult.EM_ANDAMENTO;
    }


    public Symbol getAt(int linha, int coluna) {
        if (!coordValida(linha, coluna)) throw new IndexOutOfBoundsException("Coordenadas inválidas");
        return grid[linha][coluna];
    }

    private boolean coordValida(int l, int c) {
        return l >= 0 && l < TAM && c >= 0 && c < TAM;
    }
}

