package com.dodou.boardgame.infrastructure.rules;

import com.dodou.boardgame.domain.rules.EndRule;

public class SimpleEndRule implements EndRule {

    @Override
    public int calculateIndex(int currentIndex, int roll, int endIndex) {
        return Math.min(currentIndex + roll, endIndex);
    }
}
