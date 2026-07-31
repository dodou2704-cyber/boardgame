package com.dodou.boardgame.infrastructure.rules;

import com.dodou.boardgame.domain.model.Player;
import com.dodou.boardgame.domain.rules.EndRule;
import com.dodou.boardgame.domain.rules.MovementRule;

import java.util.List;

public class PathMovementRule implements MovementRule {

    @Override
    public int calculatePathPosition(Player player, int roll, EndRule endRule) {

        List<Integer> positions =
                player.getPath().positions();

        int currentIndex =
                positions.indexOf(player.getPosition());

        if (currentIndex < 0) {
            throw new IllegalStateException("Player position is not on the player's path");
        }

        int newIndex = endRule.calculateIndex(currentIndex, roll, positions.size() - 1);
        return positions.get(newIndex);
    }
}
