package com.dodou.boardgame.infrastructure.rules;

import com.dodou.boardgame.domain.model.Wormhole;
import com.dodou.boardgame.domain.rules.WormholeRule;

import java.util.List;

public class IgnoreWormholeRule implements WormholeRule {

    @Override
    public int resolveWormhole(int position, List<Wormhole> wormholes) {
        return position;
    }
}
