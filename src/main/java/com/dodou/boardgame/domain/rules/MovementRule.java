package com.dodou.boardgame.domain.rules;

import com.dodou.boardgame.domain.model.Player;

public interface MovementRule {

    int calculatePathPosition(Player player, int roll, EndRule endRule);
}
