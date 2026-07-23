package com.dodou.boardgame.domain.rules;

public interface HitRule {
    int resolveHit(int originalPosition, int proposedPosition, boolean positionOccupied);
}
