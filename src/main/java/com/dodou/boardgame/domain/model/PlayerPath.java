package com.dodou.boardgame.domain.model;


import java.util.List;

public record PlayerPath(List<Integer> positions) {

    public PlayerPath {
        if (positions == null || positions.isEmpty()) {
            throw new IllegalArgumentException("A player path cannot be empty");
        }
        positions = List.copyOf(positions);
    }
}
