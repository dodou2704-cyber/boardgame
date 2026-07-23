package com.dodou.boardgame.usecase;

import com.dodou.boardgame.domain.model.Board;
import com.dodou.boardgame.domain.model.Player;
import com.dodou.boardgame.domain.model.Wormhole;
import com.dodou.boardgame.domain.rules.DiceShaker;
import com.dodou.boardgame.domain.rules.EndRule;
import com.dodou.boardgame.domain.rules.HitRule;
import com.dodou.boardgame.domain.rules.WormholeRule;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public record GameConfiguration(
        String name,
        Board board,
        List<Player> players,
        DiceShaker diceShaker,
        String diceDescription,
        EndRule endRule,
        String endRuleDescription,
        HitRule hitRule,
        String hitRuleDescription,
        WormholeRule wormholeRule,
        String wormholeRuleDescription,
        List<Wormhole> wormholes,
        int turnLimit
) {

    public GameConfiguration {
        players = List.copyOf(players);
        wormholes = List.copyOf(wormholes);

        if (name == null || name.isBlank() || players.size() < 2 || turnLimit < 1) {
            throw new IllegalArgumentException("A game needs a name, at least two players and a turn limit");
        }

        Set<Integer> homeAndEndPositions = new HashSet<>();
        for (Player player : players) {
            for (int position : player.getPath().positions()) {
                if (!board.contains(position)) {
                    throw new IllegalArgumentException("Player path contains a position outside the board");
                }
            }
            homeAndEndPositions.add(player.getHomePosition());
            homeAndEndPositions.add(player.getEndPosition());
        }

        for (Wormhole wormhole : wormholes) {
            if (!board.contains(wormhole.firstPosition())
                    || !board.contains(wormhole.secondPosition())
                    || homeAndEndPositions.contains(wormhole.firstPosition())
                    || homeAndEndPositions.contains(wormhole.secondPosition())) {
                throw new IllegalArgumentException("Wormholes must be on the board and away from Home and End");
            }
        }
    }
}
