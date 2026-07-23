package com.dodou.boardgame.domain.model;

public class Board {

    private final int rows;
    private final int columns;

    public Board(int rows, int columns) {
        if (rows < 1 || columns < 1) {
            throw new IllegalArgumentException("Board dimensions must be positive");
        }
        this.rows = rows;
        this.columns = columns;
    }

    public int getSize() {
        return rows * columns;
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public boolean contains(int position) {
        return position >= 1 && position <= getSize();
    }
}
