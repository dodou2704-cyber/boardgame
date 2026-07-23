package com.dodou.boardgame.infrastructure.rules;

import com.dodou.boardgame.domain.rules.EndRule;

public class ExactEndRule implements EndRule {

    @Override
    public int calculateIndex(int currentIndex, int roll, int endIndex) {
        if (roll < 0) {
            throw new IllegalArgumentException("A dice roll cannot be negative");
        }

        int period = endIndex * 2;
        int newIndex = (currentIndex + roll) % period;
        return newIndex <= endIndex ? newIndex : period - newIndex;
    }
}
