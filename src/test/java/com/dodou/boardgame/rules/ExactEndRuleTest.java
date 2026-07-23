package com.dodou.boardgame.rules;

import com.dodou.boardgame.infrastructure.rules.ExactEndRule;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExactEndRuleTest {


    @Test
    void playerBouncesBackWhenOverShootingEnd() {
        ExactEndRule rule = new ExactEndRule();

        int newPosition = rule.calculateIndex(
                19,
                12,
                24
        );

        assertEquals(17, newPosition);
    }


    @Test
    void playerMovesNormallyWhenNotOvershooting() {
        ExactEndRule rule = new ExactEndRule();

        int newPosition = rule.calculateIndex(
                9,
                5,
                24
        );

        assertEquals(14, newPosition);
    }
}
