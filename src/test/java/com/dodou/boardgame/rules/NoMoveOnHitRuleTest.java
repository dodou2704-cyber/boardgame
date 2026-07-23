package com.dodou.boardgame.rules;

import com.dodou.boardgame.infrastructure.rules.NoMoveOnHitRule;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NoMoveOnHitRuleTest {

    @Test
    void playerDoesNotMoveWhenLandingOnAnotherPlayer() {

        NoMoveOnHitRule rule = new NoMoveOnHitRule();

        int result = rule.resolveHit(10, 31, true);

        assertEquals(10, result);
    }

    @Test
    void playerMovesNormallyWhenNoCollision() {

        NoMoveOnHitRule rule = new NoMoveOnHitRule();

        int result = rule.resolveHit(10, 20, false);

        assertEquals(20, result);
    }
}
