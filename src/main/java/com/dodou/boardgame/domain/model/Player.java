package com.dodou.boardgame.domain.model;

public class Player {

    private final String name;
    private int position;
    private final PlayerPath path;

    public Player(String name, PlayerPath path) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("A player must have a name");
        }
        this.name = name;
        this.path = path;
        this.position = path.positions().getFirst();
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public int getHomePosition() {
        return path.positions().getFirst();
    }

    public int getEndPosition() {
        return path.positions().getLast();
    }

    public PlayerPath getPath() {
        return path;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}
