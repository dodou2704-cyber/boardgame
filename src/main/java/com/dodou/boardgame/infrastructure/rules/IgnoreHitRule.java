package com.dodou.boardgame.infrastructure.rules;

import com.dodou.boardgame.domain.rules.HitRule;

public class IgnoreHitRule implements HitRule {

    @Override
    public int resolveHit(int originalPosition, int proposedPosition, boolean positionOccupied) {
        return proposedPosition;
    }
}
