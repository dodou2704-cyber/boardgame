package com.dodou.boardgame.domain.rules;

public interface EndRule {

    int calculateIndex(int currentIndex, int roll, int endIndex);
}
