package com.dodou.boardgame.domain.model;

public record Wormhole(int firstPosition, int secondPosition) {

    public Wormhole {
        if (firstPosition == secondPosition) {
            throw new IllegalArgumentException("A wormhole must connect two different positions");
        }
    }
}
