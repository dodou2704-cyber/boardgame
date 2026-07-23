package com.dodou.boardgame.domain.model;

import java.util.Map;

public record GameResult(String winner, int totalTurns, Map<String, Integer> playerTurnCounts) {

    public GameResult {
        playerTurnCounts = Map.copyOf(playerTurnCounts);
    }
}
